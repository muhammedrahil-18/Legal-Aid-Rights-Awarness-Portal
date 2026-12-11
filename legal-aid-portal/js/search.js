/**
 * search.js
 * Functional local search across legal-rights topics, categories, legal-aid info,
 * official resources, and FAQs, supporting natural-language questions.
 * Structured to delegate to Api.searchPortal() so a Spring Boot backend can replace local search later.
 */
(function () {
  'use strict';

  window.LegalAidPortal = window.LegalAidPortal || {};

  var STOP_WORDS = {
    what: true, are: true, is: true, my: true, how: true, can: true, i: true,
    get: true, find: true, tell: true, me: true, about: true, the: true, a: true,
    an: true, in: true, of: true, for: true, to: true, on: true, with: true,
    do: true, does: true, who: true, where: true, when: true, why: true,
    india: true, indian: true, please: true, explain: true
  };

  function tokenize(text) {
    return String(text || '')
      .toLowerCase()
      .replace(/[^a-z0-9\s]/g, ' ')
      .split(/\s+/)
      .filter(function (token) {
        return token.length > 1 && !STOP_WORDS[token];
      });
  }

  function scoreMatch(rawQuery, tokens, searchableFields) {
    var q = rawQuery.toLowerCase().trim();
    var score = 0;

    searchableFields.forEach(function (field) {
      var text = String(field.text || '').toLowerCase();
      var weight = field.weight || 1;
      if (!text) return;

      if (text.indexOf(q) !== -1 && q.length >= 3) {
        score += 8 * weight;
      }

      tokens.forEach(function (token) {
        if (text.indexOf(token) !== -1) {
          score += 3 * weight;
        }
      });
    });

    return score;
  }

  function executeLocalSearch(rawQuery) {
    var query = String(rawQuery || '').trim();
    if (!query) return [];

    var Data = window.LegalAidPortal.Data;
    var UI = window.LegalAidPortal.UI;
    if (!Data) return [];

    var tokens = tokenize(query);
    if (tokens.length === 0) {
      tokens = [query.toLowerCase()];
    }

    var results = [];

    // 1. Search Rights Topics
    (Data.rightsTopics || []).forEach(function (topic) {
      var score = scoreMatch(query, tokens, [
        { text: topic.title, weight: 3 },
        { text: (topic.keywords || []).join(' '), weight: 2.5 },
        { text: topic.legalProvision, weight: 2 },
        { text: topic.summary, weight: 1.5 },
        { text: topic.explanation, weight: 1 }
      ]);
      if (score > 0) {
        results.push({
          type: 'Legal Right',
          score: score,
          id: topic.id,
          title: topic.title,
          snippet: topic.summary,
          meta: UI ? UI.getCategoryName(topic.categoryId) : topic.categoryId,
          actionType: 'modal',
          topic: topic
        });
      }
    });

    // 2. Search Categories
    (Data.categories || []).forEach(function (cat) {
      var score = scoreMatch(query, tokens, [
        { text: cat.name, weight: 3 },
        { text: cat.shortDesc, weight: 1.5 },
        { text: cat.articleRange, weight: 1.5 }
      ]);
      if (score > 0) {
        results.push({
          type: 'Category',
          score: score,
          id: cat.id,
          title: cat.name,
          snippet: cat.shortDesc,
          meta: cat.articleRange,
          actionType: 'link',
          href: 'rights.html?category=' + encodeURIComponent(cat.id)
        });
      }
    });

    // 3. Search Legal Aid Authorities & Section 12 Info
    var legalAid = Data.legalAidInfo || {};
    if (legalAid.overview) {
      var aidScore = scoreMatch(query, tokens, [
        { text: 'free legal aid eligibility section 12 apply lawyer assistance', weight: 2.5 },
        { text: legalAid.overview.meaning, weight: 1.5 },
        { text: legalAid.overview.constitutionalBasis, weight: 1.5 }
      ]);
      if (aidScore > 0) {
        results.push({
          type: 'Free Legal Aid',
          score: aidScore + 2,
          id: 'legal-aid-overview',
          title: 'Free Legal Aid & Section 12 Eligibility Guide',
          snippet: legalAid.overview.meaning,
          meta: 'Article 39A & LSA Act, 1987',
          actionType: 'link',
          href: 'legal-aid.html'
        });
      }
    }

    (legalAid.authorities || []).forEach(function (auth) {
      var score = scoreMatch(query, tokens, [
        { text: auth.name, weight: 3 },
        { text: auth.role, weight: 2 },
        { text: auth.description, weight: 1.5 },
        { text: auth.helpline, weight: 2 }
      ]);
      if (score > 0) {
        results.push({
          type: 'Legal Aid Authority',
          score: score + 1,
          id: auth.id,
          title: auth.name,
          snippet: auth.description,
          meta: 'Helpline: ' + auth.helpline,
          actionType: 'link',
          href: 'legal-aid.html#' + auth.id
        });
      }
    });

    // 4. Search FAQs
    (Data.faqs || []).forEach(function (faq) {
      var score = scoreMatch(query, tokens, [
        { text: faq.question, weight: 3 },
        { text: (faq.answer || []).join(' '), weight: 1.5 }
      ]);
      if (score > 0) {
        results.push({
          type: 'FAQ',
          score: score,
          id: faq.id,
          title: faq.question,
          snippet: faq.answer[0] || '',
          meta: faq.categoryLabel,
          actionType: 'link',
          href: 'faq.html#' + encodeURIComponent(faq.id)
        });
      }
    });

    // 5. Search Official Resources
    (Data.resources || []).forEach(function (res) {
      var score = scoreMatch(query, tokens, [
        { text: res.name, weight: 2.5 },
        { text: res.description, weight: 1.5 },
        { text: res.categoryLabel, weight: 1.2 }
      ]);
      if (score > 0) {
        results.push({
          type: 'Official Resource',
          score: score,
          id: res.id,
          title: res.name,
          snippet: res.description,
          meta: res.categoryLabel,
          actionType: 'link',
          href: 'resources.html#' + encodeURIComponent(res.id)
        });
      }
    });

    results.sort(function (a, b) {
      return b.score - a.score;
    });

    return results.slice(0, 12);
  }

  function renderSearchResults(query, results, containerEl, metaEl, sectionEl) {
    var UI = window.LegalAidPortal.UI;
    var Icons = window.LegalAidPortal.Icons;
    if (!containerEl || !sectionEl) return;

    sectionEl.removeAttribute('hidden');

    if (metaEl) {
      metaEl.textContent =
        results.length > 0
          ? 'Showing ' + results.length + ' relevant result(s) for "' + query + '".'
          : 'No matching local results found for "' + query + '".';
    }

    if (results.length === 0) {
      containerEl.innerHTML =
        '<div class="search-empty-state" style="grid-column: 1 / -1;">' +
        '  <h3>No matching topics found in the portal sample database</h3>' +
        '  <p>Try simpler keywords such as "Fundamental Rights", "NALSA", "Consumer", "RTI", "Senior Citizens", or explore verified official government portals directly below.</p>' +
        '  <div class="search-empty-state__actions">' +
        '    <a href="rights.html" class="btn btn--primary btn--sm">Browse All Rights</a>' +
        '    <a href="https://nalsa.gov.in/" target="_blank" rel="noopener noreferrer" class="btn btn--outline btn--sm">NALSA Official Site ' + Icons.get('external-link', 14) + '</a>' +
        '    <a href="https://www.indiacode.nic.in/" target="_blank" rel="noopener noreferrer" class="btn btn--outline btn--sm">India Code ' + Icons.get('external-link', 14) + '</a>' +
        '    <a href="https://doj.gov.in/" target="_blank" rel="noopener noreferrer" class="btn btn--outline btn--sm">Department of Justice ' + Icons.get('external-link', 14) + '</a>' +
        '  </div>' +
        '</div>';
      return;
    }

    containerEl.innerHTML = results.map(function (item, idx) {
      var actionHtml =
        item.actionType === 'modal'
          ? '<button type="button" class="btn btn--outline btn--sm" data-search-modal-idx="' + idx + '">View Explanation ' + Icons.get('arrow-right', 14) + '</button>'
          : '<a href="' + UI.escapeHtml(item.href) + '" class="btn btn--outline btn--sm">Open Section ' + Icons.get('arrow-right', 14) + '</a>';

      return (
        '<article class="search-result-card">' +
        '  <span class="search-result-card__type">' + UI.escapeHtml(item.type) + ' · ' + UI.escapeHtml(item.meta) + '</span>' +
        '  <h3 class="search-result-card__title">' + UI.escapeHtml(item.title) + '</h3>' +
        '  <p class="search-result-card__snippet">' + UI.escapeHtml(item.snippet) + '</p>' +
        '  <div style="margin-top:6px;">' + actionHtml + '</div>' +
        '</article>'
      );
    }).join('');

    containerEl.querySelectorAll('[data-search-modal-idx]').forEach(function (btn) {
      btn.addEventListener('click', function () {
        var idx = parseInt(btn.getAttribute('data-search-modal-idx'), 10);
        var item = results[idx];
        if (item && item.topic) {
          UI.openRightModal(item.topic, UI.getCategoryName(item.topic.categoryId));
        }
      });
    });
  }

  function initPortalSearch() {
    var form = document.getElementById('portalSearchForm');
    var input = document.getElementById('portalSearchInput');
    var clearBtn = document.getElementById('portalSearchClear');
    var closeResultsBtn = document.getElementById('closeSearchResultsBtn');
    var sectionEl = document.getElementById('searchResultsSection');
    var resultsGridEl = document.getElementById('searchResultsGrid');
    var metaEl = document.getElementById('searchResultsMeta');

    if (!form || !input) return;

    function runSearch(queryText) {
      var trimmed = String(queryText || '').trim();
      if (!trimmed) {
        if (sectionEl) sectionEl.setAttribute('hidden', '');
        return;
      }

      if (clearBtn) clearBtn.hidden = false;

      window.LegalAidPortal.Api.searchPortal(trimmed).then(function (results) {
        renderSearchResults(trimmed, results, resultsGridEl, metaEl, sectionEl);
        if (sectionEl) {
          sectionEl.scrollIntoView({ behavior: 'smooth', block: 'start' });
        }
      });
    }

    form.addEventListener('submit', function (e) {
      e.preventDefault();
      runSearch(input.value);
    });

    input.addEventListener('input', function () {
      if (clearBtn) {
        clearBtn.hidden = input.value.trim().length === 0;
      }
    });

    if (clearBtn) {
      clearBtn.addEventListener('click', function () {
        input.value = '';
        clearBtn.hidden = true;
        if (sectionEl) sectionEl.setAttribute('hidden', '');
        input.focus();
      });
    }

    if (closeResultsBtn && sectionEl) {
      closeResultsBtn.addEventListener('click', function () {
        sectionEl.setAttribute('hidden', '');
      });
    }

    // Suggestion chips
    document.querySelectorAll('[data-search-suggestion]').forEach(function (chip) {
      chip.addEventListener('click', function () {
        var q = chip.getAttribute('data-search-suggestion');
        input.value = q;
        runSearch(q);
      });
    });

    // Support URL query parameter ?q=...
    var urlQuery = window.LegalAidPortal.UI.getQueryParam('q');
    if (urlQuery) {
      input.value = urlQuery;
      runSearch(urlQuery);
    }
  }

  document.addEventListener('DOMContentLoaded', initPortalSearch);

  window.LegalAidPortal.Search = {
    executeLocalSearch: executeLocalSearch,
    init: initPortalSearch
  };
})();
