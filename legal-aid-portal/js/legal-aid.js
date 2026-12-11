/**
 * legal-aid.js
 * Drives dynamic rendering of Section 12 eligibility reference, covered services,
 * application steps, and NALSA / KSLSA authority cards on legal-aid.html.
 */
(function () {
  'use strict';

  document.addEventListener('DOMContentLoaded', function () {
    var servicesEl = document.getElementById('legalAidServicesList');
    var eligibilityEl = document.getElementById('legalAidEligibilityGrid');
    var stepsEl = document.getElementById('legalAidStepsGrid');
    var authoritiesEl = document.getElementById('legalAidAuthoritiesGrid');
    if (!servicesEl && !eligibilityEl && !stepsEl && !authoritiesEl) return;

    var Api = window.LegalAidPortal.Api;
    var UI = window.LegalAidPortal.UI;
    var Icons = window.LegalAidPortal.Icons;
    if (!Api || !UI || !Icons) return;

    Api.getLegalAidInfo().then(function (info) {
      if (servicesEl && info.servicesCovered) {
        servicesEl.innerHTML = info.servicesCovered.map(function (item) {
          return (
            '<div class="eligibility-item">' +
            '  <span class="eligibility-item__icon">' + Icons.get('check-circle', 20) + '</span>' +
            '  <p style="margin:0;color:var(--color-text-primary);">' + UI.escapeHtml(item) + '</p>' +
            '</div>'
          );
        }).join('');
      }

      if (eligibilityEl && info.eligibilitySection12) {
        eligibilityEl.innerHTML = info.eligibilitySection12.map(function (cat) {
          return (
            '<article class="eligibility-item">' +
            '  <span class="eligibility-item__icon">' + Icons.get('shield', 20) + '</span>' +
            '  <div>' +
            '    <h3>' + UI.escapeHtml(cat.title) + '</h3>' +
            '    <p>' + UI.escapeHtml(cat.detail) + '</p>' +
            '  </div>' +
            '</article>'
          );
        }).join('');
      }

      if (stepsEl && info.applicationSteps) {
        stepsEl.innerHTML = info.applicationSteps.map(function (s) {
          return (
            '<article class="step-card">' +
            '  <div class="step-card__num">' + UI.escapeHtml(s.step) + '</div>' +
            '  <h3 class="card__title">' + UI.escapeHtml(s.title) + '</h3>' +
            '  <p class="card__text">' + UI.escapeHtml(s.detail) + '</p>' +
            '</article>'
          );
        }).join('');
      }

      if (authoritiesEl && info.authorities) {
        authoritiesEl.innerHTML = info.authorities.map(function (auth) {
          return (
            '<article id="' + UI.escapeHtml(auth.id) + '" class="card">' +
            '  <span class="card__badge">' + UI.escapeHtml(auth.role) + '</span>' +
            '  <h3 class="card__title">' + UI.escapeHtml(auth.name) + '</h3>' +
            '  <p class="card__text">' + UI.escapeHtml(auth.description) + '</p>' +
            '  <ul class="contact-list">' +
            '    <li><span class="contact-list__icon">' + Icons.get('phone', 15) + '</span><span><strong>Helpline:</strong> ' + UI.escapeHtml(auth.helpline) + '</span></li>' +
            '    <li><span class="contact-list__icon">' + Icons.get('phone', 15) + '</span><span><strong>Office:</strong> ' + UI.escapeHtml(auth.phones) + '</span></li>' +
            '    <li><span class="contact-list__icon">' + Icons.get('mail', 15) + '</span><span><strong>Email:</strong> ' + UI.escapeHtml(auth.email) + '</span></li>' +
            '    <li><span class="contact-list__icon">' + Icons.get('map-pin', 15) + '</span><span>' + UI.escapeHtml(auth.address) + '</span></li>' +
            '  </ul>' +
            '  <div class="card__actions">' +
            '    <a href="' + UI.escapeHtml(auth.website) + '" target="_blank" rel="noopener noreferrer" class="btn btn--primary btn--sm">' +
            '      Visit Official Website ' + Icons.get('external-link', 14) +
            '    </a>' +
            '    <a href="resources.html" class="btn btn--outline btn--sm">Find Legal Services Information</a>' +
            '  </div>' +
            '</article>'
          );
        }).join('');
      }

      if (window.location.hash) {
        var targetEl = document.getElementById(window.location.hash.slice(1));
        if (targetEl) {
          targetEl.scrollIntoView({ behavior: 'smooth', block: 'center' });
        }
      }
    });
  });
})();
