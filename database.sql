CREATE DATABASE IF NOT EXISTS tp6rest;
USE tp6rest;
CREATE TABLE IF NOT EXISTS article (
    code INT PRIMARY KEY,
    designation VARCHAR(100),
    prixHT FLOAT,
    prixTTC FLOAT,
    marge FLOAT,
    remise FLOAT,
    TVA FLOAT
);
