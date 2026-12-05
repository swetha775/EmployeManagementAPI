# Employee Management System

## Project Description

Employee Management System is a RESTful web application developed using Java and Spring Boot.

This application allows users to manage employee information through REST APIs. It provides CRUD operations, employee search, department filtering, sorting and pagination.

## Features

- Create multiple employee records.
- Retrieve all employees.
- Retrieve employee details by ID.
- Update employee information.
- Delete employee records.
- Search employees by name.
- Search employees by email.
- Filter employees by department.
- Sort employees by name, salary and joining date.
- Pagination using Spring Data JPA.
- Dynamic filtering using JPA Specifications.
- Input validation for pagination and sorting parameters.
- API documentation using Swagger.

## Technologies Used

| Technology | Purpose |
|---|---|
| Java 21 | Programming language |
| Spring Boot | Backend framework |
| Spring Data JPA | Database operations |
| Hibernate | ORM |
| MySQL | Database |
| Maven | Dependency management |
| Postman | API testing |
| Swagger | API documentation |

## Project Architecture

Controller → Service → Repository → MySQL Database

## Project Structure

```text
EmployeeManagement
│
├── src/main/java/com/example/EmployeeManagement
│   │
│   ├── Controller
│   │   └── EmployeController.java
│   │
│   ├── Entity
│   │   └── Employee.java
│   │
│   ├── Repository
│   │   └── EmployeRepository.java
│   │
│   ├── Service
│   │   └── EmployeeService.java
│   │
│   ├── Specification
│   │   └── EmployeeSpecifications.java
│   │
│   └── DTO
│       └── EmployeePageResponse.java
│
└── src/main/resources
    └── application.properties
```

## Database Configuration

Create a MySQL database:

```sql
CREATE DATABASE employee_management;
```

Configure your `application.properties` file:

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/employee_management
spring.datasource.username=YOUR_USERNAME
spring.datasource.password=YOUR_PASSWORD

spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
```

Replace the username and password with your own MySQL credentials. Do not commit real passwords to GitHub.

## How to Run the Project

1. Clone the repository.
2. Open the project in IntelliJ IDEA.
3. Configure MySQL database credentials.
4. Reload Maven dependencies.
5. Run the Spring Boot application.
6. Test APIs using Postman.

## API Documentation

Swagger UI:

`http://localhost:8080/swagger-ui/index.html`

OpenAPI JSON:

`http://localhost:8080/v3/api-docs`

Detailed API documentation is available in `API_DOCUMENTATION.md`.

## API Base URL

`http://localhost:8080/emp`

## Author

Employee Management System – Java Spring Boot Project