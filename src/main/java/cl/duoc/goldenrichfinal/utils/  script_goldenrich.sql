DROP DATABASE IF EXISTS goldenrich_db;
CREATE DATABASE goldenrich_db CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
USE goldenrich_db;

CREATE TABLE proveedores (
                             rut_empresa VARCHAR(15) PRIMARY KEY,
                             razon_social VARCHAR(100) NOT NULL,
                             correo_contacto VARCHAR(100) NOT NULL,
                             pais_origen VARCHAR(50) NOT NULL
);

CREATE TABLE vehiculos (
                           codigo VARCHAR(10) PRIMARY KEY,
                           tipo VARCHAR(20) NOT NULL,
                           marca VARCHAR(50) NOT NULL,
                           modelo VARCHAR(50) NOT NULL,
                           anio INT NOT NULL,
                           fecha_ingreso DATE NOT NULL,
                           precio_base DOUBLE NOT NULL,
                           es_nuevo BOOLEAN NOT NULL,
                           estado_comercial VARCHAR(30) NOT NULL,
                           rut_proveedor VARCHAR(15) NOT NULL,
                           tipo_carroceria VARCHAR(30),
                           tipo_transmision VARCHAR(30),
                           corridas_asientos INT,
                           traccion VARCHAR(20),
                           capacidad_carga INT,
                           tipo_cabina VARCHAR(20),
                           FOREIGN KEY (rut_proveedor) REFERENCES proveedores(rut_empresa)
);

INSERT INTO proveedores (rut_empresa, razon_social, correo_contacto, pais_origen) VALUES
                                                                                      ('76.111.222-3', 'Importadora Nippon Motors Ltda.', 'ventas@nipponmotors.cl', 'Japón'),
                                                                                      ('77.333.444-5', 'EuroAuto Chile S.A.', 'contacto@euroauto.cl', 'Alemania'),
                                                                                      ('78.555.666-7', 'América Trucks SpA', 'flotas@americatrucks.cl', 'Estados Unidos');

INSERT INTO vehiculos VALUES
                          ('AUT1001', 'Automóvil', 'Toyota', 'Corolla', 2026, '2026-11-15', 18000000, TRUE, 'Disponible', '76.111.222-3', 'Sedán', 'Automática', NULL, NULL, NULL, NULL),
                          ('AUT2045', 'Automóvil', 'BMW', 'M240i', 2025, '2026-10-20', 42000000, FALSE, 'En Preparación', '77.333.444-5', 'Coupé', 'Automática', NULL, NULL, NULL, NULL),
                          ('SUV3010', 'SUV', 'Mazda', 'CX-90', 2026, '2026-12-01', 36000000, TRUE, 'Disponible', '76.111.222-3', NULL, NULL, 3, 'AWD', NULL, NULL),
                          ('CAM4088', 'Camioneta', 'Ford', 'Ranger XLT', 2025, '2026-11-28', 29500000, TRUE, 'Reservado', '78.555.666-7', NULL, NULL, NULL, NULL, 1100, 'Doble');