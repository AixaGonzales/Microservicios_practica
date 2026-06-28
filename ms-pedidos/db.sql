-- Script para la base de datos de Pedidos (ms-pedidos)
-- Motor de Base de Datos: PostgreSQL

-- Crear la tabla 'pedidos' si no existe
CREATE TABLE IF NOT EXISTS pedidos (
    id BIGSERIAL PRIMARY KEY,
    product_id VARCHAR(255) NOT NULL, -- Mapeado con productId (String) en el modelo Java
    quantity INTEGER NOT NULL,
    total DOUBLE PRECISION NOT NULL,
    price DOUBLE PRECISION NOT NULL,
    status VARCHAR(50) NOT NULL,       -- Ej: 'CONFIRMADO', 'CANCELADO', 'PENDIENTE'
    fecha TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP
);

-- Inserción de datos de prueba opcionales (Semilla/Seed)
INSERT INTO pedidos (product_id, quantity, total, price, status, fecha) VALUES
('1', 2, 1700.00, 850.00, 'CONFIRMADO', CURRENT_TIMESTAMP),
('2', 1, 25.50, 25.50, 'CONFIRMADO', CURRENT_TIMESTAMP);
