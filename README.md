# Spring MVC CRUD Demo

A backend application developed using the Spring MVC framework to implement REST APIs for student management.

This project demonstrates manual Spring MVC configuration, IoC container initialization, DispatcherServlet setup, and embedded Apache Tomcat server configuration.

## Technologies Used

- Java
- Spring Framework
- Spring MVC
- Apache Tomcat (Embedded)
- REST API
- Maven (if applicable)
- Postman

## Features

- Create a student record
- Retrieve a student by ID
- Retrieve all student records
- REST API development using Spring MVC
- Constructor-based dependency injection
- Spring IoC container configuration
- DispatcherServlet configuration
- Programmatic embedded Tomcat server setup

## API Endpoints

| HTTP Method | Endpoint | Description |
|---|---|---|
| POST | `/students` | Create a student |
| GET | `/students/{id}` | Retrieve student by ID |
| GET | `/students` | Retrieve all students |

## Application Configuration

The application uses:

- `AnnotationConfigWebApplicationContext` to initialize the Spring application context.
- `WebConfig` to register Spring MVC configuration.
- `DispatcherServlet` to handle incoming HTTP requests.
- Embedded Apache Tomcat to run the application.
- Port `8080` as the server port.

## How to Run

1. Clone this repository.
2. Open the project in IntelliJ IDEA.
3. Configure the required project dependencies.
4. Run the `Main.java` class.
5. Wait for the Tomcat server to start.
6. The application runs on `http://localhost:8080`.
7. Test the REST APIs using Postman.

## Example API URLs

**Create Student**
```http
POST http://localhost:8080/students
```

**Get Student by ID**
```http
GET http://localhost:8080/students/1
```

**Get All Students**
```http
GET http://localhost:8080/students
```

## Project Purpose

This project was developed to understand Spring MVC architecture, DispatcherServlet, IoC container initialization, dependency injection, REST API development, and embedded Tomcat configuration.