/**
 * resources.js
 * Drives the Contact & Resources page (resources.html):
 * renders verified official Indian legal & government portals with category & keyword filtering.
 */
(function () {
  'use strict';

  document.addEventListener('DOMContentLoaded', function () {
    var gridEl = document.getElementById('resourcesGrid');
    var filterBar = document.getElementById('resourcesFilterBar');
    var searchInput = document.getElementById('resourcesSearchInput');
    var countEl = document.getElementById('resourcesCount');
    if (!gridEl) return;

    var Api = window.LegalAidPortal.Api;
    var UI = window.LegalAidPortal.UI;
    var Icons = window.LegalAidPortal.Icons;

    var allResources = [];
    var activeCategory = 'all';
    var searchTerm = '';

    var FILTER_GROUPS = [
      { id: 'all', label: 'All Official Resources' },
      { id: 'legal-services', label: 'Legal Services Authorities' },
      { id: 'ministry-justice', label: 'Ministry & Justice Portals' },
      { id: 'legislation-courts', label: 'Legislation & Courts' },
      { id: 'helplines-commissions', label: 'Citizen Helplines & Commissions' }
    ];

    function getContactIcon(type) {
      if (type === 'phone' || type === 'helpline') return Icons.get('phone', 15);
      if (type === 'email') return Icons.get('mail', 15);
      if (type === 'address') return Icons.get('map-pin', 15);
      return Icons.get('info', 15);
    }

    function renderFilterBar() {
      if (!filterBar) return;
      filterBar.innerHTML = FILTER_GROUPS.map(function (grp) {
        var isActive = activeCategory === grp.id;
        return (
          '<button type="button" class="filter-pill ' + (isActive ? 'is-active' : '') + '" data-res-cat="' + grp.id + '">' +
          UI.escapeHtml(grp.label) +
          '</button>'
        );
      }).join('');

      filterBar.querySelectorAll('[data-res-cat]').forEach(function (btn) {
        btn.addEventListener('click', function () {
          activeCategory = btn.getAttribute('data-res-cat');
          renderFilterBar();
          renderResources();
        });
      });
    }

    function renderResources() {
      var filtered = allResources.filter(function (item) {
        var catMatch = activeCategory === 'all' || item.category === activeCategory;
        if (!catMatch) return false;
        if (!searchTerm) return true;
        var hay = (item.name + ' ' + item.description + ' ' + item.categoryLabel).toLowerCase();
        return hay.indexOf(searchTerm.toLowerCase()) !== -1;
      });

      if (countEl) {
        countEl.textContent = 'Showing ' + filtered.length + ' verified official resource(s).';
      }

      if (filtered.length === 0) {
        gridEl.innerHTML =
          '<div class="search-empty-state" style="grid-column: 1 / -1;">' +
          '  <h3>No matching resources found</h3>' +
          '  <p>Try clearing your filter to view all verified government and legal-aid portals.</p>' +
          '  <button type="button" id="resetResourcesBtn" class="btn btn--primary btn--sm">Show All Resources</button>' +
          '</div>';
        var resetBtn = document.getElementById('resetResourcesBtn');
        if (resetBtn) {
          resetBtn.addEventListener('click', function () {
            activeCategory = 'all';
            searchTerm = '';
            if (searchInput) searchInput.value = '';
            renderFilterBar();
            renderResources();
          });
        }
        return;
      }

      gridEl.innerHTML = filtered.map(function (res) {
        var contactsHtml = (res.contacts || []).map(function (c) {
          return (
            '<li>' +
            '  <span class="contact-list__icon">' + getContactIcon(c.type) + '</span>' +
            '  <span>' + UI.escapeHtml(c.label) + '</span>' +
            '</li>'
          );
        }).join('');

        return (
          '<article id="' + UI.escapeHtml(res.id) + '" class="card">' +
          '  <span class="card__badge">' + UI.escapeHtml(res.categoryLabel) + '</span>' +
          '  <h2 class="card__title">' + UI.escapeHtml(res.name) + '</h2>' +
          '  <p class="card__text">' + UI.escapeHtml(res.description) + '</p>' +
          '  <ul class="contact-list">' + contactsHtml + '</ul>' +
          '  <div class="card__actions">' +
          '    <a href="' + UI.escapeHtml(res.url) + '" target="_blank" rel="noopener noreferrer" class="btn btn--primary btn--sm">' +
          '      Visit Official Website ' + Icons.get('external-link', 14) +
          '    </a>' +
          '  </div>' +
          '</article>'
        );
      }).join('');
    }

    if (searchInput) {
      searchInput.addEventListener('input', function () {
        searchTerm = searchInput.value.trim();
        renderResources();
      });
    }

    Api.getResources('all').then(function (list) {
      allResources = list;
      renderFilterBar();
      renderResources();
      if (window.location.hash) {
        var targetEl = document.getElementById(window.location.hash.slice(1));
        if (targetEl) {
          targetEl.scrollIntoView({ behavior: 'smooth', block: 'center' });
        }
      }
    });
  });
})();
