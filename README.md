# Spring Boot Learning

A Spring Boot practice project for building a layered REST API: schools, students and student profiles stored in PostgreSQL.

## What it covers

- Entities and relationships with Spring Data JPA (school to students, student to profile)
- Controller, service and repository layers
- DTOs and mappers to keep entities out of the API

## Tech stack

Java 25 · Spring Boot 4 · Spring Web MVC · Spring Data JPA · PostgreSQL · Maven

## Run locally

Point `src/main/resources/application.yaml` at a PostgreSQL database, then run:

```bash
./mvnw spring-boot:run
```
