
# EduManage – Student Management System (Backend)

EduManage is a backend system built using Spring Boot to manage student information efficiently. It supports secure access through JWT-based authentication and role-based authorization, ensuring that only permitted users can perform specific operations. The project follows a clean layered architecture and uses MySQL as the database.

## Features

* CRUD operations for managing student records
* JWT authentication and role-based access control
* Layered structure: Controller, Service, Repository
* Centralized exception handling and input validations
* MySQL integration using Spring Data JPA

## Tech Stack

* Java 17
* Spring Boot
* Spring Web
* Spring Security (JWT)
* Spring Data JPA
* MySQL
* Maven

## Project Structure

* **Controller Layer** – Handles HTTP requests and responses
* **Service Layer** – Contains business logic
* **Repository Layer** – Interacts with the MySQL database
* **Security Layer** – Implements JWT, authentication filters, user roles, and access rules

## Database

MySQL is used to store user data, roles, and student records.
You can configure the database connection in `application.properties`:

```
spring.datasource.url=jdbc:mysql://localhost:3306/edumanage
spring.datasource.username=your_username
spring.datasource.password=your_password
spring.jpa.hibernate.ddl-auto=update
```

## Running the Project

1. Clone the repository
2. Configure MySQL credentials in `application.properties`
3. Run the application using:

   ```
   mvn spring-boot:run
   ```
4. Access the endpoints using Postman or any REST client
