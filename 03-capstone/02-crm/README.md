# Java - Capstone 02 - CRM project

![Status](https://img.shields.io/badge/status-completed-brightgreen)
![Servlet](https://img.shields.io/badge/Servlet-blue)
![Tomcat](https://img.shields.io/badge/Tomcat-v9.0-blue)
![MySQL](https://img.shields.io/badge/MySQL-v8.4-blue)
![JSP](https://img.shields.io/badge/JSP-blue)

- [Java - Capstone 02 - CRM project](#java---capstone-02---crm-project)
  - [Requirements](#requirements)
  - [Features](#features)
  - [Prerequisites](#prerequisites)
    - [Project Structure](#project-structure)
    - [Environment](#environment)
    - [Running application](#running-application)
  - [Author](#author)

## Requirements

- Java 21 (JDK)
- Apache Tomcat v9.0
- Docker (to run MySQL)
- A database client such as DataGrip
- Eclipse IDE for Enterprise Java and Web Developers (or any IDE that supports Tomcat 9)

## Features

CRM web application built with Servlet/JSP, SiteMesh layout and MySQL.

## Prerequisites

### Project Structure

```text
│   .classpath
│   .gitignore
│   .project
│   apache-tomcat-9.0.121.zip
│   db.sql
│   libs.zip
│   README.md
│
└───src
    └───main
        ├───java
        │   ├───connection
        │   ├───controller
        │   │
        │   ├───dto
        │   │   ├───request
        │   │   └───response
        │   │
        │   ├───exceptions
        │   ├───filters
        │   ├───helpers
        │   ├───mode
        │   ├───repository
        │   └───service
        │
        └───webapp
            ├───assets
            │   ├───bootstrap
            │   ├───css
            │   ├───js
            │   ├───less
            │   └───plugins
            │
            ├───decorators
            ├───layouts
            ├───META-INF
            ├───views
            └───WEB-INF
                │   decorators.xml
                │   web.xml
                │
                └───lib
                        jbcrypt-0.4.jar
                        jstl-1.2.jar
                        mysql-connector-java-8.0.13.jar
                        sitemesh-2.4.2.jar
```

### Environment

- Step 1: Create the MySQL container

  ```bash
  docker run -d --name crm-mysql -p 3307:3306 -e MYSQL_ROOT_PASSWORD='Root@1234' -e TZ=Asia/Ho_Chi_Minh mysql:8.4 --character-set-server=utf8mb4 --collation-server=utf8mb4_unicode_ci
  ```

- Step 2: Create a new MySQL data source in DataGrip/DBearer

  | Setting  | Value                                            |
  | -------- | ------------------------------------------------ |
  | Host     | `localhost`                                      |
  | Port     | `3307`                                           |
  | User     | `root`                                           |
  | Password | `Root@1234`                                      |
  | Database | (leave empty, it is created by [db.sql](db.sql)) |

- Step 3: Create the database and insert the data
  - Open a query console on the data source.
  - Open [db.sql](db.sql), select all, then execute it (it runs the whole script).

### Running application

- Run project on Server
- Open <http://localhost:8080/CRM-capstone/> in the browser
- Sample accounts:

  ```text
  email: admin@crm.com
  password: 123456
  ```

## Author

Khang Nguyen
