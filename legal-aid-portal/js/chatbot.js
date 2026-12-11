/**
 * chatbot.js
 * Floating interactive Chatbot Assistant (Frontend Demo using local data).
 * Clearly states it is NOT real AI and NOT professional legal advice.
 * Structured via Api.sendChatQuery() so a Java Spring Boot endpoint can power it later.
 */
(function () {
  'use strict';

  window.LegalAidPortal = window.LegalAidPortal || {};

  function matchLocalIntent(messageText) {
    var q = String(messageText || '').toLowerCase().trim();
    var Data = window.LegalAidPortal.Data;
    var intents = (Data && Data.chatbotIntents) || [];

    var bestIntent = null;
    var bestScore = 0;

    intents.forEach(function (intent) {
      var score = 0;
      (intent.keywords || []).forEach(function (kw) {
        if (q.indexOf(kw.toLowerCase()) !== -1) {
          score += kw.split(' ').length + 1;
        }
      });
      if (score > bestScore) {
        bestScore = score;
        bestIntent = intent;
      }
    });

    if (bestIntent && bestScore > 0) {
      return {
        response: bestIntent.response,
        links: bestIntent.links || []
      };
    }

    return {
      response: 'I could not find an exact match in the local sample guide for that question. You can browse our Know Your Rights categories, check the FAQ page, or visit official portals like NALSA (nalsa.gov.in) and India Code (indiacode.nic.in).',
      links: [
        { label: 'Know Your Rights', href: 'rights.html' },
        { label: 'Free Legal Aid', href: 'legal-aid.html' },
        { label: 'Official Resources', href: 'resources.html' }
      ]
    };
  }

  function initChatbot() {
    if (document.getElementById('legalChatbotFab')) return;

    var Icons = window.LegalAidPortal.Icons;
    var UI = window.LegalAidPortal.UI;
    var Api = window.LegalAidPortal.Api;
    if (!Icons || !UI || !Api) return;

    var container = document.createElement('div');
    container.innerHTML =
      '<button type="button" id="legalChatbotFab" class="chatbot-fab" aria-expanded="false" aria-controls="legalChatbotWindow">' +
      '  ' + Icons.get('message-square', 20) +
      '  <span>Legal Help Guide</span>' +
      '</button>' +
      '<section id="legalChatbotWindow" class="chatbot-window" role="dialog" aria-label="Legal Awareness Assistant" hidden>' +
      '  <header class="chatbot-header">' +
      '    <div class="chatbot-header__title-wrap">' +
      '      <div class="chatbot-header__avatar">' + Icons.get('scale', 18) + '</div>' +
      '      <div>' +
      '        <h2 class="chatbot-header__title">Legal Awareness Guide</h2>' +
      '        <p class="chatbot-header__subtitle">Automated Demo · Local Information</p>' +
      '      </div>' +
      '    </div>' +
      '    <div class="chatbot-header__actions">' +
      '      <button type="button" id="chatbotClearBtn" class="chatbot-header__btn" title="Clear chat history" aria-label="Clear chat history">' +
               Icons.get('trash', 16) +
      '      </button>' +
      '      <button type="button" id="chatbotCloseBtn" class="chatbot-header__btn" title="Close chat" aria-label="Close chat">' +
               Icons.get('x', 17) +
      '      </button>' +
      '    </div>' +
      '  </header>' +
      '  <div class="chatbot-disclaimer">' +
      '    <strong>Disclaimer:</strong> Automated responses provide general legal awareness from sample data—not AI counsel or professional legal advice.' +
      '  </div>' +
      '  <div id="chatbotMessages" class="chatbot-messages" aria-live="polite"></div>' +
      '  <div class="chatbot-quick-prompts">' +
      '    <button type="button" class="chatbot-chip" data-chat-prompt="What is NALSA?">What is NALSA?</button>' +
      '    <button type="button" class="chatbot-chip" data-chat-prompt="Who is eligible for free legal aid?">Free legal aid</button>' +
      '    <button type="button" class="chatbot-chip" data-chat-prompt="What are fundamental rights?">Fundamental rights</button>' +
      '    <button type="button" class="chatbot-chip" data-chat-prompt="How does RTI work?">RTI Act</button>' +
      '    <button type="button" class="chatbot-chip" data-chat-prompt="Consumer rights complaint">Consumer rights</button>' +
      '  </div>' +
      '  <form id="chatbotForm" class="chatbot-form">' +
      '    <label for="chatbotInput" class="sr-only">Ask a legal awareness question</label>' +
      '    <input id="chatbotInput" type="text" class="chatbot-input" placeholder="Ask about rights, NALSA, RTI..." autocomplete="off" />' +
      '    <button type="submit" class="chatbot-send" aria-label="Send message">' +
      '      <span>Send</span>' + Icons.get('send', 15) +
      '    </button>' +
      '  </form>' +
      '</section>';

    document.body.appendChild(container);

    var fab = document.getElementById('legalChatbotFab');
    var chatWin = document.getElementById('legalChatbotWindow');
    var closeBtn = document.getElementById('chatbotCloseBtn');
    var clearBtn = document.getElementById('chatbotClearBtn');
    var messagesEl = document.getElementById('chatbotMessages');
    var form = document.getElementById('chatbotForm');
    var input = document.getElementById('chatbotInput');

    function appendMessage(sender, text, links) {
      var msg = document.createElement('div');
      msg.className = 'chat-msg ' + (sender === 'user' ? 'chat-msg--user' : 'chat-msg--bot');

      var p = document.createElement('div');
      p.textContent = text;
      msg.appendChild(p);

      if (links && links.length > 0) {
        var linksWrap = document.createElement('div');
        linksWrap.className = 'chat-msg__links';
        links.forEach(function (lnk) {
          var a = document.createElement('a');
          a.className = 'chat-msg__link';
          a.href = lnk.href;
          if (lnk.external) {
            a.target = '_blank';
            a.rel = 'noopener noreferrer';
            a.innerHTML = UI.escapeHtml(lnk.label) + ' ' + Icons.get('external-link', 12);
          } else {
            a.textContent = lnk.label;
          }
          linksWrap.appendChild(a);
        });
        msg.appendChild(linksWrap);
      }

      messagesEl.appendChild(msg);
      messagesEl.scrollTop = messagesEl.scrollHeight;
    }

    function addWelcomeMessage() {
      appendMessage(
        'bot',
        'Welcome to the Legal Aid & Rights Awareness Guide. Ask a question about Fundamental Rights, Free Legal Aid, NALSA/KSLSA, Consumer Rights, or RTI.',
        [
          { label: 'Know Your Rights', href: 'rights.html' },
          { label: 'Free Legal Aid', href: 'legal-aid.html' }
        ]
      );
    }

    function openChat() {
      chatWin.removeAttribute('hidden');
      fab.setAttribute('aria-expanded', 'true');
      input.focus();
    }

    function closeChat() {
      chatWin.setAttribute('hidden', '');
      fab.setAttribute('aria-expanded', 'false');
      fab.focus();
    }

    function handleUserQuery(rawText) {
      var text = String(rawText || '').trim();
      if (!text) return;

      appendMessage('user', text);
      input.value = '';

      Api.sendChatQuery(text).then(function (reply) {
        appendMessage('bot', reply.response, reply.links);
      }).catch(function () {
        appendMessage('bot', 'Unable to fetch response right now. Please try browsing the portal pages or official links.');
      });
    }

    fab.addEventListener('click', function () {
      if (chatWin.hasAttribute('hidden')) {
        openChat();
      } else {
        closeChat();
      }
    });

    closeBtn.addEventListener('click', closeChat);

    clearBtn.addEventListener('click', function () {
      messagesEl.innerHTML = '';
      addWelcomeMessage();
      input.focus();
    });

    form.addEventListener('submit', function (e) {
      e.preventDefault();
      handleUserQuery(input.value);
    });

    container.querySelectorAll('[data-chat-prompt]').forEach(function (chip) {
      chip.addEventListener('click', function () {
        handleUserQuery(chip.getAttribute('data-chat-prompt'));
      });
    });

    document.addEventListener('keydown', function (e) {
      if (e.key === 'Escape' && !chatWin.hasAttribute('hidden')) {
        closeChat();
      }
    });

    addWelcomeMessage();
  }

  document.addEventListener('DOMContentLoaded', initChatbot);

  window.LegalAidPortal.Chatbot = {
    matchLocalIntent: matchLocalIntent,
    init: initChatbot
  };
})();
