-- CREAR BASE DE DATOS
CREATE DATABASE IF NOT EXISTS Cine_DB;

-- ENTRAR A LA BASE DE DATOS
USE Cine_DB;

-- ELIMINAR TABLA
DROP TABLE CARTELERA;

-- CREAR TABLA
CREATE TABLE IF NOT EXISTS Cartelera (
	id INT AUTO_INCREMENT,
    titulo VARCHAR(150) NOT NULL,
    director VARCHAR(50) NOT NULL,
    anio INT NOT NULL,
    duracion INT NOT NULL COMMENT 'Duración en minutos',
    genero ENUM('Comedia', 'Drama', 'Acción', 'Terror', 'Ciencia Ficción', 'Romance', 'Aventura', 'Suspenso') NOT NULL,
    fecha_registro TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    fecha_actualizacion TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    
    CONSTRAINT PK_CARTELERA PRIMARY KEY (id)
);

-- AGREGAR ELEMENTOS DE PRUEBA A LA TABLA
INSERT INTO Cartelera (titulo, director, anio, duracion, genero) VALUES
('Inception', 'Christopher Nolan', 2010, 148, 'Ciencia Ficción'),
('La La Land', 'Damien Chazelle', 2016, 128, 'Romance'),
('Avengers: Endgame', 'Anthony y Joe Russo', 2019, 181, 'Acción'),
('Forrest Gump', 'Robert Zemeckis', 1994, 142, 'Drama');
/*
-- MÁS ELEMENTOS DE EJEMPLO
('Jumanji: En la Selva', 'Jake Kasdan', 2017, 119, 'Aventura'),
('El Conjuro', 'James Wan', 2013, 112, 'Terror'),
('Misión Imposible: Repercusión', 'Christopher McQuarrie', 2018, 147, 'Suspenso'),
('Superbad', 'Greg Mottola', 2007, 113, 'Comedia'),
('Titanic', 'James Cameron', 1997, 195, 'Romance'),
('Interstellar', 'Christopher Nolan', 2014, 169, 'Ciencia Ficción');
*/

-- VER DATOS DE LA TABLA
SELECT * FROM CARTELERA;

-- ELIMINAR DATOS DE LA TABLA
TRUNCATE TABLE CARTELERA;