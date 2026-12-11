# Legal Aid & Rights Awareness Portal (Frontend)

A complete, responsive, multi-page frontend for a college community awareness project helping citizens in India understand basic legal rights, learn about free legal-aid services, and access verified official government portals.

> **Disclaimer:** This portal provides general legal information and awareness only. It does **not** provide professional legal advice, automatically determine legal eligibility, provide legal representation, or directly connect visitors to lawyers.

## Folder Structure

```text
legal-aid-portal/
├── index.html          # Home page (hero, search, quick categories, featured rights, legal aid, resources, FAQ preview)
├── rights.html         # Know Your Rights (8 categories, keyword filter, clickable cards, detailed modal)
├── legal-aid.html      # Free Legal Aid (Article 39A, Section 12 LSA Act 1987, steps, NALSA & KSLSA)
├── resources.html      # Contact & Resources (verified official websites & contacts with filtering)
├── faq.html            # Frequently Asked Questions (searchable, filterable accordion)
├── css/
│   ├── style.css       # Core design system, typography, components, layout
│   ├── responsive.css  # Desktop, tablet, and mobile breakpoints
│   └── dark-mode.css   # Dark mode theme variables and overrides
├── js/
│   ├── api.js          # Backend-ready API service layer (currently resolves from js/data.js)
│   ├── data.js         # Verified sample dataset for Indian rights, legal aid, resources, FAQs & chatbot intents
│   ├── theme.js        # Light/dark theme toggle persisted in localStorage
│   ├── main.js         # Shared UI: SVG icon library, mobile menu, back-to-top, Rights Detail modal
│   ├── search.js       # Local keyword & natural-language search engine
│   ├── rights.js       # Rights page category filtering and modal triggers
│   ├── legal-aid.js    # Free Legal Aid page dynamic rendering
│   ├── resources.js    # Official resources filtering and rendering
│   ├── faq.js          # Accordion expand/collapse, filtering, and search
│   └── chatbot.js      # Floating Legal Awareness Guide chatbot widget (local demo)
└── assets/
    ├── icons/
    │   └── favicon.svg
    └── images/
        └── justice-emblem.svg
```

## How to Open and Run

1. **Direct Browser Open (`file://`):** Double-click `index.html` to open it directly in Chrome, Edge, or Firefox (classic deferred scripts are used so no bundler or local server is required).
2. **Local HTTP Server (recommended for development):**
   ```bash
   cd legal-aid-portal
   python -m http.server 5500
   ```
   Then open `http://localhost:5500/index.html`.

## Future Java Spring Boot + MySQL Integration

All data calls go through `window.LegalAidPortal.Api` in `js/api.js`. To connect a Spring Boot backend:
1. Set `CONFIG.USE_LOCAL_DATA = false` in `js/api.js`.
2. Set `CONFIG.API_BASE_URL` to your Spring Boot base URL (for example, `http://localhost:8080/api`).
3. Implement matching REST endpoints (`GET /api/categories`, `GET /api/rights`, `GET /api/legal-aid`, `GET /api/resources`, `GET /api/faqs`, `GET /api/search?q=...`, and `POST /api/chatbot/query`).
