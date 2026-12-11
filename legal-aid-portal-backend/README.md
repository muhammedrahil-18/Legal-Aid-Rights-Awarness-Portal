# Legal Aid & Rights Awareness Portal - Backend (Spring Boot + MySQL)

REST API backend for the **Legal Aid & Rights Awareness Portal** (India). Provides general legal awareness, free legal-aid information, verified official government resources, FAQs, keyword-based search, a rule-based chatbot guide, and an optional awareness quiz.

> **Disclaimer:** This backend serves general legal information and educational awareness only. It does **not** provide professional legal advice, is **not** AI-powered, does **not** determine legal eligibility, and does **not** provide legal representation or connect visitors to lawyers.

## Requirements
- Java 17+
- Maven 3.9+
- MySQL 8.x

## MySQL Setup & Running Locally

1. Start MySQL 8 and configure credentials via environment variables (or update `src/main/resources/application.properties`):
   ```powershell
   $env:MYSQL_HOST="localhost"
   $env:MYSQL_PORT="3306"
   $env:MYSQL_DB="legal_aid_portal"
   $env:MYSQL_USER="root"
   $env:MYSQL_PASSWORD="your_mysql_password"
   $env:APP_JWT_SECRET="replace_with_a_long_random_32plus_char_secret"
   $env:APP_ADMIN_PASSWORD="your_admin_password"
   ```
2. Run the Spring Boot application:
   ```powershell
   cd legal-aid-portal-backend
   mvn spring-boot:run
   ```
3. `schema.sql` creates all tables and `FULLTEXT` indexes automatically, and `PortalDataSeeder` seeds verified initial data when tables are empty.
4. Open Swagger UI: `http://localhost:8080/swagger-ui.html`
5. Run automated tests (uses H2 in-memory MySQL mode):
   ```powershell
   mvn test
   ```

## Frontend Integration Example (`js/api.js`)

In the frontend (`legal-aid-portal/js/api.js`), switch `USE_LOCAL_DATA` to `false` and point `API_BASE_URL` to `http://localhost:8080/api`:
```javascript
const API_BASE_URL = 'http://localhost:8080/api';

async function getRightsTopics(categorySlug = 'all') {
  const query = categorySlug !== 'all' ? `?category=${encodeURIComponent(categorySlug)}` : '';
  const res = await fetch(`${API_BASE_URL}/rights${query}`);
  const payload = await res.json();
  return payload.data.items;
}

async function searchPortal(q) {
  const res = await fetch(`${API_BASE_URL}/search?q=${encodeURIComponent(q)}`);
  const payload = await res.json();
  return payload.data;
}

async function sendChatMessage(message) {
  const res = await fetch(`${API_BASE_URL}/chatbot/message`, {
    method: 'POST',
    headers: { 'Content-Type': 'application/json' },
    body: JSON.stringify({ message })
  });
  const payload = await res.json();
  return payload.data;
}
```

Serve the frontend on `http://localhost:5500` (e.g. `python -m http.server 5500`), which is already permitted in `app.cors.allowed-origins`.
