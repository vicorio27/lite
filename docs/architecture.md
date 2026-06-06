# Diagramas de Arquitectura

> **Archivos PlantUML disponibles:**
> - `docs/c4-container.puml` — C4 Container
> - `docs/clean-architecture-layers.puml` — Capas Clean Architecture
> - `docs/backend-components.puml` — Componentes del Backend
> - `docs/er-diagram.puml` — Modelo Entidad-Relacion
> - `docs/sequence-login.puml` — Secuencia Login
> - `docs/deployment.puml` — Despliegue Docker Compose

## Diagrama de Arquitectura (C4 - Container)

```mermaid
graph LR
    Usuario((Usuario))
    Usuario -->|HTTP| Frontend[Frontend<br/>Vue 3 + Quasar<br/>localhost:3000]
    Frontend -->|REST API /api/v1| Backend[Backend<br/>Spring Boot 3<br/>localhost:8080]
    Backend -->|JDBC| PostgreSQL[(PostgreSQL<br/>localhost:5432)]
    Backend -->|SMTP| Email[Servidor Email]
    Backend -->|PDF| PDF[Reportes PDF]
```

## Diagrama ER

```mermaid
erDiagram
    ROLES ||--o{ USUARIOS : tiene
    EMPRESAS ||--o{ PRODUCTOS : posee
    PRODUCTOS ||--o{ PRODUCTO_CATEGORIA : pertenece
    CATEGORIAS ||--o{ PRODUCTO_CATEGORIA : contiene
    CLIENTES ||--o{ ORDENES : realiza
    ORDENES ||--o{ ORDEN_DETALLE : contiene
    PRODUCTOS ||--o{ ORDEN_DETALLE : incluye
    EMPRESAS ||--o{ INVENTARIO : registra
    PRODUCTOS ||--o{ INVENTARIO : tiene

    ROLES {
        bigint id PK
        varchar nombre
    }
    USUARIOS {
        bigint id PK
        varchar correo
        varchar password
        bigint rol_id FK
    }
    EMPRESAS {
        varchar nit PK
        varchar nombre
        varchar direccion
        varchar telefono
    }
    PRODUCTOS {
        varchar codigo PK
        varchar nombre
        text caracteristicas
        numeric precio_cop
        numeric precio_usd
        numeric precio_eur
        varchar nit_empresa FK
    }
    CATEGORIAS {
        bigint id PK
        varchar nombre
    }
    PRODUCTO_CATEGORIA {
        varchar producto_codigo PK,FK
        bigint categoria_id PK,FK
    }
    CLIENTES {
        bigint id PK
        varchar nombre
        varchar email
    }
    ORDENES {
        bigint id PK
        bigint cliente_id FK
        timestamp fecha
        numeric total
    }
    ORDEN_DETALLE {
        bigint id PK
        bigint orden_id FK
        varchar producto_codigo FK
        int cantidad
        numeric precio_unitario
    }
    INVENTARIO {
        bigint id PK
        varchar nit_empresa FK
        varchar producto_codigo FK
        int stock
    }
```

## Diagrama de Secuencia - Login

```mermaid
sequenceDiagram
    actor Usuario
    participant Frontend
    participant AuthController
    participant LoginUseCase
    participant UsuarioRepository
    participant PasswordEncoder
    participant JwtTokenProvider

    Usuario->>Frontend: correo + password
    Frontend->>AuthController: POST /api/v1/auth/login
    AuthController->>LoginUseCase: execute(request)
    LoginUseCase->>UsuarioRepository: findByCorreo(correo)
    UsuarioRepository-->>LoginUseCase: Usuario
    LoginUseCase->>PasswordEncoder: matches(raw, encoded)
    PasswordEncoder-->>LoginUseCase: true
    LoginUseCase->>JwtTokenProvider: generateToken(usuario)
    JwtTokenProvider-->>LoginUseCase: JWT
    LoginUseCase-->>AuthController: AuthResponseDto
    AuthController-->>Frontend: {token, tipo, correo, rol}
    Frontend-->>Usuario: Dashboard
```

## Clean Architecture Layers

```mermaid
graph TB
    subgraph Entrypoint
        REST[REST Controllers]
    end
    subgraph Application
        UC[Use Cases]
        DTO[DTOs]
        MAP[Mappers]
        VAL[Validators]
    end
    subgraph Domain
        ENT[Entities]
        VO[Value Objects]
        REP[Repository Interfaces]
        DS[Domain Services]
    end
    subgraph Infrastructure
        JPA[JPA Entities]
        ADP[Repository Adapters]
        SEC[Security]
        MAIL[Email Service]
        PDF[PDF Service]
    end

    REST --> UC
    UC --> DTO
    UC --> MAP
    UC --> VAL
    UC --> ENT
    UC --> VO
    UC --> REP
    DS --> ENT
    DS --> VO
    ADP --> JPA
    ADP -.->|implements| REP
    SEC --> DS
    MAIL --> DS
    PDF --> DS
```
