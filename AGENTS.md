# AGENTS.md

## Repository State

This repository now contains a **complete** full-stack implementation of the Lite Thinking technical challenge.

## What Exists

- `README.md` — Project overview and execution instructions
- `backend/` — Spring Boot 3.3 application with Clean Architecture
- `frontend/` — Quasar Vue 3 SPA
- `docker-compose.yml` — Multi-service orchestration (PostgreSQL, Backend, Frontend)
- `Dockerfile.backend` — Multi-stage Java build
- `Dockerfile.frontend` — Multi-stage Node.js + Nginx build
- `docs/` — Architecture diagrams (Mermaid) and Postman collection

## Verified Commands

### Backend
```bash
cd backend
mvn clean compile    # Compiles successfully
mvn test             # All tests pass (6 tests)
mvn spring-boot:run  # Starts on port 8080
```

### Frontend
```bash
cd frontend
npm install
npm run dev          # Starts on port 3000
```

### Docker
```bash
docker-compose up -d # Requires Docker daemon
```

## Architecture

Clean Architecture / DDD Lite:
```
src/main/java/com/litethinking/
├── domain/          # model, enums, valueobjects, repository interfaces, service interfaces
├── application/     # dto, mapper, usecase, validator
├── infrastructure/  # persistence (entity, repository, adapter), security, email, pdf, config
└── entrypoint/      # rest controllers, exception handler
```

## Key Technical Decisions

- **Mappers**: Manual (no MapStruct) to avoid annotation processor complexity
- **JWT Library**: `io.jsonwebtoken` (jjwt) 0.12.5
- **PDF Library**: OpenPDF 2.0.2 (uses `java.awt.Color`)
- **Value Objects**: Immutable with validation (Nit, Email, CodigoProducto, Precio, Stock)
- **Testing**: H2 in-memory for integration tests; separate `data-h2.sql` for H2 compatibility
- **BCrypt Hashes**: Real hashes generated via Spring Security Crypto

## Database Schema

Tables: `roles`, `usuarios`, `empresas`, `productos`, `categorias`, `producto_categoria`, `clientes`, `ordenes`, `orden_detalle`, `inventario`

Seed data includes ADMIN and EXTERNO users with real BCrypt passwords.

## API

- Prefix: `/api/v1`
- Swagger UI: `http://localhost:8080/swagger-ui.html`
- JWT Bearer tokens, 60-minute expiration
- Role-based access: ADMIN (full CRUD), EXTERNO (read-only)

## Environment Variables

```properties
DB_HOST=localhost
DB_PORT=5432
DB_NAME=lite_thinking_db
DB_USER=postgres
DB_PASSWORD=postgres
JWT_SECRET=changeme-l1t3-th1nk1ng-s3cr3t-k3y-2026
MAIL_HOST=smtp.gmail.com
MAIL_PORT=587
MAIL_USER=test@gmail.com
MAIL_PASSWORD=password
```

## Open Questions (Resolved)

- Build tool: Maven (confirmed, pom.xml present)
- Frontend structure: Monorepo subdirectory `frontend/`
- Docker Compose: Yes, created

## Notes for Future Agents

- If modifying the PDF service, remember OpenPDF 2.0.2 uses `java.awt.Color` (not `com.lowagie.text.BaseColor`)
- If adding new entities, follow the pattern: Domain model → JPA Entity → Repository Interface → Adapter → Use Case → Controller
- The frontend uses `baseURL: http://localhost:8080/api/v1` in `src/boot/axios.js`
- For H2 test scripts, use `MERGE INTO` instead of `INSERT ... ON CONFLICT`
