SET NAMES utf8mb4;
DROP DATABASE IF EXISTS CRM;
CREATE DATABASE CRM CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
USE CRM;

# Role table ------------------------------------------ #

CREATE TABLE IF NOT EXISTS CRM.Role
(
    id          INT AUTO_INCREMENT PRIMARY KEY,
    role_name   VARCHAR(20)                        NOT NULL,
    DESCRIPTION VARCHAR(100)                       NULL,
    created_at  DATETIME DEFAULT CURRENT_TIMESTAMP NULL,
    updated_at  DATETIME DEFAULT CURRENT_TIMESTAMP NULL ON UPDATE CURRENT_TIMESTAMP
);

ALTER TABLE CRM.Role
    ADD CONSTRAINT role_name UNIQUE (role_name);

# Status table ---------------------------------------- #

CREATE TABLE IF NOT EXISTS CRM.Status
(
    id          INT AUTO_INCREMENT PRIMARY KEY,
    status_name VARCHAR(20)                        NOT NULL,
    created_at  DATETIME DEFAULT CURRENT_TIMESTAMP NULL,
    updated_at  DATETIME DEFAULT CURRENT_TIMESTAMP NULL ON UPDATE CURRENT_TIMESTAMP
);
ALTER TABLE CRM.Status
    ADD CONSTRAINT status_name UNIQUE (status_name);

# Project table --------------------------------------- #

CREATE TABLE IF NOT EXISTS CRM.Project
(
    id           INT AUTO_INCREMENT PRIMARY KEY,
    project_name VARCHAR(100)                       NOT NULL,
    start_date   DATETIME                           NULL,
    end_date     DATETIME                           NULL,
    created_at   DATETIME DEFAULT CURRENT_TIMESTAMP NULL,
    updated_at   DATETIME DEFAULT CURRENT_TIMESTAMP NULL ON UPDATE CURRENT_TIMESTAMP,
    status_id    INT                                NOT NULL
);

# Task table ------------------------------------------ #

CREATE TABLE IF NOT EXISTS CRM.Task
(
    id         INT AUTO_INCREMENT PRIMARY KEY,
    task_name  VARCHAR(100)                       NOT NULL,
    start_date DATETIME                           NULL,
    end_date   DATETIME                           NULL,
    created_at DATETIME DEFAULT CURRENT_TIMESTAMP NULL,
    updated_at DATETIME DEFAULT CURRENT_TIMESTAMP NULL ON UPDATE CURRENT_TIMESTAMP,
    project_id INT                                NOT NULL,
    user_id    INT                                NULL,
    status_id  INT                                NOT NULL
);

# User table ------------------------------------------ #

CREATE TABLE IF NOT EXISTS CRM.User
(
    id         INT AUTO_INCREMENT PRIMARY KEY,
    email      VARCHAR(255)                       NOT NULL,
    PASSWORD   VARCHAR(255)                       NOT NULL,
    first_name VARCHAR(100)                       NOT NULL,
    last_name  VARCHAR(100)                       NOT NULL,
    phone      VARCHAR(20)                        NOT NULL,
    country    VARCHAR(56)                        NULL,
    created_at DATETIME DEFAULT CURRENT_TIMESTAMP NULL,
    updated_at DATETIME DEFAULT CURRENT_TIMESTAMP NULL ON UPDATE CURRENT_TIMESTAMP,
    role_id    INT                                NULL
);
ALTER TABLE CRM.User
    ADD CONSTRAINT email UNIQUE (email);
ALTER TABLE CRM.User
    ADD CONSTRAINT phone UNIQUE (phone);

# Adding constraint ----------------------------------- #

ALTER TABLE CRM.Project
    ADD CONSTRAINT fk_project_status FOREIGN KEY (status_id) REFERENCES CRM.Status (id);
ALTER TABLE CRM.Task
    ADD CONSTRAINT fk_task_project FOREIGN KEY (project_id) REFERENCES CRM.Project (id) ON DELETE CASCADE;
ALTER TABLE CRM.Task
    ADD CONSTRAINT fk_task_user FOREIGN KEY (user_id) REFERENCES CRM.User (id) ON DELETE
        SET NULL;
ALTER TABLE CRM.Task
    ADD CONSTRAINT fk_task_status FOREIGN KEY (status_id) REFERENCES CRM.Status (id);
ALTER TABLE CRM.User
    ADD CONSTRAINT fk_user_role FOREIGN KEY (role_id) REFERENCES CRM.Role (id);

# Inserting data ------------------------------------ #

INSERT INTO CRM.Role (id,
                      role_name,
                      description,
                      created_at,
                      updated_at)
VALUES (1,
        'ADMIN',
        'Quản trị hệ thống',
        '2026-11-02 05:36:34',
        '2026-11-02 05:37:23'),
       (2,
        'MANAGER',
        'Quản lý dự án',
        '2026-11-02 05:36:34',
        '2026-11-02 05:37:23'),
       (3,
        'USER',
        'Thành viên',
        '2026-11-02 05:36:34',
        '2026-11-02 05:37:23');

INSERT INTO CRM.Status (id, status_name, created_at, updated_at)
VALUES (1,
        'Chưa thực hiện',
        '2026-11-02 05:38:14',
        '2026-11-02 05:38:14'),
       (2,
        'Đang thực hiện',
        '2026-11-02 05:38:14',
        '2026-11-02 05:38:14'),
       (3,
        'Đã hoàn thành',
        '2026-11-02 05:38:14',
        '2026-11-02 05:38:14');

INSERT INTO CRM.Project (id,
                         project_name,
                         start_date,
                         end_date,
                         created_at,
                         updated_at,
                         status_id)
VALUES (1,
        'Hệ thống CRM nội bộ',
        '2026-09-01 00:00:00',
        '2026-12-31 00:00:00',
        '2026-11-02 05:38:24',
        '2026-11-02 05:38:24',
        2),
       (2,
        'Website giới thiệu công ty',
        '2026-07-01 00:00:00',
        '2026-09-30 00:00:00',
        '2026-11-02 05:38:24',
        '2026-11-02 05:38:24',
        3),
       (3,
        'Ứng dụng di động',
        '2026-12-01 00:00:00',
        '2027-03-31 00:00:00',
        '2026-11-02 05:38:24',
        '2026-11-02 05:38:24',
        1);

INSERT INTO CRM.User (id,
                      email,
                      password,
                      first_name,
                      last_name,
                      phone,
                      country,
                      created_at,
                      updated_at,
                      role_id)
VALUES (1,
        'admin@crm.com',
        '$2a$12$Yu9eKlwMTdHaXo9JAiLN.OmZY1qstQipbcRqjLjt0ffNIlrIJ.HN.',
        'Nguyễn Văn',
        'An',
        '0901000001',
        'Thailand',
        '2026-11-02 05:39:11',
        '2026-11-03 07:27:04',
        1),
       (2,
        'manager@crm.com',
        '$2a$12$Yu9eKlwMTdHaXo9JAiLN.OmZY1qstQipbcRqjLjt0ffNIlrIJ.HN.',
        'Trần Thị',
        'Bình',
        '0901000002',
        'Usa',
        '2026-11-02 05:39:11',
        '2026-11-03 07:47:24',
        2),
       (3,
        'cuong.le@crm.local',
        '$2a$12$Yu9eKlwMTdHaXo9JAiLN.OmZY1qstQipbcRqjLjt0ffNIlrIJ.HN.',
        'Lê Minh',
        'Cường',
        '0901000003',
        'India',
        '2026-11-02 05:39:11',
        '2026-11-03 07:47:24',
        2),
       (4,
        'user@crm.com',
        '$2a$12$Yu9eKlwMTdHaXo9JAiLN.OmZY1qstQipbcRqjLjt0ffNIlrIJ.HN.',
        'Phạm Thu',
        'Dung',
        '0901000004',
        'Canada',
        '2026-11-02 05:39:11',
        '2026-11-03 07:47:25',
        3),
       (5,
        'em.hoang@crm.local',
        '$2a$12$Yu9eKlwMTdHaXo9JAiLN.OmZY1qstQipbcRqjLjt0ffNIlrIJ.HN.',
        'Hoàng Văn',
        'Em',
        '0901000005',
        'London',
        '2026-11-02 05:39:11',
        '2026-11-03 07:47:25',
        3),
       (6,
        'teo.nguyen@crm.local',
        '$2a$12$Yu9eKlwMTdHaXo9JAiLN.OmZY1qstQipbcRqjLjt0ffNIlrIJ.HN.',
        'Nguyễn Văn',
        'Tèo',
        '0901000006',
        'Canada',
        '2026-11-02 05:39:11',
        '2026-11-03 07:47:25',
        3);

INSERT INTO CRM.Task (id,
                      task_name,
                      start_date,
                      end_date,
                      created_at,
                      updated_at,
                      project_id,
                      user_id,
                      status_id)
VALUES (1,
        'Phân tích hệ thống',
        '2026-09-01 00:00:00',
        '2026-09-10 00:00:00',
        '2026-11-02 05:39:30',
        '2026-11-02 05:39:30',
        1,
        2,
        3),
       (2,
        'Thiết kế database',
        '2026-09-11 00:00:00',
        '2026-09-20 00:00:00',
        '2026-11-02 05:39:30',
        '2026-11-02 05:39:30',
        1,
        3,
        3),
       (3,
        'Xây dựng module người dùng',
        '2026-09-21 00:00:00',
        '2026-10-15 00:00:00',
        '2026-11-02 05:39:30',
        '2026-11-02 05:39:30',
        1,
        4,
        3),
       (4,
        'Xây dựng module dự án',
        '2026-10-16 00:00:00',
        '2026-11-15 00:00:00',
        '2026-11-02 05:39:30',
        '2026-11-02 05:39:30',
        1,
        4,
        2),
       (5,
        'Xây dựng module công việc',
        '2026-11-01 00:00:00',
        '2026-11-30 00:00:00',
        '2026-11-02 05:39:30',
        '2026-11-02 05:39:30',
        1,
        5,
        2),
       (6,
        'Viết tài liệu hướng dẫn',
        '2026-12-01 00:00:00',
        '2026-12-20 00:00:00',
        '2026-11-02 05:39:30',
        '2026-11-02 05:39:30',
        1,
        6,
        1),
       (7,
        'Thiết kế giao diện website',
        '2026-07-01 00:00:00',
        '2026-07-20 00:00:00',
        '2026-11-02 05:39:30',
        '2026-11-02 05:39:30',
        2,
        5,
        3),
       (8,
        'Triển khai website',
        '2026-08-01 00:00:00',
        '2026-09-15 00:00:00',
        '2026-11-02 05:39:30',
        '2026-11-02 05:39:30',
        2,
        6,
        3),
       (9,
        'Khảo sát yêu cầu ứng dụng',
        '2026-12-01 00:00:00',
        '2026-12-15 00:00:00',
        '2026-11-02 05:39:30',
        '2026-11-02 05:39:30',
        3,
        2,
        1),
       (10,
        'Lên kế hoạch kiểm thử',
        '2026-12-16 00:00:00',
        '2027-01-10 00:00:00',
        '2026-11-02 05:39:30',
        '2026-11-02 05:39:30',
        3,
        NULL,
        1),
       (11,
        'Thiết kế UI/UX ứng dụng',
        '2026-12-16 00:00:00',
        '2027-01-31 00:00:00',
        '2026-11-02 05:39:30',
        '2026-11-02 05:39:30',
        3,
        4,
        1);

