CREATE TABLE IF NOT EXISTS roles (
    id BIGSERIAL PRIMARY KEY,
    nombre VARCHAR(50) UNIQUE NOT NULL
);

CREATE TABLE IF NOT EXISTS usuarios (
    id BIGSERIAL PRIMARY KEY,
    correo VARCHAR(150) UNIQUE NOT NULL,
    password VARCHAR(255) NOT NULL,
    rol_id BIGINT NOT NULL,
    CONSTRAINT fk_usuario_rol FOREIGN KEY(rol_id) REFERENCES roles(id)
);

CREATE TABLE IF NOT EXISTS empresas (
    nit VARCHAR(20) PRIMARY KEY,
    nombre VARCHAR(150) NOT NULL,
    direccion VARCHAR(200),
    telefono VARCHAR(30)
);

CREATE TABLE IF NOT EXISTS productos (
    codigo VARCHAR(20) PRIMARY KEY,
    nombre VARCHAR(150) NOT NULL,
    caracteristicas TEXT,
    precio_cop NUMERIC(15,2),
    precio_usd NUMERIC(15,2),
    precio_eur NUMERIC(15,2),
    nit_empresa VARCHAR(20),
    CONSTRAINT fk_producto_empresa FOREIGN KEY(nit_empresa) REFERENCES empresas(nit)
);

CREATE TABLE IF NOT EXISTS categorias (
    id BIGSERIAL PRIMARY KEY,
    nombre VARCHAR(100) NOT NULL
);

CREATE TABLE IF NOT EXISTS producto_categoria (
    producto_codigo VARCHAR(20),
    categoria_id BIGINT,
    PRIMARY KEY(producto_codigo, categoria_id),
    FOREIGN KEY(producto_codigo) REFERENCES productos(codigo),
    FOREIGN KEY(categoria_id) REFERENCES categorias(id)
);

CREATE TABLE IF NOT EXISTS clientes (
    id BIGSERIAL PRIMARY KEY,
    nombre VARCHAR(150),
    email VARCHAR(150)
);

CREATE TABLE IF NOT EXISTS ordenes (
    id BIGSERIAL PRIMARY KEY,
    cliente_id BIGINT,
    fecha TIMESTAMP,
    total NUMERIC(15,2),
    FOREIGN KEY(cliente_id) REFERENCES clientes(id)
);

CREATE TABLE IF NOT EXISTS orden_detalle (
    id BIGSERIAL PRIMARY KEY,
    orden_id BIGINT,
    producto_codigo VARCHAR(20),
    cantidad INTEGER,
    precio_unitario NUMERIC(15,2),
    FOREIGN KEY(orden_id) REFERENCES ordenes(id),
    FOREIGN KEY(producto_codigo) REFERENCES productos(codigo)
);

CREATE TABLE IF NOT EXISTS inventario (
    id BIGSERIAL PRIMARY KEY,
    nit_empresa VARCHAR(20),
    producto_codigo VARCHAR(20),
    stock INTEGER,
    FOREIGN KEY(nit_empresa) REFERENCES empresas(nit),
    FOREIGN KEY(producto_codigo) REFERENCES productos(codigo)
);
