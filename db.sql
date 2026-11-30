DROP DATABASE IF EXISTS db_assignment_jpa;
CREATE DATABASE db_assignment_jpa CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
USE db_assignment_jpa;

-- Create tables

DROP TABLE IF EXISTS students;
CREATE TABLE students
(
    id         INT AUTO_INCREMENT PRIMARY KEY,
    name       VARCHAR(255) NOT NULL,
    email      VARCHAR(100) UNIQUE NOT NULL,
    age        INT,
    created_at DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP
);

DROP TABLE IF EXISTS courses;
CREATE TABLE courses
(
    id         INT AUTO_INCREMENT PRIMARY KEY,
    title      VARCHAR(255) NOT NULL,
    duration   INT,
    created_at DATETIME     NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at DATETIME     NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP
);

DROP TABLE IF EXISTS registration;
CREATE TABLE registration
(
    registration_id   INT AUTO_INCREMENT PRIMARY KEY,
    student_id        INT,
    course_id         INT,
    registration_date DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP
);

--

ALTER TABLE registration
    ADD CONSTRAINT fk_student_registration FOREIGN KEY (student_id) REFERENCES students (id);
ALTER TABLE registration
    ADD CONSTRAINT fk_course_registration FOREIGN KEY (course_id) REFERENCES courses (id);

-- Insert data

INSERT INTO students (name, email, age)
VALUES ('Nguyen Van An', 'an.nguyen@example.com', 20),
       ('Tran Thi Bich', 'bich.tran@example.com', 21),
       ('Le Van Cuong', 'cuong.le@example.com', 22),
       ('Pham Thi Dung', 'dung.pham@example.com', 19),
       ('Hoang Van Em', 'em.hoang@example.com', 23),
       ('Vu Thi Phuong', 'phuong.vu@example.com', 20),
       ('Dang Van Giang', 'giang.dang@example.com', 22),
       ('Bui Thi Hang', 'hang.bui@example.com', 21),
       ('Ngo Van Hung', 'hung.ngo@example.com', 24),
       ('Do Thi Mai', 'mai.do@example.com', 19);

INSERT INTO courses (title, duration)
VALUES ('Bootcamp Java', 200),
       ('DevOps', 123),
       ('Bootcamp FrontEnd with React.js', 150),
       ('Backend with Node.js/Nest.js', 150),
       ('Microservice Foundation', 100);
