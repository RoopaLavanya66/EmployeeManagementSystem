# Employee Management System

A web-based Employee Management System developed using Java, Spring Boot, Thymeleaf, and MySQL. This application helps manage employee information through a simple and user-friendly interface.

## Technologies Used

- Java 17
- Spring Boot
- Spring Data JPA
- Hibernate
- Thymeleaf
- MySQL 8
- Maven
- HTML, CSS, Bootstrap
- Eclipse IDE

## Features

- Add new employees
- View employee details
- Update employee information
- Delete employee records
- Store employee data in MySQL database
- User-friendly web interface

## Prerequisites

Make sure you have installed:

- JDK 17
- Maven
- MySQL 8
- Eclipse IDE
- Git

## Installation and Setup

### 1. Clone the Repository

```bash
git clone https://github.com/YOUR_USERNAME/EmployeeManagementSystem.git
```

### 2. Import Project into Eclipse

- Open Eclipse IDE.
- Select File → Import.
- Choose Existing Maven Projects.
- Browse and select the project folder.
- Click Finish.

### 3. Create MySQL Database

Open MySQL Workbench and execute:

```sql
CREATE DATABASE employee_db;
```

### 4. Configure Database Connection

Open `src/main/resources/application.properties` and configure:

```properties
spring.application.name=EmployeeManagementSystem

spring.datasource.url=${DB_URL:jdbc:mysql://localhost:3306/employee_db}
spring.datasource.username=${DB_USERNAME:root}
spring.datasource.password=${DB_PASSWORD}

spring.datasource.driver-class-name=com.mysql.cj.jdbc.Driver

spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true

server.port=8081
```

Set the DB_PASSWORD environment variable with your MySQL password before running the application.

### 5. Run the Application

- Open EmployeeManagementSystemApplication.java.
- Right-click the file.
- Select Run As → Spring Boot App.

### 6. Open in Browser

Visit:

http://localhost:8081

## Project Structure

EmployeeManagementSystem/
|
|-- src/
|   |-- main/
|   |   |-- java/
|   |   |-- resources/
|   |       |-- static/
|   |       |-- templates/
|   |       |-- application.properties
|   |
|   |-- test/
|       |-- java/
|
|-- pom.xml
|-- .gitignore
|-- README.md

## Deployment

The application is intended to be deployed using Railway with an online MySQL database.

## Author

Developed as an Employee Management System project.

## License

This project is intended for educational and learning purposes.
