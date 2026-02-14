# Quick Start Guide - 3 Steps to Run Your Microservices

## ✅ Step 1: Setup MySQL (2 minutes)

Open MySQL Workbench and run:

```sql
CREATE DATABASE IF NOT EXISTS user_service_db;
CREATE DATABASE IF NOT EXISTS policy_service;
CREATE DATABASE IF NOT EXISTS claimdb;
CREATE DATABASE IF NOT EXISTS icms;
CREATE DATABASE IF NOT EXISTS payment_db;
```

## ✅ Step 2: Start Services (5 minutes)

Open 7 separate terminals and run these commands:

### Terminal 1 - Eureka
```bash
cd insurpro/eureka.v1 1/eureka
mvnw spring-boot:run
```
⏳ Wait 30 seconds

### Terminal 2 - Gateway
```bash
cd insurpro/api/gateway.v1/gateway
mvnw spring-boot:run
```
⏳ Wait 15 seconds

### Terminal 3 - User Service
```bash
cd insurpro/user-service
mvnw spring-boot:run
```

### Terminal 4 - Policy Service
```bash
cd insurpro/policy-service.vwithoutkafka/InsuranceFinalProject/policy-service
mvnw spring-boot:run
```

### Terminal 5 - Claim Service
```bash
cd insurpro/Claim-service-backend
mvnw spring-boot:run
```

### Terminal 6 - Notification Service
```bash
cd insurpro/notification-service
mvnw spring-boot:run
```

### Terminal 7 - Payment Service
```bash
cd insurpro/payment-service
mvnw spring-boot:run
```

## ✅ Step 3: Test (2 minutes)

### Check Eureka Dashboard
Open: http://localhost:8761

You should see all 6 services registered!

### Register Admin User
```bash
curl -X POST http://localhost:8080/api/auth/register ^
  -H "Content-Type: application/json" ^
  -d "{\"username\":\"admin\",\"email\":\"admin@insurance.com\",\"password\":\"admin123\",\"fullName\":\"Admin User\",\"phoneNumber\":\"1234567890\",\"role\":\"ADMIN\"}"
```

### Login
```bash
curl -X POST http://localhost:8080/api/auth/login ^
  -H "Content-Type: application/json" ^
  -d "{\"username\":\"admin\",\"password\":\"admin123\"}"
```

You'll receive a JWT token! 🎉

---

## 📋 Service Ports

- Eureka: 8761
- Gateway: 8080
- User: 8081
- Policy: 8082
- Claim: 8083
- Notification: 8084
- Payment: 8085

## 🔑 All API Calls Go Through Gateway

Use: `http://localhost:8080/api/...`

## 📚 Need More Details?

See `SETUP-GUIDE.md` for complete documentation.

---

**That's it! Your microservices are running! 🚀**
