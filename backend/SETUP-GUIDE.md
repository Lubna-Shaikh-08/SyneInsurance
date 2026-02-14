# Insurance Microservices - Complete Setup Guide

## ✅ What's Been Done

1. **Version Alignment** - All services now use Java 17 & Spring Boot 3.5.10
2. **User Service Created** - Complete authentication service in `insurpro/user-service/`
3. **Gateway Updated** - All routes configured with load balancing
4. **Configurations Fixed** - Eureka and service names standardized

## 📁 Project Structure

```
insurpro/
├── api/gateway.v1/gateway/          # API Gateway (Port 8080)
├── eureka.v1 1/eureka/              # Eureka Server (Port 8761)
├── user-service/                    # User Service (Port 8081) ✨ NEW
├── policy-service.vwithoutkafka/    # Policy Service (Port 8082)
├── Claim-service-backend/           # Claim Service (Port 8083)
├── notification-service/            # Notification Service (Port 8084)
└── payment-service/                 # Payment Service (Port 8085)
```

## 🗄️ MySQL Database Setup

### Step 1: Open MySQL Workbench
Connect to localhost:3306 with your root credentials

### Step 2: Create Databases
Run these commands:

```sql
CREATE DATABASE IF NOT EXISTS user_service_db;
CREATE DATABASE IF NOT EXISTS policy_service;
CREATE DATABASE IF NOT EXISTS claimdb;
CREATE DATABASE IF NOT EXISTS icms;
CREATE DATABASE IF NOT EXISTS payment_db;

SHOW DATABASES;
```

### Database Details

| Database | Service | Port |
|----------|---------|------|
| user_service_db | User Service | 8081 |
| policy_service | Policy Service | 8082 |
| claimdb | Claim Service | 8083 |
| icms | Notification Service | 8084 |
| payment_db | Payment Service | 8085 |

**Connection:**
- Host: localhost:3306
- Username: root
- Password: mydream@dubai123

## 🚀 Starting Services

### Prerequisites
- ✅ Java 17 installed
- ✅ Maven installed (or use mvnw)
- ✅ MySQL running on port 3306
- ✅ All databases created
- ✅ Kafka running on port 9092 (for notification & payment)

### Start Order (Important!)

**Terminal 1 - Eureka Server**
```bash
cd insurpro/eureka.v1 1/eureka
mvnw spring-boot:run
```
Wait 30 seconds for Eureka to fully start

**Terminal 2 - API Gateway**
```bash
cd insurpro/api/gateway.v1/gateway
mvnw spring-boot:run
```
Wait 15 seconds for Gateway to register

**Terminal 3 - User Service**
```bash
cd insurpro/user-service
mvnw spring-boot:run
```

**Terminal 4 - Policy Service**
```bash
cd insurpro/policy-service.vwithoutkafka/InsuranceFinalProject/policy-service
mvnw spring-boot:run
```

**Terminal 5 - Claim Service**
```bash
cd insurpro/Claim-service-backend
mvnw spring-boot:run
```

**Terminal 6 - Notification Service**
```bash
cd insurpro/notification-service
mvnw spring-boot:run
```

**Terminal 7 - Payment Service**
```bash
cd insurpro/payment-service
mvnw spring-boot:run
```

### Verify Services Running

1. **Eureka Dashboard**: http://localhost:8761
   - Should show all 6 services registered

2. **Gateway Health**: http://localhost:8080/actuator/health

## 🧪 Testing User Service

### 1. Register Admin User

```bash
curl -X POST http://localhost:8080/api/auth/register ^
  -H "Content-Type: application/json" ^
  -d "{\"username\":\"admin\",\"email\":\"admin@insurance.com\",\"password\":\"admin123\",\"fullName\":\"Admin User\",\"phoneNumber\":\"1234567890\",\"role\":\"ADMIN\"}"
```

### 2. Register Regular User

```bash
curl -X POST http://localhost:8080/api/auth/register ^
  -H "Content-Type: application/json" ^
  -d "{\"username\":\"john\",\"email\":\"john@example.com\",\"password\":\"john123\",\"fullName\":\"John Doe\",\"phoneNumber\":\"9876543210\",\"role\":\"USER\"}"
```

### 3. Login

```bash
curl -X POST http://localhost:8080/api/auth/login ^
  -H "Content-Type: application/json" ^
  -d "{\"username\":\"admin\",\"password\":\"admin123\"}"
```

**Response:**
```json
{
  "token": "eyJhbGciOiJIUzI1NiJ9...",
  "username": "admin",
  "role": "ADMIN",
  "message": "Login successful"
}
```

### 4. Get Current User (Protected)

```bash
curl -X GET http://localhost:8080/api/auth/me ^
  -H "Authorization: Bearer YOUR_TOKEN_HERE"
```

### 5. Test Admin Endpoint

```bash
curl -X GET http://localhost:8080/api/auth/admin/test ^
  -H "Authorization: Bearer ADMIN_TOKEN_HERE"
```

## 📊 Service Ports & Routes

| Service | Port | Gateway Route | Direct URL |
|---------|------|---------------|------------|
| Eureka | 8761 | - | http://localhost:8761 |
| Gateway | 8080 | - | http://localhost:8080 |
| User | 8081 | /api/auth/** | http://localhost:8081 |
| Policy | 8082 | /api/policies/** | http://localhost:8082 |
| Claim | 8083 | /api/claims/** | http://localhost:8083 |
| Notification | 8084 | /api/notifications/** | http://localhost:8084 |
| Payment | 8085 | /api/payments/** | http://localhost:8085 |

**Note:** Always use Gateway URL (port 8080) for API calls

## 🔐 Authentication Flow

1. User registers or logs in → Receives JWT token
2. User includes token in Authorization header: `Bearer <token>`
3. Gateway forwards request to appropriate service
4. Service validates token and processes request

## 🔧 Common Issues & Solutions

### Issue: Service not registering with Eureka
**Solution:**
- Wait 30-60 seconds after starting
- Check `spring.application.name` in application.yaml
- Verify Eureka URL: http://localhost:8761/eureka

### Issue: Database connection failed
**Solution:**
- Verify MySQL is running: `net start MySQL80`
- Check databases exist: `SHOW DATABASES;`
- Verify credentials in application.yaml

### Issue: Port already in use
**Solution:**
```bash
# Find process using port
netstat -ano | findstr :8081

# Kill process
taskkill /PID <process_id> /F
```

### Issue: JWT token invalid
**Solution:**
- Check header format: `Authorization: Bearer <token>`
- Verify jwt.secret is same across services
- Check token hasn't expired (24 hours)

## 📝 Next Steps

1. ✅ Create all databases in MySQL
2. ✅ Start services in correct order
3. ✅ Test authentication endpoints
4. Add JWT validation to other services
5. Implement business logic in each service
6. Add API documentation (Swagger)
7. Set up monitoring and logging
8. Configure centralized configuration

## 🎯 Testing Workflow

1. Register admin and user accounts
2. Login to get JWT tokens
3. Use tokens to access protected endpoints
4. Create a policy (Policy Service)
5. Create a claim (Claim Service)
6. Process payment (Payment Service)
7. Verify notification sent (Notification Service)

## 📚 Additional Resources

- User Service README: `insurpro/user-service/README.md`
- Gateway files: Check `gateway/user-service-files/` for documentation
- Database setup: `gateway/user-service-files/database-setup.sql`

## 🎉 You're Ready!

Your microservices architecture is now set up with:
- ✅ Service Discovery (Eureka)
- ✅ API Gateway
- ✅ Authentication & Authorization (User Service)
- ✅ JWT Security
- ✅ Load Balancing
- ✅ Microservices Communication

Start building your insurance application! 🚀
