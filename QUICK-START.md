# Quick Start Guide

## Prerequisites Check
- [ ] Java 17+ installed (`java -version`)
- [ ] Maven installed (`mvn -version`)
- [ ] MySQL running with databases created
- [ ] Ports available: 8080, 8081, 8083, 8085, 8761

## Database Setup (One-time)
```sql
CREATE DATABASE user_service_db;
CREATE DATABASE claimdb;
CREATE DATABASE payment_db;
```

Update passwords in these files if not using default:
- `backend/user-service/src/main/resources/application.yaml`
- `backend/Claim-service-backend/src/main/resources/application.yaml`
- `backend/payment-service/src/main/resources/application.yaml`

## Start System

### Automated (Recommended)
```cmd
start-all-services.bat
```

### Manual
Open 5 separate command prompts:

```cmd
# Terminal 1 - Eureka
cd backend\eureka.v1 1
mvnw.cmd spring-boot:run

# Terminal 2 - User Service (wait 30s after Eureka)
cd backend\user-service
mvnw.cmd spring-boot:run

# Terminal 3 - Claim Service (wait 20s after User)
cd backend\Claim-service-backend
mvnw.cmd spring-boot:run

# Terminal 4 - Payment Service (wait 20s after Claim)
cd backend\payment-service
mvnw.cmd spring-boot:run

# Terminal 5 - API Gateway (wait 20s after Payment)
cd backend\api
mvnw.cmd spring-boot:run
```

## Verify Services
Open: http://localhost:8761 (Eureka Dashboard)

Should show:
- USER-SERVICE
- CLAIM-SERVICE
- PAYMENT-SERVICE
- API-GATEWAY

## Run Frontend
Double-click: `frontend/index.html`

## Test Flow
1. Register user (role: USER)
2. Login
3. Create claim (use any UUID for Policy ID)
4. Note Claim ID
5. Logout, register as ADMIN
6. Login as ADMIN
7. Approve the claim
8. Logout, login as USER
9. Process payment for approved claim

## Integration Summary
- Claim Service now properly integrated with Payment Service
- Payment endpoint: `http://localhost:8085/api/payments/create`
- No changes made to Payment Service or Notification Service
- Frontend communicates through API Gateway (port 8080)

## Troubleshooting
- Services not starting? Check if ports are free
- Database errors? Verify MySQL is running and credentials are correct
- CORS errors? Ensure API Gateway is running
- 404 errors? Wait for all services to fully start (check Eureka)

## Stop Services
Close all command prompt windows or press Ctrl+C in each terminal
