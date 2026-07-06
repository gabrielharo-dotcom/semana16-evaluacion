-- ============================================================================
--  Sistema de Reservas - Script de bases de datos (Evaluacion 04)
--  Cada microservicio tiene su PROPIA base de datos. No se comparten tablas.
--
--  Ejecucion (MySQL):
--     mysql -u root -p < database-setup.sql
--
--  Nota: los microservicios usan ddl-auto=update, por lo que Hibernate crea
--  las tablas automaticamente al arrancar. Este script las crea igualmente y
--  agrega datos de ejemplo para poder probar de inmediato.
-- ============================================================================

-- ----------------------------- CLIENTE --------------------------------------
CREATE DATABASE IF NOT EXISTS bd_cliente_dev
  CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
USE bd_cliente_dev;

CREATE TABLE IF NOT EXISTS cliente (
  id        BIGINT AUTO_INCREMENT PRIMARY KEY,
  nombre    VARCHAR(255),
  apellidos VARCHAR(255),
  direccion VARCHAR(255),
  telefono  VARCHAR(255),
  nro_dni   VARCHAR(255),
  estado    VARCHAR(255)
);

INSERT INTO cliente (nombre, apellidos, direccion, telefono, nro_dni, estado) VALUES
  ('Gabriel', 'Haro Vargas',   'Av. Siempre Viva 123', '987654321', '70123456', 'ACTIVO'),
  ('Maria',   'Perez Lopez',   'Jr. Las Flores 456',   '912345678', '70999888', 'ACTIVO'),
  ('Carlos',  'Ramirez Soto',  'Calle Union 789',      '900112233', '70555444', 'ACTIVO');

-- ----------------------------- SERVICIO -------------------------------------
CREATE DATABASE IF NOT EXISTS bd_servicio_dev
  CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
USE bd_servicio_dev;

CREATE TABLE IF NOT EXISTS servicio (
  id     BIGINT AUTO_INCREMENT PRIMARY KEY,
  nombre VARCHAR(255),
  estado VARCHAR(255)
);

INSERT INTO servicio (nombre, estado) VALUES
  ('Corte de cabello',    'ACTIVO'),
  ('Consulta medica',     'ACTIVO'),
  ('Masaje relajante',    'ACTIVO'),
  ('Asesoria legal',      'INACTIVO');

-- ----------------------------- RESERVA --------------------------------------
CREATE DATABASE IF NOT EXISTS bd_reserva_dev
  CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
USE bd_reserva_dev;

CREATE TABLE IF NOT EXISTS reserva (
  id          BIGINT AUTO_INCREMENT PRIMARY KEY,
  cliente_id  BIGINT,
  servicio_id BIGINT,
  cantidad    INT,
  estado      VARCHAR(255)
);

INSERT INTO reserva (cliente_id, servicio_id, cantidad, estado) VALUES
  (1, 1, 1, 'CONFIRMADA'),
  (2, 3, 2, 'PENDIENTE');
