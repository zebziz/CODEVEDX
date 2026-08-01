-- Run this once in MySQL (Workbench, or the mysql command-line client)

CREATE DATABASE IF NOT EXISTS library_db;
USE library_db;

CREATE TABLE IF NOT EXISTS books (
    id INT AUTO_INCREMENT PRIMARY KEY,
    title VARCHAR(255) NOT NULL,
    author VARCHAR(255) NOT NULL,
    issued BOOLEAN NOT NULL DEFAULT FALSE
);

-- Optional sample data
INSERT INTO books (title, author, issued) VALUES
('The Pragmatic Programmer', 'Andy Hunt', false),
('Clean Code', 'Robert C. Martin', false),
('Effective Java', 'Joshua Bloch', false);
