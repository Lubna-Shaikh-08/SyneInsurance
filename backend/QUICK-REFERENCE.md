# Quick Reference - FinalProject

## 🚀 Service Ports

| Service | Port | Path |
|---------|------|------|
| Eureka | 8761 | http://localhost:8761 |
| Gateway | 8080 | http://localhost:8080 |
| User | 8081 | /api/auth/** |
| Policy | 8082 | /api/policies/** |
| Claim | 8083 | /api/claims/** |
| Notification | 8084 | /api/notifications/** |
| Payment | 8085 | /api/payments/** |

## 🗄️ Databases

```sql
CREATE DATABASE user_service_db;
CREATE DATABASE policy_service;
CREATE DATABASE claimdb;
CREATE DATABASE payment_db;
CREATE DATABASE icms;
```

## 🔑 Quick Test Commands

### Register Admin
```bash
curl -X POST http://localhost:8080/api/auth/register ^
  -H "Content-Type: application/json" ^
  -d "{\"username\":\"admin\",\"email\":\"admin@insurance.com\",\"password\":\"admin123\",\"fullName\":\"Admin User\",\"role\":\"ADMIN\"}"
```

### Login
```bash
curl -X POST http://localhost:8080/api/auth/login ^
  -H "Content-Type: application/json" ^
  -d "{\"username\":\"admin\",\"password\":\"admin123\"}"
```

### Create Policy (Admin)
```bash
curl -X POST http://localhost:8080/api/admin/policies ^
  -H "Authorization: Bearer TOKEN" ^
  -H "Content-Type: application/json" ^
  -d "{\"policyName\":\"Health Insurance\",\"policyType\":\"HEALTH\",\"coverageAmount\":500000,\"premium\":15000,\"duration\":12}"
```

### View Policies (User)
```bash
curl -X GET http://localhost:8080/api/policies ^
  -H "Authorization: Bearer TOKEN"
```

### Create Claim (User)
```bash
curl -X POST http://localhost:8080/api/claims ^
  -H "Authorization: Bearer TOKEN" ^
  -H "Content-Type: application/json" ^
  -d "{\"policyId\":\"UUID\",\"description\":\"Medical\",\"claimAmount\":50000}"
```

## 🔧 Start Commands

```bash
# 1. Eureka
cd FinalProject/eureka.v1 1
mvnw spring-boot:run

# 2. Gateway
cd FinalProject/api
mvnw spring-boot:run

# 3. User Service
cd FinalProject/user-service
mvnw spring-boot:run

# 4. Policy Service
cd FinalProject/policy-service.vwithoutkafka
mvnw spring-boot:run

# 5. Claim Service
cd FinalProject/Claim-service-backend
mvnw spring-boot:run

# 6. Payment Service
cd FinalProject/payment-service
mvnw spring-boot:run

# 7. Notification Service
cd FinalProject/notification
mvnw spring-boot:run
```

## 📝 Configuration to Add

Add to each service's `application.yaml`:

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

## 🎯 Workflow

1. Register admin → Get token
2. Create policy (admin)
3. Register user → Get token
4. View policies (user)
5. Create claim (user)
6. Approve claim (admin)
7. Make payment (user)

## 📚 Documentation

- `INTEGRATION-CHECKLIST.md` ⭐ Start here
- `INTEGRATION-COMPLETE.md` - Full API docs
- `INTEGRATION-SUMMARY.md` - Overview
- `QUICK-START.md` - Quick start

## 🔍 Health Checks

- Eureka: http://localhost:8761
- Gateway: http://localhost:8080/actuator/health

## ⚠️ Common Issues

**JWT Error**: Same secret in all services
**Port in use**: Kill process or change port
**DB Error**: Check MySQL running & DB exists
**Service not in Eureka**: Wait 30-60s

---

**Need help?** Check `INTEGRATION-CHECKLIST.md`
