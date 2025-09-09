
# Library System (Chapter 5 — Running Project)

Two collaborating Spring Boot microservices ready for GitHub:

- **book-catalog** (port `8081`): manages books (in‑memory).
- **borrowing-service** (port `8082`): borrows a book and calls `book-catalog` via REST.

> Minimal, self-contained, Maven-based projects. No database required for this phase.

---

## Quick Start (Local)

Open **two terminals**:

### 1) Book Catalog
```bash
cd book-catalog
mvn spring-boot:run
```
It starts on `http://localhost:8081`.

Seed at least one book:
```bash
curl -X POST http://localhost:8081/api/books -H "Content-Type: application/json" -d '{
  "isbn":"978-0-12-345678-9",
  "title":"Clean Architecture",
  "author":"Robert C. Martin",
  "copiesTotal": 5
}'
```

### 2) Borrowing Service
```bash
cd borrowing-service
# Default catalog base URL is http://localhost:8081; override with CATALOG_BASE_URL if needed
mvn spring-boot:run
```

Borrow a book:
```bash
curl -X POST http://localhost:8082/api/borrow -H "Content-Type: application/json" -d '{
  "userId":"6e2c9c55-8e57-4a6e-8b1f-bb7c0f1f5c11",
  "isbn":"978-0-12-345678-9",
  "borrowDate":"2025-09-09",
  "dueDate":"2025-09-23"
}'
```

---

## Run with Docker (optional)

Build images:
```bash
docker compose build
```

Run:
```bash
docker compose up
```

Then call the APIs as above but with container ports (`8081` and `8082`).

---

## Project Layout
```
library-system/
  book-catalog/
  borrowing-service/
  docker-compose.yml
  README.md
  .gitignore
```

---

## Notes
- The services use **in-memory** stores for phase 1 to keep things simple.
- `borrowing-service` calls `book-catalog` using Spring `WebClient`.
- For production, plug databases, add tests and CI, and consider gRPC for internal calls.
- Add your GitHub link into your homework PDF after pushing this folder.

## Push to GitHub
```bash
cd library-system
git init
git add .
git commit -m "feat: chapter 5 running project (book-catalog + borrowing-service)"
git branch -M main
git remote add origin https://github.com/<your-username>/library-system.git
git push -u origin main
```
