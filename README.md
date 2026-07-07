# 💳 Payment Gateway Service

<p align="left">

![Java](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Spring Boot](https://img.shields.io/badge/Spring%20Boot-6DB33F?style=for-the-badge&logo=springboot&logoColor=white)
![Spring Security](https://img.shields.io/badge/Spring%20Security-6DB33F?style=for-the-badge&logo=springsecurity&logoColor=white)
![JWT](https://img.shields.io/badge/JWT-000000?style=for-the-badge&logo=jsonwebtokens&logoColor=white)
![PostgreSQL](https://img.shields.io/badge/PostgreSQL-4169E1?style=for-the-badge&logo=postgresql&logoColor=white)
![Hibernate](https://img.shields.io/badge/Hibernate-59666C?style=for-the-badge&logo=hibernate&logoColor=white)

</p>

A secure REST API backend that manages user authentication and payment records. The application demonstrates production-grade backend development using stateless JWT authentication, secure password encryption, layered architecture, and centralized exception handling.

A secure REST API backend that manages user authentication and payment records. The application demonstrates production-grade backend development using stateless JWT authentication, secure password encryption, layered architecture, and centralized exception handling.

---

# 🚀 Overview

Modern applications require secure backend systems to authenticate users, protect sensitive information, and manage payment operations. This project demonstrates how a payment management backend can be designed using industry-standard security practices and scalable software architecture.

Rather than focusing only on CRUD operations, the application implements secure authentication, encrypted credential storage, protected REST APIs, relational database management, and centralized exception handling to provide a strong foundation for payment-based applications.

---

# ✨ Key Features

### 🔐 Secure Authentication

- User Registration with BCrypt Password Encryption
- JWT-based User Login
- Stateless Authentication using Spring Security
- Protected REST APIs using Bearer Tokens

### 💳 Payment Management

- Create Payment Requests
- Retrieve Payment Details
- View All Payments
- Delete Existing Payments
- Gateway Credential Management

### ⚙️ Backend Architecture

- Layered Architecture (Controller → Service → Repository)
- DTO-based Request & Response Handling
- Global Exception Handling
- RESTful API Design
- PostgreSQL Integration using Spring Data JPA

---

# 🔒 Security Architecture

Security is the core aspect of this application.

### 🎫 JWT Authentication

After successful authentication, the server generates a signed JWT token.

Every protected API requires:

```text
Authorization: Bearer <JWT_TOKEN>
```

The JWT Authentication Filter validates every incoming request before allowing access to secured resources.

---

### 🔑 Password Protection

Passwords are never stored in plain text.

The application encrypts passwords using **BCrypt** before persisting them in PostgreSQL, ensuring secure credential storage.

---

### ⚠️ Exception Handling

Centralized exception handling provides meaningful and structured API responses for scenarios such as:

- Invalid Login Credentials
- Duplicate User Registration
- Resource Not Found
- Unauthorized Requests
- Invalid Request Data

---

# 🛠️ Tech Stack

| Layer | Technology |
|--------|------------|
| ☕ Programming Language | Java |
| 🌱 Backend Framework | Spring Boot 3 |
| 🔐 Security | Spring Security, JWT, BCrypt |
| 🐘 Database | PostgreSQL |
| ⚙️ ORM | Spring Data JPA, Hibernate |
| 📦 Build Tool | Maven |
| 🧪 API Testing | Postman |
| 🌿 Version Control | Git & GitHub |

---

# 📡 REST API Endpoints

## 🔐 Authentication

| Method | Endpoint | Description |
|--------|----------|-------------|
| POST | `/api/auth/register` | Register a new user |
| POST | `/api/auth/login` | Authenticate a user and generate a JWT Token |

---

## 💳 Payments

| Method | Endpoint | Description |
|--------|----------|-------------|
| POST | `/api/payments/initiate` | Create a Payment |
| GET | `/api/payments` | Retrieve all Payments |
| GET | `/api/payments/{paymentId}` | Retrieve Payment Details |
| DELETE | `/api/payments/{paymentId}` | Delete a Payment |

---

# 🧠 How It Works

### 1️⃣ User Registration

- Validates user details.
- Encrypts the password using BCrypt.
- Stores user information securely in PostgreSQL.

---

### 2️⃣ User Authentication

- Validates username and password.
- Generates a signed JWT token.
- Returns the token to the client.

---

### 3️⃣ Request Authorization

- Client sends the JWT in the Authorization header.
- JWT Authentication Filter validates the token.
- Spring Security authenticates the request.
- Protected APIs become accessible only to authenticated users.

---

### 4️⃣ Payment Creation

- Validates the requested User.
- Validates the selected Gateway Credentials.
- Creates a Payment entity.
- Persists payment information in PostgreSQL.
- Returns a structured response using DTOs.

---

# 🚀 Getting Started

## 📋 Prerequisites

- ☕ Java 17 or later
- 🐘 PostgreSQL
- 📦 Maven

---

## ⚙️ Installation

### 📥 Clone the Repository

```bash
git clone https://github.com/teja060606/Payment-Gateway-Service.git
```

---

### 🗄️ Configure PostgreSQL

Update your `application.properties` file:

```properties
spring.datasource.url=jdbc:postgresql://localhost:5432/payment_gateway
spring.datasource.username=YOUR_USERNAME
spring.datasource.password=YOUR_PASSWORD
```

---

### 🔨 Build the Project

```bash
mvn clean install
```

---

### ▶️ Run the Application

```bash
mvn spring-boot:run
```

The application will start at:

```text
http://localhost:8080
```

---

# 🔮 Future Roadmap

Planned improvements include:

- 💳 Razorpay Integration
- 💰 Stripe Integration
- 🔄 Payment Webhooks
- ↩️ Refund Processing
- 🔒 Idempotency Support
- 📄 Swagger / OpenAPI Documentation
- 🐳 Docker Deployment
- 🧪 Unit & Integration Testing
- 👥 Role-Based Access Control
- 📊 Payment Analytics Dashboard

---

# 👨‍💻 Author

**Ravi Teja**

📧 Backend Developer | Java & Spring Boot Enthusiast

GitHub: **https://github.com/teja060606**
