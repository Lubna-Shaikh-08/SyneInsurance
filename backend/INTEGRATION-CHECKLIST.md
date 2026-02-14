# Integration Checklist - FinalProject

## ✅ Step 1: Update Configuration Files

### Policy Service
Edit `FinalProject/policy-service.vwithoutkafka/src/main/resources/application.yaml`

Add at the end:
```yaml
jwt:
  secret: change_this_to_a_long_random_secret_at_least_32_chars_for_production_use
  expiration-ms: 86400000

kafka:
  bootstrap-servers: localhost:9092
  producer:
    key-serializer: org.apache.kafka.common.serialization.StringSerializer
    value-serializer: org.springframework.kafka.support.serializer.JsonSerializer
```

### Claim Service
Edit `FinalProject/Claim-service-backend/src/main/resources/application.yaml`

Add at the end:
```yaml
jwt:
  secret: change_this_to_a_long_random_secret_at_least_32_chars_for_production_use
  expiration-ms: 86400000

kafka:
  bootstrap-servers: localhost:9092
  producer:
    key-serializer: org.apache.kafka.common.serialization.StringSerializer
    value-serializer: org.springframework.kafka.support.serializer.JsonSerializer
```

### Payment Service
Edit `FinalProject/payment-service/src/main/resources/application.yaml`

Add at the end:
```yaml
jwt:
  secret: change_this_to_a_long_random_secret_at_least_32_chars_for_production_use
  expiration-ms: 86400000

kafka:
  bootstrap-servers: localhost:9092
  producer:
    key-serializer: org.apache.kafka.common.serialization.StringSerializer
    value-serializer: org.springframework.kafka.support.serializer.JsonSerializer
```

## ✅ Step 2: Create Databases

Open MySQL Workbench and run:

```sql
CREATE DATABASE IF NOT EXISTS user_service_db;
CREATE DATABASE IF NOT EXISTS policy_service;
CREATE DATABASE IF NOT EXISTS claimdb;
CREATE DATABASE IF NOT EXISTS payment_db;
CREATE DATABASE IF NOT EXISTS icms;

SHOW DATABASES;
```

## ✅ Step 3: Build All Services

```bash
# User Service
cd FinalProject/user-service
mvnw clean install

# Policy Service
cd FinalProject/policy-service.vwithoutkafka
mvnw clean install

# Claim Service
cd FinalProject/Claim-service-backend
mvnw clean install

# Payment Service
cd FinalProject/payment-service
mvnw clean install

# Notification Service
cd FinalProject/notification
mvnw clean install

# Gateway
cd FinalProject/api
mvnw clean install

# Eureka
cd FinalProject/eureka.v1 1
mvnw clean install
```

## ✅ Step 4: Start Services (In Order)

Open 7 separate terminals:

### Terminal 1 - Eureka
```bash
cd FinalProject/eureka.v1 1
mvnw spring-boot:run
```
⏳ Wait 30 seconds

### Terminal 2 - Gateway
```bash
cd FinalProject/api
mvnw spring-boot:run
```
⏳ Wait 15 seconds

### Terminal 3 - User Service
```bash
cd FinalProject/user-service
mvnw spring-boot:run
```

### Terminal 4 - Policy Service
```bash
cd FinalProject/policy-service.vwithoutkafka
mvnw spring-boot:run
```

### Terminal 5 - Claim Service
```bash
cd FinalProject/Claim-service-backend
mvnw spring-boot:run
```

### Terminal 6 - Payment Service
```bash
cd FinalProject/payment-service
mvnw spring-boot:run
```

### Terminal 7 - Notification Service
```bash
cd FinalProject/notification
mvnw spring-boot:run
```

## ✅ Step 5: Verify Services

- [ ] Check Eureka: http://localhost:8761
  - Should show 6 services registered

- [ ] Check Gateway: http://localhost:8080/actuator/health
  - Should return: `{"status":"UP"}`

## ✅ Step 6: Test Authentication

### Register Admin
```bash
curl -X POST http://localhost:8080/api/auth/register ^
  -H "Content-Type: application/json" ^
  -d "{\"username\":\"admin\",\"email\":\"admin@insurance.com\",\"password\":\"admin123\",\"fullName\":\"Admin User\",\"phoneNumber\":\"1234567890\",\"role\":\"ADMIN\"}"
```

### Register User
```bash
curl -X POST http://localhost:8080/api/auth/register ^
  -H "Content-Type: application/json" ^
  -d "{\"username\":\"john\",\"email\":\"john@example.com\",\"password\":\"john123\",\"fullName\":\"John Doe\",\"phoneNumber\":\"9876543210\",\"role\":\"USER\"}"
```

### Login as Admin
```bash
curl -X POST http://localhost:8080/api/auth/login ^
  -H "Content-Type: application/json" ^
  -d "{\"username\":\"admin\",\"password\":\"admin123\"}"
```
**Save the token!**

### Login as User
```bash
curl -X POST http://localhost:8080/api/auth/login ^
  -H "Content-Type: application/json" ^
  -d "{\"username\":\"john\",\"password\":\"john123\"}"
```
**Save the token!**

## ✅ Step 7: Test Complete Workflow

### 1. Create Policy (Admin)
```bash
curl -X POST http://localhost:8080/api/admin/policies ^
  -H "Content-Type: application/json" ^
  -H "Authorization: Bearer ADMIN_TOKEN" ^
  -d "{\"policyName\":\"Health Insurance\",\"policyType\":\"HEALTH\",\"coverageAmount\":500000,\"premium\":15000,\"duration\":12}"
```
**Save the policy ID!**

### 2. View Policies (User)
```bash
curl -X GET http://localhost:8080/api/policies ^
  -H "Authorization: Bearer USER_TOKEN"
```

### 3. Create Claim (User)
```bash
curl -X POST http://localhost:8080/api/claims ^
  -H "Content-Type: application/json" ^
  -H "Authorization: Bearer USER_TOKEN" ^
  -d "{\"policyId\":\"POLICY_UUID\",\"description\":\"Medical treatment\",\"claimAmount\":50000,\"incidentDate\":\"2026-02-10\"}"
```
**Save the claim ID!**

### 4. Approve Claim (Admin)
```bash
curl -X PATCH http://localhost:8080/api/claims/CLAIM_UUID/status ^
  -H "Content-Type: application/json" ^
  -H "Authorization: Bearer ADMIN_TOKEN" ^
  -d "{\"status\":\"APPROVED\",\"remarks\":\"Approved\"}"
```

### 5. Make Payment (User)
```bash
curl -X POST http://localhost:8080/api/payments ^
  -H "Content-Type: application/json" ^
  -H "Authorization: Bearer USER_TOKEN" ^
  -d "{\"claimId\":\"CLAIM_UUID\",\"amount\":50000,\"paymentMethod\":\"CREDIT_CARD\"}"
```

## ✅ Step 8: Verify Integration

- [ ] User can register and login
- [ ] Admin can create policies
- [ ] User can view policies
- [ ] User can create claims
- [ ] Admin can approve claims
- [ ] User can make payments
- [ ] All services show in Eureka
- [ ] No JWT validation errors in logs

## 🎉 Integration Complete!

If all steps are completed successfully, your FinalProject microservices are fully integrated!

## 📚 Documentation

- `INTEGRATION-PLAN.md` - Integration architecture
- `INTEGRATION-COMPLETE.md` - Complete API reference
- `QUICK-START.md` - Quick start guide
- `SETUP-GUIDE.md` - Detailed setup

## 🔧 Troubleshooting

### Build Errors?
- Check Java 17 is installed
- Run `mvnw clean install` again
- Check for missing dependencies

### Service Won't Start?
- Check if port is already in use
- Verify MySQL is running
- Check database exists

### JWT Errors?
- Verify same `jwt.secret` in all services
- Check token format: `Bearer <token>`
- Ensure token hasn't expired

### Service Not in Eureka?
- Wait 30-60 seconds
- Check `spring.application.name`
- Verify Eureka URL

Good luck! 🚀
