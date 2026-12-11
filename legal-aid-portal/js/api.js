/**
 * api.js
 * Frontend Data & API Service Abstraction Layer.
 *
 * Currently configured to read from local sample data (js/data.js).
 * When integrating with a Java Spring Boot + MySQL backend:
 * 1. Set USE_LOCAL_DATA = false
 * 2. Update API_BASE_URL to your Spring Boot server URL (e.g., '/api' or 'http://localhost:8080/api')
 * 3. Implement matching REST endpoints in Spring Boot controllers.
 */
(function () {
  'use strict';

  window.LegalAidPortal = window.LegalAidPortal || {};

  var CONFIG = {
    USE_LOCAL_DATA: true,
    API_BASE_URL: 'http://localhost:8080/api'
  };

  function getDataStore() {
    return window.LegalAidPortal.Data || {
      categories: [],
      rightsTopics: [],
      legalAidInfo: {},
      resources: [],
      faqs: [],
      chatbotIntents: []
    };
  }

  function fetchJson(endpoint, options) {
    return fetch(CONFIG.API_BASE_URL + endpoint, options).then(function (response) {
      if (!response.ok) {
        throw new Error('API request failed with status ' + response.status);
      }
      return response.json();
    });
  }

  var Api = {
    config: CONFIG,

    /** Future endpoint: GET /api/categories */
    getCategories: function () {
      if (CONFIG.USE_LOCAL_DATA) {
        return Promise.resolve(getDataStore().categories.slice());
      }
      return fetchJson('/categories');
    },

    /** Future endpoint: GET /api/rights?category=... */
    getRightsTopics: function (categoryId) {
      if (CONFIG.USE_LOCAL_DATA) {
        var topics = getDataStore().rightsTopics.slice();
        if (categoryId && categoryId !== 'all') {
          topics = topics.filter(function (item) {
            return item.categoryId === categoryId;
          });
        }
        return Promise.resolve(topics);
      }
      var query = categoryId && categoryId !== 'all' ? '?category=' + encodeURIComponent(categoryId) : '';
      return fetchJson('/rights' + query);
    },

    /** Future endpoint: GET /api/rights/{id} */
    getRightById: function (id) {
      if (CONFIG.USE_LOCAL_DATA) {
        var found = getDataStore().rightsTopics.find(function (item) {
          return item.id === id;
        });
        return Promise.resolve(found || null);
      }
      return fetchJson('/rights/' + encodeURIComponent(id));
    },

    /** Future endpoint: GET /api/legal-aid */
    getLegalAidInfo: function () {
      if (CONFIG.USE_LOCAL_DATA) {
        return Promise.resolve(getDataStore().legalAidInfo);
      }
      return fetchJson('/legal-aid');
    },

    /** Future endpoint: GET /api/resources?category=... */
    getResources: function (category) {
      if (CONFIG.USE_LOCAL_DATA) {
        var list = getDataStore().resources.slice();
        if (category && category !== 'all') {
          list = list.filter(function (res) {
            return res.category === category;
          });
        }
        return Promise.resolve(list);
      }
      var query = category && category !== 'all' ? '?category=' + encodeURIComponent(category) : '';
      return fetchJson('/resources' + query);
    },

    /** Future endpoint: GET /api/faqs?category=... */
    getFaqs: function (category) {
      if (CONFIG.USE_LOCAL_DATA) {
        var faqs = getDataStore().faqs.slice();
        if (category && category !== 'all') {
          faqs = faqs.filter(function (faq) {
            return faq.category === category;
          });
        }
        return Promise.resolve(faqs);
      }
      var query = category && category !== 'all' ? '?category=' + encodeURIComponent(category) : '';
      return fetchJson('/faqs' + query);
    },

    /**
     * Future endpoint: GET /api/search?q=...
     * Delegates to local search engine when USE_LOCAL_DATA is true.
     */
    searchPortal: function (queryText) {
      if (CONFIG.USE_LOCAL_DATA) {
        if (window.LegalAidPortal.Search && typeof window.LegalAidPortal.Search.executeLocalSearch === 'function') {
          return Promise.resolve(window.LegalAidPortal.Search.executeLocalSearch(queryText));
        }
        return Promise.resolve([]);
      }
      return fetchJson('/search?q=' + encodeURIComponent(queryText));
    },

    /**
     * Future endpoint: POST /api/chatbot/query
     * Sends user message to Spring Boot backend when connected; uses local rule matching in demo mode.
     */
    sendChatQuery: function (messageText) {
      if (CONFIG.USE_LOCAL_DATA) {
        if (window.LegalAidPortal.Chatbot && typeof window.LegalAidPortal.Chatbot.matchLocalIntent === 'function') {
          return Promise.resolve(window.LegalAidPortal.Chatbot.matchLocalIntent(messageText));
        }
        return Promise.resolve({
          response: 'This demo chatbot provides general legal awareness from local portal data.',
          links: []
        });
      }
      return fetchJson('/chatbot/query', {
        method: 'POST',
        headers: { 'Content-Type': 'application/json' },
        body: JSON.stringify({ message: messageText })
      });
    }
  };

  window.LegalAidPortal.Api = Api;
})();
