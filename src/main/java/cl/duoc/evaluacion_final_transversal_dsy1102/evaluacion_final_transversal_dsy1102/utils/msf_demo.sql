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