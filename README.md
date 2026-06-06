# Lite Thinking - Reto Técnico

Aplicación web full-stack para la gestión de Empresas, Productos e Inventario.

## Stack Tecnológico

- **Backend**: Java 17, Spring Boot 3.3, Spring Security, JWT, Maven
- **Frontend**: Vue 3, Quasar Framework
- **Base de datos**: PostgreSQL (H2 para tests)
- **Infraestructura**: Docker, Docker Compose
- **Testing**: JUnit 5, Mockito, Jacoco (80% cobertura)
- **Documentación**: OpenAPI / Swagger
- **PDF**: OpenPDF
- **Email**: JavaMailSender (SMTP)

## Arquitectura

Clean Architecture / DDD Lite:

```
src/main/java/com/litethinking/
├── domain/          # Entidades, Value Objects, Enums, Repositorios (interfaces)
├── application/     # DTOs, Mappers, Casos de Uso, Validadores
├── infrastructure/  # JPA Entities, Repositorios (adaptadores), Seguridad, Email, PDF
└── entrypoint/      # REST Controllers, Exception Handler
```

## Ejecución Local

### Requisitos
- Java 17+
- Maven 3.9+
- Node.js 20+
- PostgreSQL 16 (opcional para desarrollo local)

### Backend

```bash
cd backend
mvn clean install
mvn spring-boot:run
```

Variables de entorno (o application.properties):
- `DB_HOST`, `DB_PORT`, `DB_NAME`, `DB_USER`, `DB_PASSWORD`
- `JWT_SECRET`
- `MAIL_HOST`, `MAIL_PORT`, `MAIL_USER`, `MAIL_PASSWORD`

### Frontend

```bash
cd frontend
npm install
npm run dev
```

El frontend se sirve en `http://localhost:3000` y proxyea al backend en `http://localhost:8080`.

### Docker Compose

```bash
docker-compose up -d
```

Servicios:
- PostgreSQL: `localhost:5432`
- Backend: `localhost:8080`
- Frontend: `localhost:3000`

## Endpoints API

- `POST /api/v1/auth/login` — Login JWT
- `GET|POST|PUT|DELETE /api/v1/empresas` — CRUD Empresas
- `GET|POST|PUT|DELETE /api/v1/productos` — CRUD Productos
- `GET|POST /api/v1/inventario` — Inventario
- `GET /api/v1/inventario/pdf` — Descargar PDF
- `POST /api/v1/inventario/email` — Enviar PDF por email
- `GET|POST|PUT|DELETE /api/v1/categorias` — CRUD Categorías
- `GET|POST|PUT|DELETE /api/v1/clientes` — CRUD Clientes
- `GET|POST /api/v1/ordenes` — Órdenes
- `GET|POST|DELETE /api/v1/usuarios` — Usuarios

Swagger UI: `http://localhost:8080/swagger-ui.html`

## Credenciales

| Rol | Correo | Contraseña |
|-----|--------|------------|
| ADMIN | admin@litethinking.com | Admin123* |
| EXTERNO | externo@litethinking.com | Visit123* |

## Testing

```bash
cd backend
mvn test
mvn jacoco:report
```

Reporte de cobertura: `target/site/jacoco/index.html`

## Publicación con ngrok

1. Instalar ngrok: `choco install ngrok` (Windows) o descargar desde ngrok.com
2. Autenticar: `ngrok authtoken <TU_TOKEN>`
3. En una terminal, exponer el backend:
   ```bash
   ngrok http 8080
   ```
4. En otra terminal, exponer el frontend:
   ```bash
   ngrok http 3000
   ```
5. Copiar las URLs HTTPS públicas y compartirlas.

Nota: Si usas Docker, expón el puerto del frontend (`3000`) o usa la URL del backend directamente.

## Diagramas

Ver carpeta `docs/` para:
- Diagrama de arquitectura
- Diagrama ER
- Diagrama de secuencia (Login)
- Colección Postman
