# 🔐 Refresh Token & Logout - Spring Boot JWT Demo

This project demonstrates how to implement **JWT Authentication** in a Spring Boot application with support for:

- ✅ Access Token (JWT)
- 🔁 Refresh Token
- 🚪 Logout (Token Invalidation)

It extends a basic JWT authentication system by adding secure session handling using refresh tokens stored in a database.

---

## 🚀 Features

### 🔑 Authentication

- User registration (Signup)
- User login (Signin)
- JWT-based authentication for protected endpoints

### 🔁 Refresh Token

- Generate new access tokens without re-authentication
- Refresh tokens are stored in the database
- Token expiration handling

### 🚪 Logout

- Invalidate user session by deleting refresh token
- Prevent reuse of refresh tokens

---

## 🧱 Technologies Used

- Java 17+
- Spring Boot
- Spring Security
- Spring Data JPA
- H2 / PostgreSQL (configurable)
- JWT (JSON Web Token)

---

## 📂 Project Structure

```plaintext
src/main/java/com/example/jwtdemo
│
├── controller
│   └── AuthController.java
│
├── model
│   ├── User.java
│   └── RefreshToken.java
│
├── repository
│   ├── UserRepository.java
│   └── RefreshTokenRepository.java
│
├── service
│   ├── AuthService.java
│   └── RefreshTokenService.java
│
├── security
│   ├── JwtUtils.java
│   ├── AuthTokenFilter.java
│   └── SecurityConfig.java
```

---

## 🧩 Core Concepts

### 1. Access Token (JWT)

- Used to authenticate API requests
- Short-lived token
- Sent via HTTP header:

```http
Authorization: Bearer <access_token>
```

---

### 2. Refresh Token

- Stored in the database
- Used to obtain a new access token
- Has a longer expiration time than access tokens

Example entity:

```java
@Entity
public class RefreshToken {
    private Long id;
    private User user;
    private String token;
    private Instant expiryDate;
}
```

---

## 🔌 API Endpoints

### 📝 Register

```http
POST /api/auth/signup
```

Request Body:

```json
{
  "username": "testuser",
  "password": "testpass"
}
```

---

### 🔐 Login

```http
POST /api/auth/signin
```

Response:

```json
{
  "token": "access-token",
  "refreshToken": "refresh-token"
}
```

---

### 🔁 Refresh Token

```http
POST /api/auth/refresh
```

Request Body:

```json
{
  "refreshToken": "your-refresh-token"
}
```

Response:

```json
{
  "token": "new-access-token"
}
```

➡️ If the refresh token is expired, the user must log in again.

---

### 🚪 Logout

```http
POST /api/auth/logout
```

Request Body:

```json
{
  "refreshToken": "your-refresh-token"
}
```

➡️ The refresh token will be deleted from the database and can no longer be used.

---

## ⚙️ Configuration

Add the following to `application.properties`:

```properties
jwt.secret=your_secret_key
jwt.expiration=3600000
jwt.refreshExpirationMs=86400000
```

---

## 🧪 Testing

You can test the API using:

- Postman
- curl

### Suggested Flow:

1. Register a new user
2. Login to get tokens
3. Access protected endpoints
4. Refresh the access token
5. Logout

---

## ▶️ Running the Application

```bash
mvn spring-boot:run
```

Application will run at:

```
http://localhost:8080
```

---

## 🧠 Why Use Refresh Tokens?

- Improves security by limiting exposure of access tokens
- Eliminates the need for frequent logins
- Enables better session management

---

## 📌 Notes

- Access tokens are stateless
- JWT cannot be invalidated directly after issuance
- Logout is handled by removing refresh tokens from the database

---

## ⭐ Conclusion

This project is a great starting point for:

- Learning JWT authentication with refresh tokens
- Building secure REST APIs
- Implementing production-ready authentication systems

---
