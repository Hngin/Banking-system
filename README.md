# Banking System

A backend banking system built with Java and Spring Boot that provides core banking functionalities such as:

- User authentication
- Account management
- Balance handling
- Transaction processing

---

## Tech Stack

- Java
- Spring Boot
- Spring Security
- Spring Data JPA / Hibernate
- MySQL
- Docker
- Maven
- Swagger / OpenAPI

---

## Features

- User authentication and authorization
- JWT-based security
- Account management
- Deposit and withdraw money
- Transfer money between accounts
- Transaction history
- RESTful API architecture
- Global exception handling
- Input validation
- API documentation with Swagger
- MySQL database integration
- Dockerized database setup

---

## Project Structure

```bash
src
├── main
│   ├── java
│   │   └── com.example.bankingsystem
│   │       ├── controller
│   │       ├── service
│   │       ├── repository
│   │       ├── entity
│   │       ├── dto
│   │       ├── security
│   │       ├── exception
│   │       └── config
│   └── resources
│       └── application.yml
```

---

## API Modules

### Authentication

- Register user
- Login user
- JWT token generation

### Account

- Create bank account
- Get account information
- Check account balance

### Transaction

- Deposit money
- Withdraw money
- Transfer money
- View transaction history

---

## Database

This project uses MySQL as the main database.

### Example Entities

- User
- Account
- Transaction
- Role

Relationships are handled using JPA/Hibernate.

---

## Getting Started

### Prerequisites

Make sure you have installed:

- Java 17+
- Maven
- Docker
- MySQL (optional if using Docker)

---

## Installation

### 1. Clone the Repository

```bash
git clone https://github.com/Hngin/banking-system.git
```

### 2. Navigate to the Project Folder

```bash
cd banking-system
```

### 3. Configure Environment Variables

Update database configuration inside:

```bash
src/main/resources/application.yml
```

Example configuration:

```yml
spring:
  datasource:
    url: jdbc:mysql://localhost:3306/banking_system
    username: root
    password: your_password
```

---

## Run MySQL with Docker

```bash
docker compose up -d
```

---

## Run the Application

```bash
mvn spring-boot:run
```

Application runs at:

```bash
http://localhost:8080
```

---

## Swagger API Documentation

Swagger UI:

```bash
http://localhost:8080/swagger-ui/index.html
```

---

## Security

This project uses Spring Security with JWT Authentication.

### Security Features

- Password encryption with BCrypt
- JWT token validation
- Role-based authorization
- Protected API endpoints

---

## Example API Endpoints

### Authentication

```http
POST /api/auth/register
POST /api/auth/login
```

### Account

```http
GET /api/accounts/{id}
GET /api/accounts/balance
```

### Transaction

```http
POST /api/transactions/deposit
POST /api/transactions/withdraw
POST /api/transactions/transfer
```

---

## Future Improvements

- Email verification
- Refresh token support
- Unit and integration testing
- Transaction rollback handling
- Redis caching
- CI/CD pipeline
- Banking analytics dashboard

---

## Learning Goals

This project was built to practice:

- Backend architecture
- Spring Boot development
- REST API design
- Authentication & authorization
- Database design with JPA/Hibernate
- Dockerized development workflow
- Secure backend development

---

## Author

Nguyen
