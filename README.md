# BC Java - Assignment 12 - JPA - 1

![Java](https://img.shields.io/badge/Java-%23ED8B00.svg?logo=openjdk&logoColor=white)
![IntelliJ IDEA](https://img.shields.io/badge/IntelliJIDEA-000000.svg?logo=intellij-idea&logoColor=white)

* [BC Java - Assignment 12 - JPA - 1](#bc-java---assignment-12---jpa---1)
    * [Requirements](#requirements)
        * [1. Tạo RESTful API CRUD cho thực thể Student](#1-tạo-restful-api-crud-cho-thực-thể-student)
        * [2. RESTful API với truy vấn JPQL](#2-restful-api-với-truy-vấn-jpql)
        * [3. RESTful API quản lý quan hệ One-to-Many](#3-restful-api-quản-lý-quan-hệ-one-to-many)
        * [4. RESTful API quản lý quan hệ Many-to-Many](#4-restful-api-quản-lý-quan-hệ-many-to-many)
    * [Prerequisites](#prerequisites)
        * [Project Structure](#project-structure)
        * [Environment](#environment)
    * [Author](#author)

## Requirements

### 1. Tạo RESTful API CRUD cho thực thể Student

- Mục tiêu: Kết nối thực thể JPA với RESTful API để thực hiện các thao tác cơ bản.
- Đề bài:
    1. Tạo thực thể `Student` với các trường: `id` (Primary Key, auto-generated), `name`, `email`, và `age`.
    2. Viết các RESTful API sau:
         - `POST /api/students`: Thêm mới sinh viên.
         - `GET /api/students`: Lấy danh sách tất cả sinh viên.
         - `GET /api/students/{id}`: Lấy thông tin sinh viên theo id.
         - `PUT /api/students/{id}`: Cập nhật thông tin sinh viên theo id.
         - `DELETE /api/students/{id}`: Xóa sinh viên theo id.

### 2. RESTful API với truy vấn JPQL

- Mục tiêu: Sử dụng các truy vấn JPQL tùy chỉnh trong RESTful API.
- Đề bài:
    1. Tạo thực thể `Course` với các trường: `id`, `title`, và `duration`.
    2. Viết các RESTful API:
         - `GET /api/courses?durationGreaterThan={hours}`: Lấy danh sách các khóa học có thời lượng lớn hơn giá trị
           `hours`.
         - `GET /api/students/search?name={keyword}`: Lấy danh sách sinh viên có tên chứa từ khóa keyword.
         - `GET /api/courses/count`: Trả về số lượng các khóa học hiện có.

### 3. RESTful API quản lý quan hệ One-to-Many

- Mục tiêu: Xây dựng RESTful API quản lý quan hệ One-to-Many giữa `Student` và `Course`.
- Đề bài:
    1. Một sinh viên có thể đăng ký nhiều khóa học. Tạo bảng `Registration` với các trường: `registration_id`,
       `student_id`, `course_id`, và `registration_date`.
    2. Viết các RESTful API:
         - `POST /api/students/{studentId}/courses`: Thêm một danh sách khóa học mà sinh viên đã đăng ký.
         - `GET /api/students/{studentId}/courses`: Lấy danh sách tất cả các khóa học mà một sinh viên đã đăng ký.
         - `GET /api/courses/{courseId}/students`: Lấy danh sách sinh viên đăng ký vào một khóa học cụ thể.

### 4. RESTful API quản lý quan hệ Many-to-Many

- Mục tiêu: Triển khai RESTful API cho quan hệ Many-to-Many giữa `Student` và `Course`.
- Đề bài:
    1. Một `Student` có thể tham gia nhiều `Course`, và một `Course` có thể có nhiều `Student`. Tạo quan hệ
       **Many-to-Many** thông qua bảng trung gian.
    2. Viết các RESTful API:
         - `POST /api/students/{studentId}/courses/{courseId}`: Thêm một sinh viên vào một khóa học.
         - `DELETE /api/students/{studentId}/courses/{courseId}`: Hủy đăng ký của sinh viên khỏi một khóa học.
         - `GET /api/courses/{courseId}/students`: Lấy danh sách tất cả sinh viên trong một khóa học.
         - `GET /api/students/{studentId}/courses`: Lấy danh sách các khóa học mà sinh viên tham gia.

## Prerequisites

### Project Structure

### Environment

- IDE: IntelliJ
- Java 21

## Author

Khang Nguyen
