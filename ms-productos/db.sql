-- Script para la base de datos de Productos (ms-productos)
-- Motor de Base de Datos: PostgreSQL

-- Crear la tabla 'productos' si no existe
CREATE TABLE IF NOT EXISTS productos (
    id BIGSERIAL PRIMARY KEY,
    name VARCHAR(255) NOT NULL,
    price DOUBLE PRECISION NOT NULL,
    stock INTEGER NOT NULL,
    active BOOLEAN DEFAULT TRUE NOT NULL
);

-- Inserción de datos de prueba opcionales (Semilla/Seed)
INSERT INTO productos (name, price, stock, active) VALUES
('Laptop HP Pavilion', 850.00, 10, true),
('Mouse Inalámbrico Logitech', 25.50, 50, true),
('Teclado Mecánico Redragon', 45.00, 30, true),
('Monitor Gamer 24" ASUS', 180.00, 15, true),
('Audífonos HyperX Cloud II', 89.99, 0, false);
