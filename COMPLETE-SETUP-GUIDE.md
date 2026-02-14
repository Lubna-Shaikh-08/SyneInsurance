# Complete Setup Guide - Insurance Claim Management System

## System Overview
Microservices-based insurance claim management system with:
- User Service (Authentication)
- Claim Service (Claim Management)
- Payment Service (Payment Processing)
- Notification Service
- API Gateway
- Eureka Service Discovery
- Frontend Application

## Prerequisites
- Java 17 or higher
- Maven 3.6+
- MySQL 8.0+
- Apache Kafka (optional, for notifications)
- Modern web browser

## Step 1: Database Setup

### Create Databases
```sql
CREATE DATABASE user_service_db;
CREATE DATABASE claimdb;
CREATE DATABASE payment_db;
CREATE DATABASE notification_db;
```

### Update Database Passwords
Update passwords in application.yaml files if needed:
- User Service: `backend/user-service/src/main/resources/application.yaml`
- Claim Service: `backend/Claim-service-backend/src/main/resources/application.yaml`
- Payment Service: `backend/payment-service/src/main/resources/application.yaml`

## Step 2: Start Services (In Order)

### 1. Start Eureka Server
```cmd
cd backend\eureka.v1 1
mvnw.cmd spring-boot:run
```
Wait for: `http://localhost:8761`

### 2. Start User Service
```cmd
cd backend\user-service
mvnw.cmd spring-boot:run
```
Wait for: `http://localhost:8081`

### 3. Start Claim Service
```cmd
cd backend\Claim-service-backend
mvnw.cmd spring-boot:run
```
Wait for: `http://localhost:8083`

### 4. Start Payment Service
```cmd
cd backend\payment-service
mvnw.cmd spring-boot:run
```
Wait for: `http://localhost:8085`

### 5. Start API Gateway
```cmd
cd backend\api
mvnw.cmd spring-boot:run
```
Wait for: `http://localhost:8080`

### 6. (Optional) Start Notification Service
```cmd
cd backend\notification
mvnw.cmd spring-boot:run
```

## Step 3: Verify Services

### Check Eureka Dashboard
Open: `http://localhost:8761`

You should see registered services:
- USER-SERVICE
- CLAIM-SERVICE
- PAYMENT-SERVICE
- API-GATEWAY

### Test User Service
```cmd
curl -X POST http://localhost:8080/auth/register ^
  -H "Content-Type: application/json" ^
  -d "{\"username\":\"testuser\",\"password\":\"password123\",\"email\":\"test@example.com\",\"role\":\"USER\"}"
```

## Step 4: Run Frontend

### Option 1: Direct File Access
1. Navigate to `frontend` folder
2. Double-click `index.html`

### Option 2: Local Server (Recommended)
```cmd
cd frontend
python -m http.server 3000
```
Open: `http://localhost:3000`

## Step 5: Test Complete Flow

### 1. Register User
- Open frontend
- Fill registration form
- Role: USER
- Click Register

### 2. Login
- Enter credentials
- Click Login

### 3. Create Claim
- Enter Policy ID (any UUID, e.g., `123e4567-e89b-12d3-a456-426614174000`)
- Enter Amount (e.g., `5000`)
- Click Submit Claim
- Note the Claim ID returned

### 4. View Claim
- Enter the Claim ID
- Click View Claim
- Status should be "SUBMITTED"

### 5. Approve Claim (Admin)
- Logout and register/login as ADMIN
- Enter Claim ID
- Select "APPROVED"
- Click Update Status

### 6. Process Payment
- Login as USER
- Enter approved Claim ID
- Click Process Payment
- Payment details displayed

## Integration Changes Made

### Claim Service Integration with Payment Service
1. Updated `application.yaml`:
   - Added payment service URL configuration
   
2. Updated `PaymentClient.java`:
   - Changed endpoint from `/payment/doPayment` to `/api/payments/create`
   - Updated base URL to `http://localhost:8085`

## Service Ports
- API Gateway: 8080
- User Service: 8081
- Claim Service: 8083
- Payment Service: 8085
- Eureka Server: 8761
- Notification Service: 8086 (if running)

## Troubleshooting

### Services Won't Start
- Check if ports are available
- Verify MySQL is running
- Check database credentials
- Ensure Java 17+ is installed

### Eureka Registration Issues
- Wait 30 seconds after starting each service
- Check Eureka dashboard
- Verify `eureka.client.service-url.defaultZone` in application.yaml

### Database Connection Errors
- Verify MySQL is running
- Check database exists
- Verify credentials in application.yaml
- Test connection: `mysql -u root -p`

### CORS Errors in Frontend
- Ensure API Gateway is running
- Check browser console for specific errors
- Verify URLs in `frontend/app.js`

### Payment Processing Fails
- Ensure claim status is APPROVED
- Verify Payment Service is running
- Check Razorpay configuration (if using real payments)

## API Testing with cURL

### Register User
```cmd
curl -X POST http://localhost:8080/auth/register ^
  -H "Content-Type: application/json" ^
  -d "{\"username\":\"john\",\"password\":\"pass123\",\"email\":\"john@example.com\",\"role\":\"USER\"}"
```

### Create Claim
```cmd
curl -X POST http://localhost:8080/claims/create ^
  -H "Content-Type: application/json" ^
  -H "Authorization: Basic am9objpwYXNzMTIz" ^
  -d "{\"policyId\":\"123e4567-e89b-12d3-a456-426614174000\",\"amount\":5000}"
```

### View Claim
```cmd
curl -X POST http://localhost:8080/claims/view ^
  -H "Content-Type: application/json" ^
  -H "Authorization: Basic am9objpwYXNzMTIz" ^
  -d "{\"claimId\":\"YOUR_CLAIM_ID\"}"
```

## Notes
- All services use JWT/Basic authentication
- Payment service uses Razorpay (test mode)
- Notification service requires Kafka (optional)
- Frontend uses localStorage for session management
- No duplicate files created - only integration updates made

## Quick Start Script
Create `start-all.bat` in project root:
```batch
@echo off
echo Starting Insurance Claim Management System...

start cmd /k "cd backend\eureka.v1 1 && mvnw.cmd spring-boot:run"
timeout /t 30

start cmd /k "cd backend\user-service && mvnw.cmd spring-boot:run"
timeout /t 20

start cmd /k "cd backend\Claim-service-backend && mvnw.cmd spring-boot:run"
timeout /t 20

start cmd /k "cd backend\payment-service && mvnw.cmd spring-boot:run"
timeout /t 20

start cmd /k "cd backend\api && mvnw.cmd spring-boot:run"

echo All services starting... Check individual windows for status
```

Run: `start-all.bat`
