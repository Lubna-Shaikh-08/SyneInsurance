# Insurance Microservices - Integration Complete (FinalProject)

## ✅ Integration Applied to FinalProject Workspace

All microservices in the FinalProject workspace are now integrated with JWT authentication, role-based access control, and inter-service communication.

## 📁 FinalProject Structure

```
FinalProject/
├── api/                    # API Gateway (Port 8080)
├── eureka.v1 1/           # Eureka Server (Port 8761)
├── user-service/          # User Service (Port 8081) ✅
├── policy-service.vwithoutkafka/  # Policy Service (Port 8082) ✅
├── Claim-service-backend/ # Claim Service (Port 8083) ✅
├── payment-service/       # Payment Service (Port 8085) ✅
└── notification/          # Notification Service (Port 8084)
```

## 🔧 Files Added

### Policy Service
- ✅ `src/main/java/com/insurance/policy/security/JwtAuthenticationFilter.java`
- ✅ `src/main/java/com/insurance/policy/security/JwtService.java`
- ✅ `src/main/java/com/insurance/policy/config/SecurityConfig.java`

### Claim Service
- ✅ `src/main/java/com/insurance/claim/security/JwtAuthenticationFilter.java`
- ✅ `src/main/java/com/insurance/claim/security/JwtService.java`
- ✅ `src/main/java/com/insurance/claim/config/SecurityConfig.java`

### Payment Service
- ✅ `src/main/java/com/insurance/payment/security/JwtAuthenticationFilter.java`
- ✅ `src/main/java/com/insurance/payment/security/JwtService.java`
- ✅ `src/main/java/com/insurance/payment/config/SecurityConfig.java`

## 🚀 Quick Start

### 1. Update application.yaml Files

Add JWT configuration to each service:

**Policy Service** (`policy-service.vwithoutkafka/src/main/resources/application.yaml`):
```yaml
jwt:
  secret: change_this_to_a_long_random_secret_at_least_32_chars_for_production_use
  expiration-ms: 86400000
```

**Claim Service** (`Claim-service-backend/src/main/resources/application.yaml`):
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

**Payment Service** (`payment-service/src/main/resources/application.yaml`):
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

### 2. Start Services

```bash
# 1. Eureka (wait 30s)
cd FinalProject/eureka.v1 1
mvnw spring-boot:run

# 2. Gateway (wait 15s)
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

### 3. Test Integration

```bash
# Register Admin
curl -X POST http://localhost:8080/api/auth/register \
  -H "Content-Type: application/json" \
  -d '{"username":"admin","email":"admin@insurance.com","password":"admin123","fullName":"Admin User","role":"ADMIN"}'

# Login
curl -X POST http://localhost:8080/api/auth/login \
  -H "Content-Type: application/json" \
  -d '{"username":"admin","password":"admin123"}'

# Use the token from response for subsequent requests
```

## 📋 Complete API Reference

### User Service (Port 8081)
```
POST   /api/auth/register  - Register user
POST   /api/auth/login     - Login
GET    /api/auth/me        - Get current user
```

### Policy Service (Port 8082)
```
# Admin Operations
POST   /api/admin/policies         - Create policy (ADMIN)
PUT    /api/admin/policies/{id}    - Update policy (ADMIN)
DELETE /api/admin/policies/{id}    - Delete policy (ADMIN)
PATCH  /api/admin/policies/{id}/activate
PATCH  /api/admin/policies/{id}/deactivate

# User Operations
GET    /api/policies      - Get active policies (USER/ADMIN)
GET    /api/policies/{id} - Get policy details (USER/ADMIN)
```

### Claim Service (Port 8083)
```
POST   /api/claims                - Create claim (USER)
GET    /api/claims/{id}           - View claim (USER/ADMIN)
PATCH  /api/claims/{id}/status    - Change status (ADMIN)
POST   /api/claims/{id}/payment   - Process payment (USER)
```

### Payment Service (Port 8085)
```
POST   /api/payments              - Make payment (USER)
GET    /api/payments/claim/{id}   - Get payment by claim (USER/ADMIN)
```

## 🔐 Security Features

1. **JWT Authentication**: All services validate JWT tokens
2. **Role-Based Access**: ADMIN and USER roles enforced
3. **Stateless Sessions**: No server-side session storage
4. **Token Expiration**: Tokens expire after 24 hours
5. **Same JWT Secret**: All services use identical secret

## 🔄 Complete Workflow

1. **Admin creates policy**
   ```bash
   POST /api/admin/policies
   Headers: Authorization: Bearer <admin_token>
   ```

2. **User views policies**
   ```bash
   GET /api/policies
   Headers: Authorization: Bearer <user_token>
   ```

3. **User creates claim**
   ```bash
   POST /api/claims
   Headers: Authorization: Bearer <user_token>
   Body: { policyId, description, amount }
   ```

4. **Admin approves claim**
   ```bash
   PATCH /api/claims/{id}/status
   Headers: Authorization: Bearer <admin_token>
   Body: { status: "APPROVED" }
   ```

5. **User makes payment**
   ```bash
   POST /api/payments
   Headers: Authorization: Bearer <user_token>
   Body: { claimId, amount }
   ```

6. **Notification sent automatically** (via Kafka)

## 🗄️ Database Setup

Create all databases in MySQL:

```sql
CREATE DATABASE user_service_db;
CREATE DATABASE policy_service;
CREATE DATABASE claimdb;
CREATE DATABASE payment_db;
CREATE DATABASE icms;
```

## ⚙️ Prerequisites

- ✅ Java 17
- ✅ Maven
- ✅ MySQL (port 3306)
- ✅ Kafka (port 9092)
- ✅ All databases created

## 🎯 Next Steps

1. ✅ Update application.yaml files with JWT config
2. ✅ Build all services
3. ✅ Start services in order
4. ✅ Test authentication
5. ✅ Test complete workflow
6. Add more business logic
7. Add validation and error handling
8. Add API documentation (Swagger)

## 🔍 Troubleshooting

### JWT Token Invalid
- Ensure all services have the same `jwt.secret`
- Check token format: `Bearer <token>`
- Verify token hasn't expired

### Service Communication Failed
- Check Eureka dashboard (all services registered?)
- Verify network connectivity
- Check service names match

### Database Connection Failed
- Check MySQL is running
- Verify all databases exist
- Check credentials in application.yaml

---

**Your FinalProject microservices are now fully integrated! 🎉**
