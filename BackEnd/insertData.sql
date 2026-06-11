CREATE TABLE IF NOT EXISTS tipos_de_expediente (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    nombre_tipo VARCHAR(255) NOT NULL,
    descripcion VARCHAR(255) NOT NULL,
    borrado BOOLEAN NOT NULL
);

-- Creación de la tabla expedientes si no existe
CREATE TABLE IF NOT EXISTS expediente (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    numero_expediente VARCHAR(255) NOT NULL,
    fecha_inicio DATE,
    fecha_finalizacion DATE,
    tipo_expediente_id BIGINT,
    estado VARCHAR(255) NOT NULL,
    borrado BOOLEAN NOT NULL,
    FOREIGN KEY (tipo_expediente_id) REFERENCES tipos_de_expediente(id)
);

-- Creación de la tabla actuaciones si no existe
CREATE TABLE IF NOT EXISTS actuaciones (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    fecha_actuacion DATE,
    descripcion VARCHAR(255),
    expediente_id BIGINT,
    borrado BOOLEAN NOT NULL,
    FOREIGN KEY (expediente_id) REFERENCES expediente(id)
);

-- Creación de la tabla user si no existe
CREATE TABLE IF NOT EXISTS user (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    username VARCHAR(255) NOT NULL,
    lastname VARCHAR(255),
    firstname VARCHAR(255),
    country VARCHAR(255),
    password VARCHAR(255) NOT NULL,
    role VARCHAR(255) NOT NULL
);


-- Insercion en la tabla tipos_de_expediente
INSERT INTO tipos_de_expediente (nombre_tipo, descripcion, borrado) VALUES
('Tipo 1', 'Ladrones de Bancos', false),
('Tipo 2', 'Fraude Financiero', false),
('Tipo 3', 'Delitos Informaticos', true);

-- Insercion en la tabla expedientes
INSERT INTO expediente (numero_expediente, fecha_inicio, fecha_finalizacion, tipo_expediente_id, estado, borrado) VALUES
('EXP001', '2024-01-01', '2024-01-10', 1, 'En Proceso', false),
('EXP056', '2024-01-01', '2024-01-10', 1, 'En Proceso', false),
('EXP054', '2024-01-01', '2024-01-10', 1, 'En Proceso', false),
('EXP084', '2024-01-01', '2024-01-10', 1, 'En Proceso', false),
('EXP002', '2024-02-01', '2024-02-08', 1, 'Finalizado', false);

-- Insercion en la tabla actuaciones
INSERT INTO actuaciones (fecha_actuacion, descripcion, expediente_id, borrado) VALUES
('2024-01-02', 'Revision de pruebas del robo', 1, false),
('2024-01-03', 'Interrogatorio de sospechosos', 1, false),
('2024-01-04', 'Analisis de camaras de seguridad', 1, false),
('2024-01-05', 'Recoleccion de declaraciones de testigos', 1, false);

-- Insercion en la tabla user
INSERT INTO user (username, lastname, firstname, country, password, role) VALUES
('elex@elex.com', 'Elex', 'Rodriguez', 'Pais1', '$2b$12$QeK4VSvhQFDAeGW4FegL4e7FrQH9x5z83lzDJ7ldBWlOEMi4dnuBa', 'ADMIN'),
('elex@elex1.com', 'Juanita', 'Marcos', 'Pais2', '$2b$12$QeK4VSvhQFDAeGW4FegL4e7FrQH9x5z83lzDJ7ldBWlOEMi4dnuBa', 'USER');
