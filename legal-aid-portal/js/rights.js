/**
 * rights.js
 * Drives the Know Your Rights page (rights.html):
 * category filtering, keyword filtering, card rendering, and modal triggers.
 */
(function () {
  'use strict';

  document.addEventListener('DOMContentLoaded', function () {
    var categoryBar = document.getElementById('rightsCategoryBar');
    var cardsGrid = document.getElementById('rightsCardsGrid');
    var countEl = document.getElementById('rightsResultCount');
    var filterInput = document.getElementById('rightsFilterInput');
    if (!categoryBar || !cardsGrid) return;

    var Api = window.LegalAidPortal.Api;
    var UI = window.LegalAidPortal.UI;
    var Icons = window.LegalAidPortal.Icons;

    var allCategories = [];
    var allTopics = [];
    var activeCategory = UI.getQueryParam('category') || 'all';
    var searchTerm = '';

    function renderCategoryPills() {
      var counts = { all: allTopics.length };
      allTopics.forEach(function (t) {
        counts[t.categoryId] = (counts[t.categoryId] || 0) + 1;
      });

      var html =
        '<button type="button" class="filter-pill ' + (activeCategory === 'all' ? 'is-active' : '') + '" data-cat="all">' +
        '  All Categories <span class="filter-pill__count">(' + (counts.all || 0) + ')</span>' +
        '</button>';

      allCategories.forEach(function (cat) {
        var isActive = activeCategory === cat.id;
        html +=
          '<button type="button" class="filter-pill ' + (isActive ? 'is-active' : '') + '" data-cat="' + UI.escapeHtml(cat.id) + '">' +
          '  ' + Icons.get(cat.icon, 15) +
          '  <span>' + UI.escapeHtml(cat.name) + '</span>' +
          '  <span class="filter-pill__count">(' + (counts[cat.id] || 0) + ')</span>' +
          '</button>';
      });

      categoryBar.innerHTML = html;

      categoryBar.querySelectorAll('[data-cat]').forEach(function (btn) {
        btn.addEventListener('click', function () {
          activeCategory = btn.getAttribute('data-cat');
          renderCategoryPills();
          renderTopics();
        });
      });
    }

    function renderTopics() {
      var filtered = allTopics.filter(function (topic) {
        var catMatch = activeCategory === 'all' || topic.categoryId === activeCategory;
        if (!catMatch) return false;
        if (!searchTerm) return true;
        var hay = (
          topic.title + ' ' +
          topic.summary + ' ' +
          topic.legalProvision + ' ' +
          (topic.keywords || []).join(' ')
        ).toLowerCase();
        return hay.indexOf(searchTerm.toLowerCase()) !== -1;
      });

      if (countEl) {
        var catLabel = activeCategory === 'all' ? 'all categories' : UI.getCategoryName(activeCategory);
        countEl.textContent = 'Showing ' + filtered.length + ' topic(s) in ' + catLabel + '.';
      }

      if (filtered.length === 0) {
        cardsGrid.innerHTML =
          '<div class="search-empty-state" style="grid-column: 1 / -1;">' +
          '  <h3>No matching legal-rights topics found</h3>' +
          '  <p>Try clearing the filter or choosing "All Categories" to view all citizen rights topics.</p>' +
          '  <button type="button" id="resetRightsFilterBtn" class="btn btn--primary btn--sm">Reset Filters</button>' +
          '</div>';
        var resetBtn = document.getElementById('resetRightsFilterBtn');
        if (resetBtn) {
          resetBtn.addEventListener('click', function () {
            activeCategory = 'all';
            searchTerm = '';
            if (filterInput) filterInput.value = '';
            renderCategoryPills();
            renderTopics();
          });
        }
        return;
      }

      cardsGrid.innerHTML = filtered.map(function (topic) {
        var catName = UI.getCategoryName(topic.categoryId);
        return (
          '<article class="card card--interactive" tabindex="0" role="button" data-right-id="' + UI.escapeHtml(topic.id) + '" aria-label="View details for ' + UI.escapeHtml(topic.title) + '">' +
          '  <span class="card__badge">' + UI.escapeHtml(catName) + '</span>' +
          '  <h3 class="card__title">' + UI.escapeHtml(topic.title) + '</h3>' +
          '  <p class="card__text">' + UI.escapeHtml(topic.summary) + '</p>' +
          '  <div class="card__provision">' + UI.escapeHtml(topic.legalProvision) + '</div>' +
          '  <div class="card__meta">' +
          '    <span>Click for Detailed Explanation</span>' +
          '    <span>' + Icons.get('arrow-right', 16) + '</span>' +
          '  </div>' +
          '</article>'
        );
      }).join('');

      cardsGrid.querySelectorAll('[data-right-id]').forEach(function (card) {
        function openCard() {
          var id = card.getAttribute('data-right-id');
          var topic = allTopics.find(function (t) { return t.id === id; });
          if (topic) {
            UI.openRightModal(topic, UI.getCategoryName(topic.categoryId));
          }
        }
        card.addEventListener('click', openCard);
        card.addEventListener('keydown', function (e) {
          if (e.key === 'Enter' || e.key === ' ') {
            e.preventDefault();
            openCard();
          }
        });
      });
    }

    if (filterInput) {
      filterInput.addEventListener('input', function () {
        searchTerm = filterInput.value.trim();
        renderTopics();
      });
    }

    Promise.all([Api.getCategories(), Api.getRightsTopics('all')]).then(function (res) {
      allCategories = res[0];
      allTopics = res[1];

      // Validate category from URL
      var isValidCat = allCategories.some(function (c) { return c.id === activeCategory; });
      if (activeCategory !== 'all' && !isValidCat) {
        activeCategory = 'all';
      }

      renderCategoryPills();
      renderTopics();

      // Open specific topic if ?topic= is present
      var topicParam = UI.getQueryParam('topic');
      if (topicParam) {
        var found = allTopics.find(function (t) { return t.id === topicParam; });
        if (found) {
          UI.openRightModal(found, UI.getCategoryName(found.categoryId));
        }
      }
    });
  });
})();
