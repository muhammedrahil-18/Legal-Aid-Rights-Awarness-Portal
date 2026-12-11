# Legal Aid & Rights Awareness Portal

A complete college community web application designed to help citizens in India understand basic legal rights, learn about free legal-aid services (Article 39A & Legal Services Authorities Act, 1987), and access verified official government portals.

> **Disclaimer:** This project provides general legal information and awareness only. It does **not** provide professional legal advice, is **not** AI-powered, does **not** determine legal eligibility, and does **not** provide legal representation or connect visitors to lawyers.

## Repository Structure

- `legal-aid-portal/` — Multi-page responsive frontend (HTML5, CSS3, Vanilla JavaScript)
- `legal-aid-portal-backend/` — REST API backend (Java 17, Spring Boot 3, Spring Data JPA, MySQL 8, Spring Security + JWT, Swagger/OpenAPI)

## Quick Start

### 1. Run Frontend
Open `legal-aid-portal/index.html` directly in a browser, or serve locally:
```powershell
cd legal-aid-portal
python -m http.server 5500
```

### 2. Run Backend
Configure MySQL 8 credentials (via environment variables or `application.properties`) and run:
```powershell
cd legal-aid-portal-backend
mvn spring-boot:run
```
Swagger UI: `http://localhost:8080/swagger-ui.html`
