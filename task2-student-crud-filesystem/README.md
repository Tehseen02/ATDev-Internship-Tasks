# Task 2 - Student CRUD with File System

A Spring Boot REST API for managing students, where data is stored in a local JSON file (`students.json`) instead of a database.

## Tech Stack
- Java
- Spring Boot (Web)
- File System (JSON file storage)

## How It Works
- `StudentRepository` reads and writes student records from/to `students.json`
- No database or JPA is used
- IDs are auto-generated based on the highest existing ID

## API Endpoints
| Method | Endpoint | Description |
| --- | --- | --- |
| POST | /students | Add a new student |
| GET | /students | Get all students |
| GET | /students/{id} | Get student by ID |
| PUT | /students/{id} | Update student by ID |
| DELETE | /students/{id} | Delete student by ID |

## How to Run
.\mvnw.cmd spring-boot:run
The application runs on http://localhost:8080