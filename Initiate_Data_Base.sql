-- 1. Crearea bazei de date (schemei)
-- 'IF NOT EXISTS' previne o eroare dacă baza de date există deja.
CREATE DATABASE IF NOT EXISTS veritas_db;

-- 2. Selectarea bazei de date pentru a o folosi
USE veritas_db;

-- 3. Crearea tabelei 'Course'
CREATE TABLE IF NOT EXISTS Course (
    id INT AUTO_INCREMENT PRIMARY KEY,
    title VARCHAR(255) NOT NULL,
    description TEXT,
    professor_name VARCHAR(100)
);

-- 4. Crearea tabelei 'Student'
CREATE TABLE IF NOT EXISTS Student (
    id INT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(100) NOT NULL,
    email VARCHAR(255) NOT NULL UNIQUE,
    student_group VARCHAR(50)
);

-- 5. Crearea tabelei 'Submission' (cu relațiile)
CREATE TABLE IF NOT EXISTS Submission (
    id INT AUTO_INCREMENT PRIMARY KEY,
    
    -- Chei străine (Foreign Keys)
    course_id INT NOT NULL,
    student_id INT NOT NULL,
    
    -- Conținutul temei
    content_text LONGTEXT NOT NULL, -- LONGTEXT pentru texte lungi
    submission_date DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
    
    -- Câmpuri care vor fi completate ulterior
    ai_detection_score INT NULL,
    grade INT NULL,
    
    -- Definirea relațiilor
    FOREIGN KEY (course_id) REFERENCES Course(id),
    FOREIGN KEY (student_id) REFERENCES Student(id)
);

-- 6. Verificare (opțional)
-- După rulare, poți rula aceste comenzi pentru a vedea tabelele goale
SELECT * FROM Course;
SELECT * FROM Student;
SELECT * FROM Submission;