-- Tharika sree R
-- 2117250020477
-- Database used by Exp 11 (JDBC)

CREATE DATABASE IF NOT EXISTS college;
USE college;

CREATE TABLE IF NOT EXISTS Student (
    id   INT PRIMARY KEY,
    name VARCHAR(50),
    dept VARCHAR(20)
);

INSERT INTO Student (id, name, dept) VALUES
    (101, 'ABC', 'CSE'),
    (102, 'XYZ', 'AI');
