-- Seed Usuarios
INSERT INTO usuarios (id, nombre, email, capital_disponible, created_at, updated_at)
VALUES 
  ('a1b2c3d4-e5f6-7890-abcd-ef1234567890', 'Juan Pérez', 'juan.perez@email.com', 5000.00, NOW(), NOW()),
  ('b2c3d4e5-f6a7-8901-bcde-f23456789012', 'María García', 'maria.garcia@email.com', 8000.00, NOW(), NOW()),
  ('c3d4e5f6-a7f8-9012-cdef-f34567890123', 'Carlos Mendoza', 'carlos.mendoza@email.com', 12000.00, NOW(), NOW()),
  ('d4e5f6a7-f8a9-0123-defa-f45678901234', 'Ana Gómez', 'ana.gomez@email.com', 3500.00, NOW(), NOW()),
  ('e5f6a7f8-a9a0-1234-efba-f56789012345', 'Luis Rodríguez', 'luis.rodriguez@email.com', 15000.00, NOW(), NOW())
ON CONFLICT (id) DO NOTHING;

-- Seed Productos Financieros
INSERT INTO productos_financieros (id, nombre, descripcion, costo, porcentaje_retorno, activo, created_at, updated_at)
VALUES 
  ('c3d4e5f6-a7f8-9012-cdef-345678901234', 'Fondo Acciones Tech', 'Fondo de inversión en acciones tecnológicas', 1000.00, 8.50, true, NOW(), NOW()),
  ('d4e5f6a7-f8a9-0123-defa-456789012345', 'Bonos Corporativos AAA', 'Bonos corporativos de alta calificación', 500.00, 5.25, true, NOW(), NOW()),
  ('e5f6a7f8-a9a0-1234-efba-567890123456', 'ETF Global', 'ETF que replica índice global diversificado', 1500.00, 12.00, true, NOW(), NOW()),
  ('f6a7f8a9-a0a1-2345-faba-678901234567', 'Fondo de Dividendos', 'Fondo enfocado en acciones con altos dividendos', 800.00, 6.75, true, NOW(), NOW()),
  ('a7b8c9d0-e1f2-3456-abcd-789012345678', 'Criptomonedas High Risk', 'Canasta de principales criptoactivos', 2000.00, 25.00, true, NOW(), NOW()),
  ('b8c9d0e1-f2a3-4567-bcde-890123456789', 'Plazo Fijo Conservador', 'Depósito a plazo fijo en banco líder', 200.00, 4.00, true, NOW(), NOW()),
  ('c9d0e1f2-a3f4-5678-cdef-901234567890', 'Fideicomiso Inmobiliario', 'Inversión en desarrollo de bienes raíces', 3000.00, 15.50, true, NOW(), NOW()),
  ('d0e1f2a3-f4a5-6789-defa-012345678901', 'Cuenta de Ahorro Premium', 'Cuenta de ahorros con tasa preferencial', 100.00, 3.50, true, NOW(), NOW())
ON CONFLICT (id) DO NOTHING;
