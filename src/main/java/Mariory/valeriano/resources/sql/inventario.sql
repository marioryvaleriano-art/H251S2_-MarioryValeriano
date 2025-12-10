CREATE DATABASE IF NOT EXISTS inventario_computadoras;
USE inventario_computadoras;


DROP TABLE IF EXISTS computer;

CREATE TABLE computer (
                          codigo INT NOT NULL AUTO_INCREMENT,
                          tipoEquipo VARCHAR(50) NOT NULL,
                          marca VARCHAR(50) NOT NULL,
                          modelo VARCHAR(50) NOT NULL,
                          sistemaOperativo VARCHAR(50) NOT NULL,
                          ram INT NOT NULL,
                          almacenamiento INT NOT NULL,
                          fechaMantenimiento VARCHAR(20),
                          fechaRegistro VARCHAR(20),
                          estado VARCHAR(20) DEFAULT 'activo',
                          PRIMARY KEY (codigo)
);

INSERT INTO computer (tipoEquipo, marca, modelo, sistemaOperativo, ram, almacenamiento, fechaMantenimiento, fechaRegistro, estado)
VALUES
    ('Laptop', 'HP', 'ProBook 450', 'Windows 10', 8, 500, '2025-12-01', '2025-12-09', 'activo'),
    ('PC de escritorio', 'Dell', 'Optiplex 3080', 'Windows 11', 16, 1000, '2025-11-15', '2025-12-09', 'activo'),
    ('Laptop', 'Lenovo', 'ThinkPad X1', 'Windows 11', 16, 512, '2025-10-20', '2025-12-09', 'activo'),
    ('PC de escritorio', 'Asus', 'ROG Strix', 'Windows 10', 32, 2000, '2025-09-30', '2025-12-09', 'inactivo'),
    ('Laptop', 'Acer', 'Aspire 5', 'Windows 10', 8, 256, '2025-11-05', '2025-12-09', 'activo');

SELECT * FROM computer;
