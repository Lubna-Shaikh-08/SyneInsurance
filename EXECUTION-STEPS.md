# Execution Steps - Insurance Claim Management System

## Step-by-Step Execution Guide

### Prerequisites Verification

1. **Check Java Installation**
   ```cmd
   java -version
   ```
   Should show Java 17 or higher

2. **Check Maven Installation**
   ```cmd
   mvn -version
   ```
   Should show Maven 3.6+

3. **Check MySQL**
   ```cmd
   mysql -u root -p
   ```
   Enter password and verify connection

### Database Setup

1. **Create Databases**
   ```sql
   CREATE DATABASE user_service_db;
   CREATE DATABASE claimdb;
   CREATE DATABASE payment_db;
   ```

2. **Verify Databases**
   ```sql
   SHOW DATABASES;
   ```

3. **Update Passwords (if needed)**
   - Edit `backend/user-service/src/main/resources/application.yaml`
   - Edit `backend/Claim-service-backend/src/main/resources/application.yaml`
   - Edit `backend/payment-service/src/main/resources/application.yaml`
   
   Change `password: root` or `password: mydream@dubai123` to your MySQL password

### Start Backend Services

#### Option 1: Automated (Recommended)

1. **Double-click** `start-all-services.bat`
2. **Wait** for all services to start (about 2 minutes)
3. **Verify** in Eureka: http://localhost:8761

#### Option 2: Manual

**Terminal 1 - Eureka Server**
```cmd
cd backend\eureka.v1 1
mvnw.cmd spring-boot:run
```
Wait until you see: "Started Eureka..."

**Terminal 2 - User Service** (wait 30 seconds after Eureka)
```cmd
cd backend\user-service
mvnw.cmd spring-boot:run
```
Wait until you see: "Started UserServiceApplication..."

**Terminal 3 - Claim Service** (wait 20 seconds after User Service)
```cmd
cd backend\Claim-service-backend
mvnw.cmd spring-boot:run
```
Wait until you see: "Started ClaimServiceApplication..."

**Terminal 4 - Payment Service** (wait 20 seconds after Claim Service)
```cmd
cd backend\payment-service
mvnw.cmd spring-boot:run
```
Wait until you see: "Started PaymentServiceApplication..."

**Terminal 5 - API Gateway** (wait 20 seconds after Payment Service)
```cmd
cd backend\api
mvnw.cmd spring-boot:run
```
Wait until you see: "Started ApiGatewayApplication..."

### Verify Services Running

1. **Open Eureka Dashboard**
   - URL: http://localhost:8761
   - Should show 4 services registered:
     - USER-SERVICE
     - CLAIM-SERVICE
     - PAYMENT-SERVICE
     - API-GATEWAY

2. **Test API Gateway**
   ```cmd
   curl http://localhost:8080/actuator/health
   ```

### Start Frontend

1. **Navigate to frontend folder**
   ```cmd
   cd frontend
   ```

2. **Open in browser**
   - Double-click `index.html`, OR
   - Right-click → Open with → Chrome/Firefox/Edge

3. **Alternative: Use local server**
   ```cmd
   python -m http.server 3000
   ```
   Then open: http://localhost:3000

### Test Complete Flow

#### 1. Register User
- Open frontend in browser
- Fill in registration form:
  - Username: `testuser`
  - Password: `password123`
  - Email: `test@example.com`
  - Role: `USER`
- Click "Register"
- Should see success message

#### 2. Login as User
- Username: `testuser`
- Password: `password123`
- Click "Login"
- Should see main application interface

#### 3. Create Claim
- In "Create New Claim" section:
  - Policy ID: `123e4567-e89b-12d3-a456-426614174000` (any UUID)
  - Amount: `5000`
- Click "Submit Claim"
- **IMPORTANT: Note the Claim ID returned** (e.g., `a1b2c3d4-e5f6-7890-abcd-ef1234567890`)

#### 4. View Claim Status
- In "View Claim Status" section:
  - Enter the Claim ID from step 3
- Click "View Claim"
- Should show status: "SUBMITTED"

#### 5. Logout
- Click "Logout" button in header

#### 6. Register Admin
- Fill in registration form:
  - Username: `admin`
  - Password: `admin123`
  - Email: `admin@example.com`
  - Role: `ADMIN`
- Click "Register"

#### 7. Login as Admin
- Username: `admin`
- Password: `admin123`
- Click "Login"
- Should see admin section

#### 8. Approve Claim
- In "Change Claim Status (Admin)" section:
  - Enter the Claim ID from step 3
  - Select: "Approve"
- Click "Update Status"
- Should see success message

#### 9. Logout and Login as User
- Click "Logout"
- Login again as `testuser` / `password123`

#### 10. Process Payment
- In "Process Payment" section:
  - Enter the approved Claim ID
- Click "Process Payment"
- Should see payment order details:
  - Order ID
  - Amount
  - Currency
  - Razorpay Key

### Verify Integration

The payment processing proves the integration works:
- Claim Service successfully calls Payment Service
- Payment Service creates Razorpay order
- Response is returned through the chain

### Testing with cURL (Alternative)

#### Register User
```cmd
curl -X POST http://localhost:8080/auth/register ^
  -H "Content-Type: application/json" ^
  -d "{\"username\":\"john\",\"password\":\"pass123\",\"email\":\"john@example.com\",\"role\":\"USER\"}"
```

#### Create Claim
```cmd
curl -X POST http://localhost:8080/claims/create ^
  -H "Content-Type: application/json" ^
  -H "Authorization: Basic am9objpwYXNzMTIz" ^
  -d "{\"policyId\":\"123e4567-e89b-12d3-a456-426614174000\",\"amount\":5000}"
```

#### View Claim
```cmd
curl -X POST http://localhost:8080/claims/view ^
  -H "Content-Type: application/json" ^
  -H "Authorization: Basic am9objpwYXNzMTIz" ^
  -d "{\"claimId\":\"YOUR_CLAIM_ID_HERE\"}"
```

### Troubleshooting

#### Services Won't Start

**Port Already in Use**
```cmd
netstat -ano | findstr :8080
taskkill /PID <PID> /F
```

**Maven Build Fails**
```cmd
cd backend\[service-name]
mvnw.cmd clean install
```

#### Database Connection Error

**Check MySQL Running**
```cmd
net start MySQL80
```

**Test Connection**
```cmd
mysql -u root -p -e "SHOW DATABASES;"
```

**Verify Credentials**
- Check application.yaml files
- Ensure password matches MySQL root password

#### Services Not Registering with Eureka

**Wait Longer**
- Services take 30-60 seconds to register
- Refresh Eureka dashboard

**Check Logs**
- Look for errors in service terminal windows
- Check for "Registered with Eureka" message

#### Frontend Not Working

**CORS Errors**
- Ensure API Gateway is running
- Check browser console for specific errors

**API Calls Failing**
- Verify all services are running
- Check Eureka dashboard
- Test API Gateway: http://localhost:8080/actuator/health

**Authentication Fails**
- Ensure user is registered
- Check credentials are correct
- Verify User Service is running

#### Payment Processing Fails

**Claim Not Approved**
- Verify claim status is "APPROVED"
- Use admin account to approve claim first

**Payment Service Not Running**
- Check if payment service is running on port 8085
- Verify in Eureka dashboard

**Integration Error**
- Check claim service logs for Feign client errors
- Verify payment service URL in claim service application.yaml

### Stop Services

**Close All Windows**
- Close each command prompt window, OR
- Press `Ctrl+C` in each terminal

**Verify Ports Released**
```cmd
netstat -ano | findstr :8080
netstat -ano | findstr :8081
netstat -ano | findstr :8083
netstat -ano | findstr :8085
netstat -ano | findstr :8761
```

### Clean Restart

If you need to restart everything:

1. **Stop all services**
2. **Clean build**
   ```cmd
   cd backend\[service-name]
   mvnw.cmd clean
   ```
3. **Restart MySQL** (if needed)
4. **Start services again**

## Success Indicators

✅ Eureka shows all 4 services
✅ Can register and login users
✅ Can create claims
✅ Can view claim status
✅ Admin can approve/reject claims
✅ Can process payment for approved claims
✅ Payment returns order details

## Summary

You now have:
- ✅ Claim Service integrated with Payment Service
- ✅ Working frontend application
- ✅ Complete documentation
- ✅ Automated startup script
- ✅ No changes to Payment or Notification services
- ✅ No duplicate files

The system is ready to use!
