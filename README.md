# 🛒 E-Commerce Backend (Spring Boot)

A production-grade **E-Commerce REST API** built using **Spring Boot, Spring Security, JWT, JPA, Hibernate, MySQL**, and documented using **Swagger-OpenAPI**.

---

## 🚀 Tech Stack
- Java 17
- Spring Boot 3.3.5
- Spring Security + JWT
- Spring Data JPA (Hibernate)
- MySQL Database
- Validation API
- Swagger (OpenAPI v3)
- Lombok

---

## ✨ Features
### 🔐 Authentication & Authorization
- Register & Login APIs
- JWT Token Based Authentication
- Role Based Access (ADMIN / USER)

### 🛍️ Product Module
- Add Product (ADMIN)
- Update Product (ADMIN)
- Delete Product (ADMIN)
- Fetch Products (Public)
- Image Upload Support

### 📁 Category Module
- Category CRUD
- Category-Product Mapping

### 🧾 Global Exception Handling
- Validation errors handled globally
- Custom Exceptions

### 📑 Swagger API Documentation
- View all endpoints in UI
- Try requests directly---

## 🔧 Configuration (application.properties)

## 🚀 Run the Application
### Using IntelliJ or Eclipse

### Using Maven Command
mvn spring-boot:run---

## 📦 Dependencies
- Spring Boot Starter Web
- Spring Boot Starter Security
- Spring Boot Starter JPA
- JWT Auth Dependencies
- Lombok
- Swagger OpenAPI
- MySQL Connector
---
## 🛡️ Security Key Notes
- JWT token must be passed in Header:
## 📂 Project Structure--

## 📦 Dependencies
- Spring Boot Starter Web
- Spring Boot Starter Security
- Spring Boot Starter JPA
- JWT Auth Dependencies
- Lombok
- Swagger OpenAPI
- MySQL Connector--

## 🛡️ Security Key Notes
- JWT token must be passed in Header:
- Authorization: Bearer <token>
- - Admin-only endpoints are protected with:
@PreAuthorize("hasRole('ADMIN')")
## ⭐ Contribute
Pull requests are welcome! Suggestions also appreciated.--

## 📜 License
This project is released under the MIT License.

