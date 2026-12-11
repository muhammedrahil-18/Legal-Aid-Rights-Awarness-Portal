/**
 * theme.js
 * Manages light/dark mode preference across all pages using localStorage.
 * Applies the saved theme immediately to prevent flash of unstyled content.
 */
(function () {
  'use strict';

  var STORAGE_KEY = 'legalAidPortalTheme';

  function getSavedTheme() {
    try {
      var saved = window.localStorage.getItem(STORAGE_KEY);
      if (saved === 'dark' || saved === 'light') {
        return saved;
      }
    } catch (e) {
      // Ignore storage access errors in restricted environments
    }

    if (window.matchMedia && window.matchMedia('(prefers-color-scheme: dark)').matches) {
      return 'dark';
    }
    return 'light';
  }

  function applyTheme(theme) {
    var root = document.documentElement;
    if (theme === 'dark') {
      root.setAttribute('data-theme', 'dark');
    } else {
      root.setAttribute('data-theme', 'light');
    }
  }

  function saveTheme(theme) {
    try {
      window.localStorage.setItem(STORAGE_KEY, theme);
    } catch (e) {
      // Ignore storage access errors
    }
  }

  function updateToggleButtons(theme) {
    var buttons = document.querySelectorAll('[data-theme-toggle]');
    buttons.forEach(function (btn) {
      var isDark = theme === 'dark';
      btn.setAttribute('aria-pressed', String(isDark));
      btn.setAttribute('aria-label', isDark ? 'Switch to light mode' : 'Switch to dark mode');
      btn.setAttribute('title', isDark ? 'Switch to light mode' : 'Switch to dark mode');

      var iconSpan = btn.querySelector('[data-theme-icon]');
      var labelSpan = btn.querySelector('[data-theme-label]');
      var Icons = window.LegalAidPortal && window.LegalAidPortal.Icons;

      if (iconSpan && Icons) {
        iconSpan.innerHTML = isDark ? Icons.get('sun', 18) : Icons.get('moon', 18);
      }
      if (labelSpan) {
        labelSpan.textContent = isDark ? 'Light' : 'Dark';
      }
    });
  }

  function toggleTheme() {
    var current = document.documentElement.getAttribute('data-theme') === 'dark' ? 'dark' : 'light';
    var next = current === 'dark' ? 'light' : 'dark';
    applyTheme(next);
    saveTheme(next);
    updateToggleButtons(next);
  }

  // Apply immediately when script loads
  var initialTheme = getSavedTheme();
  applyTheme(initialTheme);

  document.addEventListener('DOMContentLoaded', function () {
    updateToggleButtons(getSavedTheme());
    document.querySelectorAll('[data-theme-toggle]').forEach(function (btn) {
      btn.addEventListener('click', toggleTheme);
    });
  });

  window.LegalAidPortal = window.LegalAidPortal || {};
  window.LegalAidPortal.Theme = {
    get: getSavedTheme,
    apply: applyTheme,
    toggle: toggleTheme
  };
})();
