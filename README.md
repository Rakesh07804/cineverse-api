# CineVerse

CineVerse is a Spring Boot REST API for managing movies.

## Technologies
- Java 17
- Spring Boot
- Spring Data JPA
- MySQL
- Maven
- Swagger/OpenAPI

## Features
- Create movie
- Get all movies
- Get movie by ID
- Update movie
- Delete movie
- Filter movies by genre
- Filter movies by language
- Filter movies by director
- Filter movies by rating
- Filter movies by release year
- Pagination and sorting

## Running the project

1. Start MySQL
2. Create the database:
   CREATE DATABASE cineverse;
3. Configure application.properties
4. Run:

.\mvnw.cmd spring-boot:run

## API
http://localhost:8080/movies

## Swagger
http://localhost:8080/swagger-ui.html