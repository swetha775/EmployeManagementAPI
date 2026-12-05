# Employee Management System – API Documentation

## 1. Project Overview

The Employee Management System is a RESTful Spring Boot application used to manage employee records. It supports employee creation, retrieval, updating, deletion, searching, filtering, sorting and pagination.

## 2. Base URL

`http://localhost:8080/emp`

## 3. Employee APIs

### 3.1 Save Employees

- Method: POST
- Endpoint: `/saveAll`
- Description: Saves multiple employee records.

Request Body:
```json
[
  {
    "employeeName": "John",
    "email": "john@gmail.com",
    "phoneNumber": "9876543210",
    "department": "IT",
    "salary": 50000,
    "joiningDate": "2026-01-15"
  }
]
```

### 3.2 Get All Employees

- Method: GET
- Endpoint: `/getAll`
- Description: Retrieves all employee records.

### 3.3 Get Employee By ID

- Method: GET
- Endpoint: `/get/{id}`
- Example: `/get/1`
- Description: Retrieves an employee using employee ID.

### 3.4 Update Employee

- Method: PUT
- Endpoint: `/update/{id}`
- Example: `/update/1`
- Description: Updates employee details.

### 3.5 Delete Employee

- Method: DELETE
- Endpoint: `/delete/{id}`
- Example: `/delete/1`
- Description: Deletes an employee using employee ID.

## 4. Search APIs

### 4.1 Search By Employee Name

- Method: GET
- Endpoint: `/search/name?name=John`
- Description: Searches employees by name.

### 4.2 Search By Email

- Method: GET
- Endpoint: `/search/email?email=john@gmail.com`
- Description: Searches employees by email.

## 5. Filter API

### Filter By Department

- Method: GET
- Endpoint: `/filter/department?department=IT`
- Description: Retrieves employees belonging to a particular department.

## 6. Sorting API

- Method: GET
- Endpoint: `/employees/sort`
- Parameters:
    - `name`: employeeName, salary or joiningDate
    - `direction`: asc or desc

Example:
`/employees/sort?name=salary&direction=desc`

## 7. Pagination and Dynamic Filtering API

- Method: GET
- Endpoint: `/employees`

Supported parameters:

| Parameter | Description | Default |
|---|---|---|
| name | Employee name search | None |
| email | Employee email search | None |
| department | Department filter | None |
| page | Page number (zero-based) | 0 |
| size | Records per page | 10 |
| sortBy | Sorting field | employeeName |
| direction | Sorting direction | asc |

Example:

`/employees?name=John&department=IT&page=0&size=5&sortBy=salary&direction=desc`

## 8. Error Handling

| Scenario | Expected HTTP status |
|---|---|
| Invalid page number | 400 Bad Request |
| Invalid page size | 400 Bad Request |
| Unsupported sorting field | 400 Bad Request |
| Invalid sorting direction | 400 Bad Request |
| No matching search results | 200 OK with empty content |

## 9. Technologies Used

- Java
- Spring Boot
- Spring Data JPA
- Hibernate
- MySQL
- Maven
- Postman
- Swagger / OpenAPI