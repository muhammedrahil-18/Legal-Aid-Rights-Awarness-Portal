/**
 * main.js
 * Shared UI utilities: crisp Lucide-style SVG icons, navigation active state,
 * mobile navigation drawer, back-to-top button, and accessible Rights Detail modal.
 */
(function () {
  'use strict';

  window.LegalAidPortal = window.LegalAidPortal || {};

  var ICON_PATHS = {
    'scale': '<path d="m16 16 3-8 3 8c-.87.65-1.92 1-3 1s-2.13-.35-3-1Z"/><path d="m2 16 3-8 3 8c-.87.65-1.92 1-3 1s-2.13-.35-3-1Z"/><path d="M7 21h10"/><path d="M12 3v18"/><path d="M3 7h2c2 0 5-1 7-2 2 1 5 2 7 2h2"/>',
    'shield': '<path d="M20 13c0 5-3.5 7.5-7.66 8.95a1 1 0 0 1-.67-.01C7.5 20.5 4 18 4 13V6a1 1 0 0 1 1-1c2 0 4.5-1.2 6.24-2.72a1.17 1.17 0 0 1 1.52 0C14.51 3.81 17 5 19 5a1 1 0 0 1 1 1z"/>',
    'shopping-bag': '<path d="M6 2 3 6v14a2 2 0 0 0 2 2h14a2 2 0 0 0 2-2V6l-3-4Z"/><path d="M3 6h18"/><path d="M16 10a4 4 0 0 1-8 0"/>',
    'users': '<path d="M16 21v-2a4 4 0 0 0-4-4H6a4 4 0 0 0-4 4v2"/><circle cx="9" cy="7" r="4"/><path d="M22 21v-2a4 4 0 0 0-3-3.87"/><path d="M16 3.13a4 4 0 0 1 0 7.75"/>',
    'book-open': '<path d="M2 3h6a4 4 0 0 1 4 4v14a3 3 0 0 0-3-3H2z"/><path d="M22 3h-6a4 4 0 0 0-4 4v14a3 3 0 0 1 3-3h7z"/>',
    'briefcase': '<path d="M16 20V4a2 2 0 0 0-2-2h-4a2 2 0 0 0-2 2v16"/><rect width="20" height="14" x="2" y="6" rx="2"/>',
    'heart-handshake': '<path d="M19 14c1.49-1.46 3-3.21 3-5.5A5.5 5.5 0 0 0 16.5 3c-1.76 0-3 .5-4.5 2-1.5-1.5-2.74-2-4.5-2A5.5 5.5 0 0 0 2 8.5c0 2.3 1.5 4.05 3 5.5l7 7Z"/><path d="M12 5 9.04 7.96a2.17 2.17 0 0 0 0 3.08c.82.82 2.13.85 3 .07l2.07-1.9a2.82 2.82 0 0 1 3.79 0l2.96 2.66"/>',
    'file-text': '<path d="M15 2H6a2 2 0 0 0-2 2v16a2 2 0 0 0 2 2h12a2 2 0 0 0 2-2V7Z"/><path d="M14 2v4a2 2 0 0 0 2 2h4"/><path d="M10 9H8"/><path d="M16 13H8"/><path d="M16 17H8"/>',
    'search': '<circle cx="11" cy="11" r="8"/><path d="m21 21-4.3-4.3"/>',
    'sun': '<circle cx="12" cy="12" r="4"/><path d="M12 2v2"/><path d="M12 20v2"/><path d="m4.93 4.93 1.41 1.41"/><path d="m17.66 17.66 1.41 1.41"/><path d="M2 12h2"/><path d="M20 12h2"/><path d="m6.34 17.66-1.41 1.41"/><path d="m19.07 4.93-1.41 1.41"/>',
    'moon': '<path d="M12 3a6 6 0 0 0 9 9 9 9 0 1 1-9-9Z"/>',
    'menu': '<line x1="4" x2="20" y1="12" y2="12"/><line x1="4" x2="20" y1="6" y2="6"/><line x1="4" x2="20" y1="18" y2="18"/>',
    'x': '<path d="M18 6 6 18"/><path d="m6 6 12 12"/>',
    'chevron-down': '<path d="m6 9 6 6 6-6"/>',
    'arrow-right': '<path d="M5 12h14"/><path d="m12 5 7 7-7 7"/>',
    'arrow-up': '<path d="m5 12 7-7 7 7"/><path d="M12 19V5"/>',
    'external-link': '<path d="M15 3h6v6"/><path d="M10 14 21 3"/><path d="M18 13v6a2 2 0 0 1-2 2H5a2 2 0 0 1-2-2V8a2 2 0 0 1 2-2h6"/>',
    'phone': '<path d="M22 16.92v3a2 2 0 0 1-2.18 2 19.79 19.79 0 0 1-8.63-3.07 19.5 19.5 0 0 1-6-6 19.79 19.79 0 0 1-3.07-8.67A2 2 0 0 1 4.11 2h3a2 2 0 0 1 2 1.72 12.84 12.84 0 0 0 .7 2.81 2 2 0 0 1-.45 2.11L8.09 9.91a16 16 0 0 0 6 6l1.27-1.27a2 2 0 0 1 2.11-.45 12.84 12.84 0 0 0 2.81.7A2 2 0 0 1 22 16.92z"/>',
    'mail': '<rect width="20" height="16" x="2" y="4" rx="2"/><path d="m22 7-8.97 5.7a1.94 1.94 0 0 1-2.06 0L2 7"/>',
    'map-pin': '<path d="M20 10c0 6-8 12-8 12s-8-6-8-12a8 8 0 0 1 16 0Z"/><circle cx="12" cy="10" r="3"/>',
    'info': '<circle cx="12" cy="12" r="10"/><path d="M12 16v-4"/><path d="M12 8h.01"/>',
    'alert-triangle': '<path d="m21.73 18-8-14a2 2 0 0 0-3.48 0l-8 14A2 2 0 0 0 4 21h16a2 2 0 0 0 1.73-3Z"/><path d="M12 9v4"/><path d="M12 17h.01"/>',
    'check-circle': '<path d="M22 11.08V12a10 10 0 1 1-5.93-9.14"/><path d="m9 11 3 3L22 4"/>',
    'message-square': '<path d="M21 15a2 2 0 0 1-2 2H7l-4 4V5a2 2 0 0 1 2-2h14a2 2 0 0 1 2 2z"/>',
    'trash': '<path d="M3 6h18"/><path d="M19 6v14c0 1-1 2-2 2H7c-1 0-2-1-2-2V6"/><path d="M8 6V4c0-1 1-2 2-2h4c1 0 2 1 2 2v2"/>',
    'send': '<path d="m22 2-7 20-4-9-9-4Z"/><path d="M22 2 11 13"/>'
  };

  var Icons = {
    get: function (name, size) {
      var s = size || 20;
      var paths = ICON_PATHS[name] || ICON_PATHS['info'];
      return '<svg xmlns="http://www.w3.org/2000/svg" width="' + s + '" height="' + s + '" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2" stroke-linecap="round" stroke-linejoin="round" aria-hidden="true">' + paths + '</svg>';
    }
  };

  function escapeHtml(str) {
    if (str === null || str === undefined) return '';
    return String(str)
      .replace(/&/g, '&amp;')
      .replace(/</g, '&lt;')
      .replace(/>/g, '&gt;')
      .replace(/"/g, '&quot;')
      .replace(/'/g, '&#39;');
  }

  function hydrateIcons() {
    document.querySelectorAll('[data-icon]').forEach(function (el) {
      var name = el.getAttribute('data-icon');
      var size = parseInt(el.getAttribute('data-icon-size') || '20', 10);
      el.innerHTML = Icons.get(name, size);
    });
  }

  function initMobileNav() {
    var toggleBtn = document.querySelector('[data-mobile-menu-toggle]');
    var mobileNav = document.querySelector('[data-mobile-nav]');
    if (!toggleBtn || !mobileNav) return;

    function setOpen(isOpen) {
      mobileNav.classList.toggle('is-open', isOpen);
      toggleBtn.setAttribute('aria-expanded', String(isOpen));
      toggleBtn.setAttribute('aria-label', isOpen ? 'Close navigation menu' : 'Open navigation menu');
      toggleBtn.innerHTML = Icons.get(isOpen ? 'x' : 'menu', 20);
    }

    toggleBtn.addEventListener('click', function () {
      var open = mobileNav.classList.contains('is-open');
      setOpen(!open);
    });

    document.addEventListener('keydown', function (e) {
      if (e.key === 'Escape' && mobileNav.classList.contains('is-open')) {
        setOpen(false);
        toggleBtn.focus();
      }
    });
  }

  function initBackToTop() {
    var btn = document.getElementById('backToTopBtn');
    if (!btn) return;

    function updateVisibility() {
      if (window.scrollY > 280) {
        btn.classList.add('is-visible');
      } else {
        btn.classList.remove('is-visible');
      }
    }

    window.addEventListener('scroll', updateVisibility, { passive: true });
    updateVisibility();

    btn.addEventListener('click', function () {
      window.scrollTo({ top: 0, behavior: 'smooth' });
    });
  }

  /* Shared Modal for Detailed Right Topic Inspection */
  var lastFocusedElement = null;

  function ensureModalExists() {
    var existing = document.getElementById('rightDetailModal');
    if (existing) return existing;

    var wrapper = document.createElement('div');
    wrapper.id = 'rightDetailModal';
    wrapper.className = 'modal-backdrop';
    wrapper.setAttribute('hidden', '');
    wrapper.setAttribute('role', 'dialog');
    wrapper.setAttribute('aria-modal', 'true');
    wrapper.setAttribute('aria-labelledby', 'modalRightTitle');

    wrapper.innerHTML =
      '<div class="modal">' +
      '  <div class="modal__header">' +
      '    <div>' +
      '      <span id="modalRightCategory" class="card__badge"></span>' +
      '      <h2 id="modalRightTitle" class="modal__title"></h2>' +
      '    </div>' +
      '    <button type="button" class="modal__close" data-modal-close aria-label="Close topic details">' +
             Icons.get('x', 20) +
      '    </button>' +
      '  </div>' +
      '  <div class="modal__body">' +
      '    <div class="modal-block">' +
      '      <h4>Simple Explanation</h4>' +
      '      <p id="modalRightExplanation"></p>' +
      '    </div>' +
      '    <div class="modal-block">' +
      '      <h4>Relevant Legal Provision (Verified Reference)</h4>' +
      '      <div id="modalRightProvision" class="modal-provision-box"></div>' +
      '    </div>' +
      '    <div class="modal-block">' +
      '      <h4>Practical Awareness Information</h4>' +
      '      <ul id="modalRightAwareness"></ul>' +
      '    </div>' +
      '    <div class="disclaimer-box">' +
      '      <span>' + Icons.get('alert-triangle', 20) + '</span>' +
      '      <div>' +
      '        <p><strong>General Awareness Only:</strong> This summary explains general legal principles and does not constitute professional legal advice or legal representation.</p>' +
      '      </div>' +
      '    </div>' +
      '  </div>' +
      '  <div class="modal__footer">' +
      '    <a id="modalRightSourceLink" href="#" target="_blank" rel="noopener noreferrer" class="btn btn--primary btn--sm">Official Source ' + Icons.get('external-link', 15) + '</a>' +
      '    <div style="display:flex;gap:8px;flex-wrap:wrap;">' +
      '      <a href="legal-aid.html" class="btn btn--outline btn--sm">Free Legal Aid Info</a>' +
      '      <button type="button" class="btn btn--ghost btn--sm" data-modal-close>Close</button>' +
      '    </div>' +
      '  </div>' +
      '</div>';

    document.body.appendChild(wrapper);

    wrapper.addEventListener('click', function (e) {
      if (e.target === wrapper || e.target.closest('[data-modal-close]')) {
        closeRightModal();
      }
    });

    document.addEventListener('keydown', function (e) {
      if (e.key === 'Escape' && !wrapper.hasAttribute('hidden')) {
        closeRightModal();
      }
    });

    return wrapper;
  }

  function openRightModal(topic, categoryName) {
    if (!topic) return;
    lastFocusedElement = document.activeElement;
    var modalBackdrop = ensureModalExists();

    document.getElementById('modalRightCategory').textContent = categoryName || 'Legal Right';
    document.getElementById('modalRightTitle').textContent = topic.title;
    document.getElementById('modalRightExplanation').textContent = topic.explanation;
    document.getElementById('modalRightProvision').textContent = topic.legalProvision;

    var listEl = document.getElementById('modalRightAwareness');
    listEl.innerHTML = '';
    (topic.practicalAwareness || []).forEach(function (point) {
      var li = document.createElement('li');
      li.textContent = point;
      listEl.appendChild(li);
    });

    var sourceLink = document.getElementById('modalRightSourceLink');
    sourceLink.href = topic.officialSourceUrl || 'https://www.indiacode.nic.in/';
    sourceLink.innerHTML = escapeHtml(topic.officialSourceName || 'Visit Official Source') + ' ' + Icons.get('external-link', 15);

    modalBackdrop.removeAttribute('hidden');
    document.body.style.overflow = 'hidden';

    var closeBtn = modalBackdrop.querySelector('[data-modal-close]');
    if (closeBtn) closeBtn.focus();
  }

  function closeRightModal() {
    var modalBackdrop = document.getElementById('rightDetailModal');
    if (!modalBackdrop) return;
    modalBackdrop.setAttribute('hidden', '');
    document.body.style.overflow = '';
    if (lastFocusedElement && typeof lastFocusedElement.focus === 'function') {
      lastFocusedElement.focus();
    }
  }

  function getCategoryName(categoryId) {
    var cats = (window.LegalAidPortal.Data && window.LegalAidPortal.Data.categories) || [];
    var match = cats.find(function (c) { return c.id === categoryId; });
    return match ? match.name : 'Citizen Rights';
  }

  function getQueryParam(key) {
    try {
      var params = new URLSearchParams(window.location.search);
      return params.get(key);
    } catch (e) {
      return null;
    }
  }

  function initHomePageSections() {
    var quickCatsEl = document.getElementById('homeQuickCategories');
    var featuredEl = document.getElementById('homeFeaturedRights');
    if (!quickCatsEl && !featuredEl) return;

    var Api = window.LegalAidPortal.Api;
    if (!Api) return;

    if (quickCatsEl) {
      Api.getCategories().then(function (categories) {
        quickCatsEl.innerHTML = categories.map(function (cat) {
          return (
            '<a class="card card--interactive" href="rights.html?category=' + encodeURIComponent(cat.id) + '">' +
            '  <div class="card__icon">' + Icons.get(cat.icon, 22) + '</div>' +
            '  <h3 class="card__title">' + escapeHtml(cat.name) + '</h3>' +
            '  <p class="card__text">' + escapeHtml(cat.shortDesc) + '</p>' +
            '  <div class="card__meta">' +
            '    <span>' + escapeHtml(cat.articleRange) + '</span>' +
            '    <span aria-hidden="true">' + Icons.get('arrow-right', 16) + '</span>' +
            '  </div>' +
            '</a>'
          );
        }).join('');
      });
    }

    if (featuredEl) {
      Api.getRightsTopics('all').then(function (topics) {
        var featured = topics.filter(function (t) { return t.featured; }).slice(0, 6);
        featuredEl.innerHTML = featured.map(function (topic) {
          var catName = getCategoryName(topic.categoryId);
          return (
            '<article class="card card--interactive" tabindex="0" role="button" data-topic-id="' + escapeHtml(topic.id) + '" aria-label="Read details about ' + escapeHtml(topic.title) + '">' +
            '  <span class="card__badge">' + escapeHtml(catName) + '</span>' +
            '  <h3 class="card__title">' + escapeHtml(topic.title) + '</h3>' +
            '  <p class="card__text">' + escapeHtml(topic.summary) + '</p>' +
            '  <div class="card__provision">' + escapeHtml(topic.legalProvision) + '</div>' +
            '  <div class="card__meta">' +
            '    <span>Read Simple Explanation</span>' +
            '    <span>' + Icons.get('arrow-right', 16) + '</span>' +
            '  </div>' +
            '</article>'
          );
        }).join('');

        featuredEl.querySelectorAll('[data-topic-id]').forEach(function (card) {
          function openTopic() {
            var id = card.getAttribute('data-topic-id');
            var topic = featured.find(function (t) { return t.id === id; });
            if (topic) openRightModal(topic, getCategoryName(topic.categoryId));
          }
          card.addEventListener('click', openTopic);
          card.addEventListener('keydown', function (e) {
            if (e.key === 'Enter' || e.key === ' ') {
              e.preventDefault();
              openTopic();
            }
          });
        });
      });
    }
  }

  document.addEventListener('DOMContentLoaded', function () {
    hydrateIcons();
    initMobileNav();
    initBackToTop();
    initHomePageSections();
  });

  window.LegalAidPortal.Icons = Icons;
  window.LegalAidPortal.UI = {
    escapeHtml: escapeHtml,
    hydrateIcons: hydrateIcons,
    openRightModal: openRightModal,
    closeRightModal: closeRightModal,
    getCategoryName: getCategoryName,
    getQueryParam: getQueryParam
  };
})();
