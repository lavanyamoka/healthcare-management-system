# 🏥 Healthcare Management System

![Java](https://img.shields.io/badge/Java-21-orange)
![Spring Boot](https://img.shields.io/badge/Spring%20Boot-4.x-brightgreen)
![PostgreSQL](https://img.shields.io/badge/PostgreSQL-18-blue)
![Build](https://img.shields.io/badge/build-Maven-red)

A RESTful backend built with **Spring Boot**, **Spring Data JPA** and **PostgreSQL** to manage hospital operations. It follows a layered architecture (Controller → Service → Repository) and is organised by module.

## Features
- Patient management (full CRUD)
- Layered architecture with clean separation of concerns
- PostgreSQL persistence through Hibernate
- Environment-based configuration (no secrets in code)
- 
## Tech stack
- Java 21
- Spring Boot 4
- Spring Data JPA (Hibernate)
- PostgreSQL
- Maven

## Run locally
1. Create the database in PostgreSQL:
   ```sql
   CREATE DATABASE hms_db;
   ```
2. Set the environment variable `DB_PASSWORD` to your PostgreSQL password.
3. Run `HmsApplication`.
4. The API starts at `http://localhost:8080`.

## Patient API

| Method | Endpoint | Description |
|---|---|---|
| POST | `/api/v1/patients` | Create a patient |
| GET | `/api/v1/patients` | List all patients |
| GET | `/api/v1/patients/{id}` | Get one patient |
| PUT | `/api/v1/patients/{id}` | Update a patient |
| DELETE | `/api/v1/patients/{id}` | Delete a patient |

## Roadmap
- [x] Patient module (CRUD)
- [ ] DTOs and validation
- [ ] Doctor and Appointment modules
- [ ] JWT security
- [ ] Tests and Swagger docs