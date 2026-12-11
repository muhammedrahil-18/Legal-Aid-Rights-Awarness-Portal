/**
 * faq.js
 * Drives expandable/collapsible FAQ accordions on both index.html (FAQ preview)
 * and faq.html (full FAQ page with search, category filter, and expand/collapse all).
 */
(function () {
  'use strict';

  function buildFaqItemHtml(faq, isOpen, UI, Icons) {
    var answerHtml = (faq.answer || []).map(function (p) {
      return '<p>' + UI.escapeHtml(p) + '</p>';
    }).join('');

    return (
      '<article id="' + UI.escapeHtml(faq.id) + '" class="faq-item' + (isOpen ? ' is-open' : '') + '">' +
      '  <button type="button" class="faq-question" aria-expanded="' + String(isOpen) + '" aria-controls="' + UI.escapeHtml(faq.id) + '-panel">' +
      '    <span>' + UI.escapeHtml(faq.question) + '</span>' +
      '    <span class="faq-question__chevron">' + Icons.get('chevron-down', 20) + '</span>' +
      '  </button>' +
      '  <div id="' + UI.escapeHtml(faq.id) + '-panel" class="faq-answer">' +
           answerHtml +
      '  </div>' +
      '</article>'
    );
  }

  function wireAccordionEvents(containerEl) {
    containerEl.querySelectorAll('.faq-question').forEach(function (btn) {
      btn.addEventListener('click', function () {
        var item = btn.closest('.faq-item');
        if (!item) return;
        var willOpen = !item.classList.contains('is-open');
        item.classList.toggle('is-open', willOpen);
        btn.setAttribute('aria-expanded', String(willOpen));
      });
    });
  }

  function initHomeFaqPreview() {
    var previewEl = document.getElementById('homeFaqPreview');
    if (!previewEl) return;

    var Api = window.LegalAidPortal.Api;
    var UI = window.LegalAidPortal.UI;
    var Icons = window.LegalAidPortal.Icons;

    Api.getFaqs('all').then(function (faqs) {
      var featured = faqs.filter(function (f) { return f.featured; }).slice(0, 4);
      previewEl.innerHTML = featured.map(function (faq, idx) {
        return buildFaqItemHtml(faq, idx === 0, UI, Icons);
      }).join('');
      wireAccordionEvents(previewEl);
    });
  }

  function initFullFaqPage() {
    var listEl = document.getElementById('faqAccordionList');
    if (!listEl) return;

    var Api = window.LegalAidPortal.Api;
    var UI = window.LegalAidPortal.UI;
    var Icons = window.LegalAidPortal.Icons;

    var filterBar = document.getElementById('faqFilterBar');
    var searchInput = document.getElementById('faqSearchInput');
    var expandAllBtn = document.getElementById('faqExpandAllBtn');
    var collapseAllBtn = document.getElementById('faqCollapseAllBtn');
    var countEl = document.getElementById('faqResultCount');

    var allFaqs = [];
    var activeCategory = 'all';
    var searchTerm = UI.getQueryParam('q') || '';
    var targetHashId = window.location.hash ? window.location.hash.replace('#', '') : '';

    if (searchInput && searchTerm) {
      searchInput.value = searchTerm;
    }

    var FAQ_CATEGORIES = [
      { id: 'all', label: 'All Questions' },
      { id: 'legal-aid-basics', label: 'Legal Aid Basics' },
      { id: 'eligibility-process', label: 'Eligibility & Process' },
      { id: 'rights-portals', label: 'Rights & Portals' },
      { id: 'about-portal', label: 'About This Portal' }
    ];

    function renderFilters() {
      if (!filterBar) return;
      filterBar.innerHTML = FAQ_CATEGORIES.map(function (cat) {
        return (
          '<button type="button" class="filter-pill ' + (activeCategory === cat.id ? 'is-active' : '') + '" data-faq-cat="' + cat.id + '">' +
          UI.escapeHtml(cat.label) +
          '</button>'
        );
      }).join('');

      filterBar.querySelectorAll('[data-faq-cat]').forEach(function (btn) {
        btn.addEventListener('click', function () {
          activeCategory = btn.getAttribute('data-faq-cat');
          renderFilters();
          renderFaqs();
        });
      });
    }

    function renderFaqs() {
      var filtered = allFaqs.filter(function (faq) {
        var catMatch = activeCategory === 'all' || faq.category === activeCategory;
        if (!catMatch) return false;
        if (!searchTerm) return true;
        var hay = (faq.question + ' ' + (faq.answer || []).join(' ')).toLowerCase();
        return hay.indexOf(searchTerm.toLowerCase()) !== -1;
      });

      if (countEl) {
        countEl.textContent = 'Showing ' + filtered.length + ' FAQ(s).';
      }

      if (filtered.length === 0) {
        listEl.innerHTML =
          '<div class="search-empty-state">' +
          '  <h3>No matching FAQ questions found</h3>' +
          '  <p>Try a different keyword or reset the category filter to read all frequently asked questions.</p>' +
          '  <button type="button" id="resetFaqFilterBtn" class="btn btn--primary btn--sm">Reset Filters</button>' +
          '</div>';
        var resetBtn = document.getElementById('resetFaqFilterBtn');
        if (resetBtn) {
          resetBtn.addEventListener('click', function () {
            activeCategory = 'all';
            searchTerm = '';
            if (searchInput) searchInput.value = '';
            renderFilters();
            renderFaqs();
          });
        }
        return;
      }

      listEl.innerHTML = filtered.map(function (faq, idx) {
        var shouldOpen = targetHashId ? faq.id === targetHashId : idx === 0;
        return buildFaqItemHtml(faq, shouldOpen, UI, Icons);
      }).join('');

      wireAccordionEvents(listEl);
    }

    if (searchInput) {
      searchInput.addEventListener('input', function () {
        searchTerm = searchInput.value.trim();
        renderFaqs();
      });
    }

    if (expandAllBtn) {
      expandAllBtn.addEventListener('click', function () {
        listEl.querySelectorAll('.faq-item').forEach(function (item) {
          item.classList.add('is-open');
          var btn = item.querySelector('.faq-question');
          if (btn) btn.setAttribute('aria-expanded', 'true');
        });
      });
    }

    if (collapseAllBtn) {
      collapseAllBtn.addEventListener('click', function () {
        listEl.querySelectorAll('.faq-item').forEach(function (item) {
          item.classList.remove('is-open');
          var btn = item.querySelector('.faq-question');
          if (btn) btn.setAttribute('aria-expanded', 'false');
        });
      });
    }

    Api.getFaqs('all').then(function (faqs) {
      allFaqs = faqs;
      renderFilters();
      renderFaqs();
      if (targetHashId) {
        var targetEl = document.getElementById(targetHashId);
        if (targetEl) {
          targetEl.scrollIntoView({ behavior: 'smooth', block: 'center' });
        }
      }
    });
  }

  document.addEventListener('DOMContentLoaded', function () {
    initHomeFaqPreview();
    initFullFaqPage();
  });
})();
