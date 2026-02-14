# User Service - Insurance Microservices

## Overview
User authentication and authorization service with JWT-based security.

## Features
- User registration (ADMIN & USER roles)
- JWT authentication
- Role-based authorization
- Password encryption (BCrypt)
- Eureka service discovery integration

## Technology Stack
- Java 17
- Spring Boot 3.5.10
- Spring Security
- Spring Data JPA
- MySQL
- JWT (jjwt 0.11.5)
- Eureka Client

## Configuration

### Database
- Database: `user_service_db`
- Host: localhost:3306
- Username: root
- Password: mydream@dubai123

### Service
- Port: 8081
- Service Name: user-service
- Eureka: http://localhost:8761/eureka

## API Endpoints

### Public Endpoints
- `POST /api/auth/register` - Register new user
- `POST /api/auth/login` - Login and get JWT token

### Protected Endpoints
- `GET /api/auth/me` - Get current user info (requires authentication)
- `GET /api/auth/admin/test` - Admin only endpoint
- `GET /api/auth/user/test` - User/Admin endpoint

## Running the Service

### Prerequisites
1. MySQL running on port 3306
2. Database `user_service_db` created
3. Eureka Server running on port 8761

### Start Service
```bash
cd insurpro/user-service
mvnw spring-boot:run
```

Or on Windows:
```bash
cd insurpro\user-service
mvnw.cmd spring-boot:run
```

## Testing

### Register Admin User
```bash
curl -X POST http://localhost:8080/api/auth/register ^
  -H "Content-Type: application/json" ^
  -d "{\"username\":\"admin\",\"email\":\"admin@insurance.com\",\"password\":\"admin123\",\"fullName\":\"Admin User\",\"phoneNumber\":\"1234567890\",\"role\":\"ADMIN\"}"
```

### Register Regular User
```bash
curl -X POST http://localhost:8080/api/auth/register ^
  -H "Content-Type: application/json" ^
  -d "{\"username\":\"john\",\"email\":\"john@example.com\",\"password\":\"john123\",\"fullName\":\"John Doe\",\"phoneNumber\":\"9876543210\",\"role\":\"USER\"}"
```

### Login
```bash
curl -X POST http://localhost:8080/api/auth/login ^
  -H "Content-Type: application/json" ^
  -d "{\"username\":\"admin\",\"password\":\"admin123\"}"
```

### Access Protected Endpoint
```bash
curl -X GET http://localhost:8080/api/auth/me ^
  -H "Authorization: Bearer YOUR_JWT_TOKEN"
```

## Project Structure
```
user-service/
├── src/main/java/com/insurance/userservice/
│   ├── UserServiceApplication.java
│   ├── config/
│   │   └── SecurityConfig.java
│   ├── controller/
│   │   └── AuthController.java
│   ├── dto/
│   │   ├── LoginRequest.java
│   │   ├── LoginResponse.java
│   │   └── RegisterRequest.java
│   ├── entity/
│   │   ├── User.java
│   │   └── Role.java
│   ├── repository/
│   │   └── UserRepository.java
│   ├── service/
│   │   ├── UserService.java
│   │   └── JwtService.java
│   └── security/
│       ├── JwtAuthenticationFilter.java
│       └── CustomUserDetailsService.java
└── src/main/resources/
    └── application.yaml
```

## Database Schema

### users table
- id (BIGINT, PRIMARY KEY, AUTO_INCREMENT)
- username (VARCHAR, UNIQUE, NOT NULL)
- email (VARCHAR, UNIQUE, NOT NULL)
- password (VARCHAR, NOT NULL) - BCrypt encrypted
- role (VARCHAR, NOT NULL) - ADMIN or USER
- full_name (VARCHAR)
- phone_number (VARCHAR)
- active (BOOLEAN, DEFAULT TRUE)

## Security Configuration
- JWT Secret: Configured in application.yaml
- Token Expiration: 24 hours (86400000 ms)
- Password Encoding: BCrypt
- Session Management: Stateless

## Integration with Other Services
All requests should go through the API Gateway (port 8080):
- Gateway URL: http://localhost:8080/api/auth/**
- Direct URL: http://localhost:8081/api/auth/** (not recommended)

## Troubleshooting

### Service won't start
- Check if port 8081 is available
- Verify MySQL is running
- Ensure database `user_service_db` exists

### Database connection failed
- Verify MySQL credentials in application.yaml
- Check if MySQL service is running
- Ensure database exists

### JWT token invalid
- Check Authorization header format: `Bearer <token>`
- Verify jwt.secret matches across services
- Check token expiration time

## Next Steps
1. Start the service
2. Register admin and user accounts
3. Test authentication endpoints
4. Integrate with other microservices
5. Add JWT validation to other services
