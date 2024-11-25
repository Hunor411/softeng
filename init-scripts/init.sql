CREATE DATABASE teacher_db;
CREATE DATABASE class_db;

\c teacher_db;
CREATE TABLE teacher (
    id SERIAL PRIMARY KEY,
    name VARCHAR(100) NOT NULL,
    subject VARCHAR(100)
);

INSERT INTO teacher (name, subject) VALUES
    ('John Doe', 'Mathematics'),
    ('Jane Smith', 'Physics');

\c class_db;
CREATE TABLE class (
    id SERIAL PRIMARY KEY,
    class_name VARCHAR(100) NOT NULL,
    teacher_id INT
);

INSERT INTO class (class_name, teacher_id) VALUES
    ('Algebra', 1),
    ('Quantum Mechanics', 2);
