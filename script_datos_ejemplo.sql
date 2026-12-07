-- Ejemplo de datos base (ejecutar despues de crear tablas)
INSERT IGNORE INTO tipo_dispositivo (nombre) VALUES ('Laptop'), ('Celular'), ('Tablet'), ('Computadora de escritorio');

INSERT IGNORE INTO tecnico (nombre_completo, activo) VALUES
('Juan Perez', 1),
('Maria Lopez', 1);

-- 10 registros de ejemplo (ajusta dni_cliente/nombres si ya existen)
INSERT INTO cliente (dni, nombre_completo, telefono) VALUES
('10000001','Cliente Uno','999111001'),
('10000002','Cliente Dos','999111002'),
('10000003','Cliente Tres','999111003'),
('10000004','Cliente Cuatro','999111004'),
('10000005','Cliente Cinco','999111005'),
('10000006','Cliente Seis','999111006'),
('10000007','Cliente Siete','999111007'),
('10000008','Cliente Ocho','999111008'),
('10000009','Cliente Nueve','999111009'),
('10000010','Cliente Diez','999111010')
ON DUPLICATE KEY UPDATE nombre_completo=VALUES(nombre_completo);

-- Nota: id_tipo 1..4 y id_tecnico 1..2 asumiendo orden de insercion; ajusta segun tu BD.
INSERT INTO reparacion (codigo_reparacion,dni_cliente,id_tipo_dispositivo,marca,modelo,fecha_recepcion,id_tecnico,problema_reportado,diagnostico_tecnico,estado,eliminado_logico) VALUES
('REP-001','10000001',1,'HP','Pavilion','2026-01-10',1,'No enciende','Revision placa', 'Registrado',0),
('REP-002','10000002',2,'Samsung','A52','2026-01-11',2,'Pantalla rota','Cambio display', 'En proceso',0),
('REP-003','10000003',3,'Apple','iPad 8','2026-01-12',1,'Bateria dura poco','Cambio bateria', 'Terminado',0),
('REP-004','10000004',4,'Lenovo','ThinkCentre','2026-01-13',2,'Lento','Limpieza y SSD', 'Registrado',0),
('REP-005','10000005',1,'Dell','Inspiron','2026-01-14',1,'Teclado falla','Cambio teclado', 'En proceso',0),
('REP-006','10000006',2,'Xiaomi','Redmi Note','2026-01-15',2,'No carga','Cambio puerto', 'Registrado',0),
('REP-007','10000007',3,'Samsung','Tab A','2026-01-16',1,'No prende','Revision fuente', 'Terminado',0),
('REP-008','10000008',4,'HP','EliteDesk','2026-01-17',2,'Sin video','Cambio RAM/GPU check', 'Registrado',0),
('REP-009','10000009',1,'Asus','VivoBook','2026-01-18',1,'Sobrecalienta','Limpieza interna', 'En proceso',0),
('REP-010','10000010',2,'Motorola','G9','2026-01-19',2,'Audio malo','Cambio bocina', 'Registrado',0);
