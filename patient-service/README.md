# Patient Management System

A backend application built using Java and Spring Boot to manage patient information. This project is being developed incrementally to explore backend engineering concepts, REST APIs, database persistence, and microservices architecture.

## Tech Stack

- **Language:** Java
- **Framework:** Spring Boot
- **Build Tool:** Maven
- **Persistence:** Spring Data JPA / Hibernate
- **Database:** H2 (development)
- **Testing:** JUnit / Spring Boot Test
- **Version Control:** Git and GitHub

## Project Structure

```text
patient-management/
│
├── patient-service/
│   ├── src/
│   │   ├── main/
│   │   │   ├── java/
│   │   │   │   └── com/company/patientservice/
│   │   │   │       ├── model/
│   │   │   │       │   └── Patient.java
│   │   │   │       │
│   │   │   │       ├── repository/
│   │   │   │       │   └── PatientRepository.java
│   │   │   │       │
│   │   │   │       └── PatientServiceApplication.java
│   │   │   │
│   │   │   └── resources/
│   │   │       ├── application.properties
│   │   │       └── data.sql
│   │   │
│   │   └── test/
│   │
│   ├── pom.xml
│   ├── mvnw
│   └── README.md
│
├── .gitattributes
├── .gitignore
└── README.md
```

## Current Implementation

### 1. Patient Entity and Database Persistence

- Created the `Patient` entity using JPA annotations.
- Configured the H2 in-memory database.
- Configured Hibernate to manage database schema creation.
- Verified the `patient` table through the H2 database console.

### 2. Database Initialization and Seed Data

- Created `data.sql` to initialize the patient table and insert sample records.
- Added 15 sample patient records.
- Used conditional inserts to avoid duplicate records during initialization.

## Running the Application

Navigate to the patient service:

```bash
cd patient-service
```

Run the application using Maven Wrapper:

```bash
./mvnw spring-boot:run
```

The application runs on:

```text
http://localhost:4000
```

## H2 Database Console

Open:

```text
http://localhost:4000/h2-console
```

Use the following connection details:

| Property | Value |
|---|---|
| JDBC URL | `jdbc:h2:mem:testdb` |
| User Name | `admin_viewer` |
| Password | `password` |
| Driver Class | `org.h2.Driver` |

The H2 database is configured as an in-memory database. Its data is reset when the application shuts down.

## Development Roadmap

The project will progressively introduce the following backend concepts:

- [x] Patient entity and JPA persistence
- [x] H2 database configuration
- [x] Sample patient seed data
- [x] Patient repository layer
- [ ] Patient service layer
- [ ] REST API controllers
- [ ] Request validation
- [ ] Global exception handling
- [ ] Unit and integration testing
- [ ] PostgreSQL integration
- [ ] Dockerization
- [ ] Microservices communication
- [ ] API Gateway and service discovery

## Learning Objectives

The goal is to understand how a backend application is designed and developed, including:

- Layered architecture and separation of concerns
- Object-relational mapping and database transactions
- REST API design
- Dependency injection and Spring container
- Exception handling and validation
- Testing and maintainability
- Microservices architecture and distributed system concepts

---

**Status:** Work in Progress
