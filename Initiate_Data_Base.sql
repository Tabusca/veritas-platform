CREATE DATABASE IF NOT EXISTS veritas_db;

USE veritas_db;

CREATE TABLE IF NOT EXISTS Course (
    id INT AUTO_INCREMENT PRIMARY KEY,
    title VARCHAR(255) NOT NULL,
    description TEXT,
    professor_name VARCHAR(100)
);

CREATE TABLE IF NOT EXISTS Student (
    id INT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(100) NOT NULL,
    email VARCHAR(255) NOT NULL UNIQUE,
    student_group VARCHAR(50)
);

CREATE TABLE IF NOT EXISTS Submission (
    id INT AUTO_INCREMENT PRIMARY KEY,
    
    course_id INT NOT NULL,
    student_id INT NOT NULL,
    
    content_text LONGTEXT NOT NULL,
    submission_date DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
    
    ai_detection_score INT NULL,
    grade INT NULL,
    
    FOREIGN KEY (course_id) REFERENCES Course(id),
    FOREIGN KEY (student_id) REFERENCES Student(id)
);

SELECT * FROM Course;
SELECT * FROM Student;
SELECT * FROM Submission;