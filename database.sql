-- Create database and employees table
CREATE DATABASE IF NOT EXISTS ems_db;
USE ems_db;
CREATE TABLE IF NOT EXISTS employees (
    id INT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(100) NOT NULL,
    department VARCHAR(100),
    email VARCHAR(100),
    salary DOUBLE
);
