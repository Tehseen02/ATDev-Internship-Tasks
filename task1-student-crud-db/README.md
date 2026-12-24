# Task 1 - Student CRUD with Database

Spring Boot REST API for managing students, with data saved in an H2 database using Spring Data JPA.

## Tech Stack
- Java 25
- Spring Boot
- Spring Web
- Spring Data JPA
- H2 Database
- Maven

## How to Run
.\mvnw.cmd spring-boot:run

## API Endpoints
- POST /students - Add a new student
- GET /students - Get all students
- GET /students/{id} - Get student by id
- PUT /students/{id} - Update student
- DELETE /students/{id} - Delete student

## Example
POST http://localhost:8080/students
{"name":"Tehseen","email":"tehseen@gmail.com","course":"Spring Boot"}