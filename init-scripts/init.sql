CREATE DATABASE teacher_db;
CREATE DATABASE class_db;

\c teacher_db;
CREATE TABLE teacher (
    id SERIAL PRIMARY KEY,
    name VARCHAR(100) NOT NULL,
    subject VARCHAR(100) NOT NULL,
    email VARCHAR(100) UNIQUE NOT NULL
);

INSERT INTO teacher (name, subject, email)
VALUES
    ('John Doe', 'Mathematics', 'john.doe@example.com'),
    ('Jane Smith', 'Physics', 'jane.smith@example.com'),
    ('Emily Johnson', 'Chemistry', 'emily.johnson@example.com');

\c class_db;
CREATE TABLE class (
    id SERIAL PRIMARY KEY,
    name VARCHAR(100) NOT NULL,
    schedule VARCHAR(100) NOT NULL,
    teacher_id INT NOT NULL
);

INSERT INTO class (name, schedule, teacher_id)
VALUES
    ('Math 101', 'Monday 10:00 AM', 1),
    ('Physics 101', 'Wednesday 11:00 AM', 2),
    ('Chemistry 101', 'Friday 1:00 PM', 3);
