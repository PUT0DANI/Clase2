-- Ejercicio 2 Restricciones
-- Creamos la base de datos

DROP DATABASE IF EXISTS restricciones;
CREATE DATABASE restricciones;
USE restricciones;

-- Creamos la tabla PROVINCIAS

CREATE TABLE provincias (
	cod_provi NUMERIC(2) PRIMARY KEY,
	nombre VARCHAR(25) NOT NULL,
	pais VARCHAR(25),
	CONSTRAINT ck_prov_pais CHECK (pais IN ('España', 'Portugal', 'Italia'))
);

-- Insertar una provincia

INSERT INTO provincias VALUES (1, 'Avila', 'España');

-- Creamos la tabla EMPRESAS
CREATE TABLE empresas (
	cod_empresa NUMERIC(2) PRIMARY KEY,
	nombre VARCHAR(25) NOT NULL DEFAULT 'empresa1',
	fecha_creacion DATE DEFAULT (CURRENT_DATE)
);

-- Insertamos una empresa1

INSERT INTO empresas (cod_empresa, nombre) VALUES (20, 'Alfa21 S.A');

-- Creamos la tabla CONTINENTES

CREATE TABLE continentes (
	cod_continente NUMERIC(2) PRIMARY KEY,
	nombre VARCHAR(20) DEFAULT 'EUROPA' NOT NULL
);

-- Creamos la tabla ALUMNOS

CREATE TABLE alumnos (
	codigo NUMERIC(3) PRIMARY KEY,
	nombre VARCHAR(21) NOT NULL,
	apellido VARCHAR(30) NOT NULL,
	curso NUMERIC(1),
	fecha_matricula DATE DEFAULT (CURRENT_DATE),
	CONSTRAINT ck_curso CHECK (curso IN (1, 2, 3))
);

-- Creamos la tabla EMPLEADOS

CREATE TABLE empleados (
	cod_empleado NUMERIC(2) PRIMARY KEY,
	nombre VARCHAR(20) NOT NULL,
	apellido VARCHAR(25),
	salario DECIMAL(7),
	CONSTRAINT ck_salario CHECK (salario>0)
);
	