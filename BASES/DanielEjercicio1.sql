-- Ejercicio 1 - TERFRUTOS
-- Nombre: Dani

-- CREAMOS LA BASE DE DATOS
DROP DATABASE IF EXISTS terfrutos;

CREATE DATABASE terfrutos
CHARACTER SET utf8mb4
COLLATE utf8mb4_es_0900_ai_ci;

-- Posicionar en la BD

USE terfrutos;

-- Creamos la tabla TIENDA

CREATE TABLE tiendas (
	numero_tienda CHAR(2) PRIMARY KEY,
	direccion VARCHAR(100),
	cp_tienda CHAR(5),
	telefono CHAR(9)
);





