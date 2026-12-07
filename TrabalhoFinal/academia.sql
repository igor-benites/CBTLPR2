/*
 * Trabalho Final (Substitui PII) - Script do banco academia (SQL Server)
 * Nome: Igor Flores
 */

CREATE DATABASE academia;
GO

USE academia;
GO

CREATE TABLE tbalunos (
    id int IDENTITY(1,1) PRIMARY KEY,
    nome varchar(100) NULL,
    idade int NULL,
    peso real NULL,
    altura real NULL,
    objetivo varchar(100) NULL
);
GO
