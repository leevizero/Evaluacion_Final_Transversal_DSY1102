CREATE DATABASE IF NOT EXISTS msf_db CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
USE msf_db;

CREATE TABLE proveedores (
    rut_empresa VARCHAR(9) PRIMARY KEY,
    nombre_proveedor VARCHAR(100) NOT NULL,
    correo_proveedor VARCHAR(100) NOT NULL,
    telefono VARCHAR(9) NOT NULL,
    rubro VARCHAR(30) NOT NULL
);

CREATE TABLE base (
    codigo VARCHAR(7) PRIMARY KEY,
    tipo_base VARCHAR(20) NOT NULL,
    nombre_base VARCHAR(100) NOT NULL,
    cantidad_soldados INT NOT NULL,
    fecha_construccion DATE NOT NULL,
    cantidad_armamento INT NOT NULL,
    precio_base INT NOT NULL,
    estado_construccion VARCHAR(30) NOT NULL,
    rut_empresa VARCHAR(9) NOT NULL,
    CONSTRAINT fk_base_proveedor FOREIGN KEY (rut_empresa) REFERENCES proveedores(rut_empresa)
);

CREATE TABLE base_combate (
    codigo VARCHAR(7) PRIMARY KEY,
    cantidad_chalecos_antibalas INT NOT NULL,
    cantidad_cascos INT NOT NULL,
    cantidad_vision_nocturna INT NOT NULL,
    CONSTRAINT fk_combate_base FOREIGN KEY (codigo) REFERENCES base(codigo) ON DELETE CASCADE
);

CREATE TABLE base_medica (
    codigo VARCHAR(7) PRIMARY KEY,
    cantidad_paquetes_medicamentos INT NOT NULL,
    capacidad_atencion INT NOT NULL,
    cantidad_maquinas_oxigeno INT NOT NULL,
    CONSTRAINT fk_medica_base FOREIGN KEY (codigo) REFERENCES base(codigo) ON DELETE CASCADE
);

CREATE TABLE base_desarrollo (
    codigo VARCHAR(7) PRIMARY KEY,
    capacidad_comedor INT NOT NULL,
    material_construccion VARCHAR(40) NOT NULL,
    CONSTRAINT fk_desarrollo_base FOREIGN KEY (codigo) REFERENCES base(codigo) ON DELETE CASCADE
);

CREATE TABLE base_inteligencia (
    codigo VARCHAR(7) PRIMARY KEY,
    cantidad_computadores INT NOT NULL,
    cantidad_espias INT NOT NULL,
    cantidad_radios INT NOT NULL,
    cantidad_antenas INT NOT NULL,
    CONSTRAINT fk_inteligencia_base FOREIGN KEY (codigo) REFERENCES base(codigo) ON DELETE CASCADE
);
INSERT INTO msf_db.proveedores VALUES('76123451K', 'Defensa Táctica Sur SpA', 'contacto@defensasur.cl', '987654321', 'Armamento');
INSERT INTO msf_db.proveedores VALUES('772345674', 'Insumos Médicos Global Ltda', 'ventas@insumosglobal.cl', '912345678', 'Salud');
INSERT INTO msf_db.proveedores VALUES('783456788', 'Constructora Bastión Ltda', 'obras@bastion.cl', '945678912', 'Infraestructura');
INSERT INTO msf_db.proveedores VALUES('794567891', 'Ingeniería y Telecom Pacífico', 'proyectos@telecompacifico.cl', '956781234', 'Telecomunicaciones');

INSERT INTO base VALUES('CMB-101', 'Combate', 'Base Vanguardia Alpha', 120, '2026-01-15', 85, 250000, 'Base construida', '76123451K');
INSERT INTO base_combate VALUES('CMB-101', 40, 120, 25);

INSERT INTO base VALUES('CMB-102', 'Combate', 'Fuerte Centinela Sur', 95, '2026-03-10', 60, 190000, 'En construcción', '76123451K');
INSERT INTO base_combate VALUES('CMB-102', 30, 90, 18);

INSERT INTO base VALUES('MED-201', 'Médica', 'Hospital de Campaña Cruz', 60, '2026-02-05', 10, 180000, 'Base construida', '772345674');
INSERT INTO base_medica VALUES('MED-201', 150, 80, 12);

INSERT INTO base VALUES('MED-202', 'Médica', 'Unidad Sanitaria Delta', 45, '2026-04-12', 5, 140000, 'Planos listos', '772345674');
INSERT INTO base_medica VALUES('MED-202', 90, 50, 8);

INSERT INTO base VALUES('ADM-301', 'Administrativo', 'Cuartel Logístico Central', 80, '2026-01-25', 20, 210000, 'Base construida', '783456788');
INSERT INTO base_desarrollo VALUES('ADM-301', 250, 'Hormigón Armado');

INSERT INTO base VALUES('ADM-302', 'Administrativo', 'Base Suministros Bastión', 50, '2026-05-01', 15, 160000, 'En construcción', '783456788');
INSERT INTO base_desarrollo VALUES('ADM-302', 140, 'Acero Estructural');

INSERT INTO base VALUES('INT-401', 'Inteligencia', 'Nodo de Escucha Pacífico', 40, '2026-02-20', 12, 300000, 'Base construida', '794567891');
INSERT INTO base_inteligencia VALUES('INT-401', 35, 14, 28, 6);

INSERT INTO base VALUES('INT-402', 'Inteligencia', 'Estación Radar Cóndor', 35, '2026-06-08', 8, 260000, 'Planos listos', '794567891');
INSERT INTO base_inteligencia VALUES('INT-402', 24, 10, 20, 4);