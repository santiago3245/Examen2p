-- Script de inicialización para AndesFin
-- Se ejecuta automáticamente al levantar el contenedor MySQL

SET NAMES utf8mb4;
SET FOREIGN_KEY_CHECKS = 0;

-- Crear base de datos si no existe
CREATE DATABASE IF NOT EXISTS andesfin;
USE andesfin;

-- Tabla Usuario
CREATE TABLE IF NOT EXISTS usuario (
    id BINARY(16) NOT NULL PRIMARY KEY,
    nombre VARCHAR(255) NOT NULL,
    email VARCHAR(255) NOT NULL UNIQUE,
    capital_disponible DECIMAL(10, 2) NOT NULL,
    fecha_creacion DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
    fecha_actualizacion DATETIME,
    CONSTRAINT uk_usuario_email UNIQUE (email),
    KEY idx_usuario_email (email)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

-- Tabla ProductoFinanciero
CREATE TABLE IF NOT EXISTS producto_financiero (
    id BINARY(16) NOT NULL PRIMARY KEY,
    nombre VARCHAR(255) NOT NULL,
    descripcion TEXT NOT NULL,
    costo DECIMAL(10, 2) NOT NULL,
    porcentaje_retorno DECIMAL(5, 2) NOT NULL,
    activo BOOLEAN NOT NULL DEFAULT TRUE,
    fecha_creacion DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
    fecha_actualizacion DATETIME,
    KEY idx_activo (activo)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

-- Tabla Simulacion
CREATE TABLE IF NOT EXISTS simulacion (
    id BINARY(16) NOT NULL PRIMARY KEY,
    usuario_id BINARY(16) NOT NULL,
    fecha_simulacion DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
    capital_disponible DECIMAL(10, 2) NOT NULL,
    ganancia_total DECIMAL(10, 2) NOT NULL,
    costo_total DECIMAL(10, 2) NOT NULL,
    capital_restante DECIMAL(10, 2),
    retorno_total_porcentaje DECIMAL(5, 2),
    eficiencia_capital DECIMAL(5, 2),
    mensaje VARCHAR(500),
    CONSTRAINT fk_simulacion_usuario FOREIGN KEY (usuario_id) REFERENCES usuario(id) ON DELETE CASCADE,
    KEY idx_usuario_id (usuario_id),
    KEY idx_fecha_simulacion (fecha_simulacion)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

-- Tabla SimulacionProducto
CREATE TABLE IF NOT EXISTS simulacion_producto (
    id BINARY(16) NOT NULL PRIMARY KEY,
    simulacion_id BINARY(16) NOT NULL,
    nombre VARCHAR(255) NOT NULL,
    precio DECIMAL(10, 2) NOT NULL,
    porcentaje_ganancia DECIMAL(5, 2) NOT NULL,
    ganancia_esperada DECIMAL(10, 2) NOT NULL,
    riesgo DECIMAL(3, 1),
    orden_seleccion INT,
    CONSTRAINT fk_simulacion_producto FOREIGN KEY (simulacion_id) REFERENCES simulacion(id) ON DELETE CASCADE,
    CONSTRAINT uk_simulacion_producto_nombre UNIQUE (simulacion_id, nombre),
    KEY idx_simulacion_id (simulacion_id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

SET FOREIGN_KEY_CHECKS = 1;

-- Insertar Usuarios (5 mínimo)
INSERT INTO usuario (id, nombre, email, capital_disponible) VALUES
(UNHEX(REPLACE('a1b2c3d4-e5f6-1890-abcd-ef1234567890', '-', '')), 'Juan Pérez', 'juan.perez@email.com', 5000.00),
(UNHEX(REPLACE('b2c3d4e5-a6b7-2901-bcde-fa3456789012', '-', '')), 'María García', 'maria.garcia@email.com', 8000.00),
(UNHEX(REPLACE('c3d4e5f6-a7b8-3012-cdef-ab5678901234', '-', '')), 'Carlos López', 'carlos.lopez@email.com', 3500.00),
(UNHEX(REPLACE('d4e5f6a7-a8b9-4123-defb-cd6789012345', '-', '')), 'Ana Martínez', 'ana.martinez@email.com', 12000.00),
(UNHEX(REPLACE('e5f6a7b8-a9c0-5234-efac-de7890123456', '-', '')), 'Roberto Sánchez', 'roberto.sanchez@email.com', 4500.00);

-- Insertar Productos Financieros (8 mínimo con diferentes costos y retornos)
INSERT INTO producto_financiero (id, nombre, descripcion, costo, porcentaje_retorno, activo) VALUES
(UNHEX(REPLACE('f6a7b8c9-a0b1-6345-fabc-df8901234567', '-', '')), 'Fondo Acciones Tech', 'Fondo de inversión en acciones tecnológicas', 1000.00, 8.50, TRUE),
(UNHEX(REPLACE('a7b8c9d0-a1b2-7456-fbcd-ef9012345678', '-', '')), 'Bonos Corporativos AAA', 'Bonos corporativos de alta calificación', 500.00, 5.25, TRUE),
(UNHEX(REPLACE('b8c9d0e1-a2b3-8567-fcde-fa0123456789', '-', '')), 'ETF Global', 'ETF de cobertura global con renta variable', 1500.00, 12.00, TRUE),
(UNHEX(REPLACE('c9d0e1f2-a3b4-9678-fdef-ab1234567890', '-', '')), 'Fondo de Dividendos', 'Fondo enfocado en empresas de alto dividendo', 800.00, 6.75, TRUE),
(UNHEX(REPLACE('d0e1f2a3-a4b5-0789-feab-bc2345678901', '-', '')), 'Bonos del Tesoro', 'Bonos del tesoro a corto plazo', 1200.00, 4.50, TRUE),
(UNHEX(REPLACE('e1f2a3b4-a5b6-1890-fbbc-cd3456789012', '-', '')), 'Fondo Conservador', 'Fondo conservador de renta fija', 600.00, 3.25, TRUE),
(UNHEX(REPLACE('f2a3b4c5-a6b7-2901-fccd-de4567890123', '-', '')), 'Fondos de Crowdfunding', 'Fondo de inversión en crowdfunding regulado', 400.00, 14.50, TRUE),
(UNHEX(REPLACE('a3b4c5d6-a7b8-3012-fdde-ef5678901234', '-', '')), 'Acciones Blue Chip', 'Acciones de empresas líderes del sector', 1200.00, 9.50, TRUE);

-- Nota: Las simulaciones se crean automáticamente cuando se usan los endpoints
-- Este script proporciona datos de prueba iniciales para evaluación inmediata
