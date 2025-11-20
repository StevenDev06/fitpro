USE fitpro_db;

-- ========================
-- TABLA: cliente
-- ========================
CREATE TABLE cliente (
  idCliente INT NOT NULL AUTO_INCREMENT,
  nombre VARCHAR(50) NOT NULL,
  apellido VARCHAR(50) NOT NULL,
  documento VARCHAR(30) UNIQUE,
  email VARCHAR(100),
  telefono VARCHAR(20),
  direccion VARCHAR(100),
  peso DECIMAL(5,2),
  altura DECIMAL(3,2),
  edad INT,
  genero VARCHAR(20),
  objetivo_fitness VARCHAR(100),
  nivel_actividad VARCHAR(50),
  fecha_registro DATE,
  PRIMARY KEY (idCliente)
);

-- ========================
-- TABLA: administrador
-- ========================
CREATE TABLE administrador (
  idAdministrador INT NOT NULL AUTO_INCREMENT,
  nombre VARCHAR(50) NOT NULL,
  apellido VARCHAR(50) NOT NULL,
  email VARCHAR(100) UNIQUE NOT NULL,
  telefono VARCHAR(20),
  contrasena VARCHAR(255) NOT NULL,
  PRIMARY KEY (idAdministrador)
);


-- ========================
-- TABLA: entrenador
-- ========================
CREATE TABLE entrenador (
  idEntrenador INT NOT NULL AUTO_INCREMENT,
  nombre VARCHAR(50),
  especialidad VARCHAR(50),
  horario VARCHAR(50),
  email VARCHAR(100),
  telefono VARCHAR(20),
  PRIMARY KEY (idEntrenador)
);

-- ========================
-- TABLA: clase
-- ========================
CREATE TABLE clase (
  idClase INT NOT NULL AUTO_INCREMENT,
  nombre VARCHAR(50),
  descripcion TEXT,
  capacidad INT,
  Entrenador_idEntrenador INT,
  PRIMARY KEY (idClase),
  FOREIGN KEY (Entrenador_idEntrenador) REFERENCES entrenador(idEntrenador)
);

-- ========================
-- TABLA: cliente_has_clase
-- ========================
CREATE TABLE cliente_has_clase (
  Cliente_idCliente INT NOT NULL,
  Clase_idClase INT NOT NULL,
  PRIMARY KEY (Cliente_idCliente, Clase_idClase),
  FOREIGN KEY (Cliente_idCliente) REFERENCES cliente(idCliente),
  FOREIGN KEY (Clase_idClase) REFERENCES clase(idClase)
);


-- ========================
-- TABLA: alimentacion
-- ========================
CREATE TABLE alimentacion (
  idAlimentacion INT NOT NULL AUTO_INCREMENT,
  idCliente INT,
  tipo_comida VARCHAR(50),
  calorias INT,
  descripcion TEXT,
  PRIMARY KEY (idAlimentacion),
  FOREIGN KEY (idCliente) REFERENCES cliente(idCliente)
);

-- ========================
-- TABLA: rutina
-- ========================
CREATE TABLE rutina (
  idRutina INT NOT NULL AUTO_INCREMENT,
  idCliente INT,
  nombre VARCHAR(50),
  objetivo VARCHAR(100),
  nivel VARCHAR(50),
  PRIMARY KEY (idRutina),
  FOREIGN KEY (idCliente) REFERENCES cliente(idCliente)
);