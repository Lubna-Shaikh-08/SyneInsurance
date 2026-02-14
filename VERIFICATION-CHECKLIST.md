# Verification Checklist

Use this checklist to verify the system is working correctly.

## ✅ Pre-Start Verification

### Prerequisites
- [ ] Java 17+ installed (`java -version`)
- [ ] Maven 3.6+ installed (`mvn -version`)
- [ ] MySQL 8.0+ running
- [ ] Ports available: 8080, 8081, 8083, 8085, 8761

### Database Setup
- [ ] Database `user_service_db` created
- [ ] Database `claimdb` created
- [ ] Database `payment_db` created
- [ ] MySQL credentials updated in application.yaml files (if needed)

## ✅ Service Startup Verification

### Start Services
- [ ] Run `start-all-services.bat`
- [ ] Wait 2 minutes for all services to start

### Verify Each Service

#### Eureka Server (Port 8761)
- [ ] Open http://localhost:8761
- [ ] Dashboard loads successfully
- [ ] Shows "Instances currently registered with Eureka"

#### User Service (Port 8081)
- [ ] Listed in Eureka as "USER-SERVICE"
- [ ] Status: UP
- [ ] Terminal shows "Started UserServiceApplication"

#### Claim Service (Port 8083)
- [ ] Listed in Eureka as "CLAIM-SERVICE"
- [ ] Status: UP
- [ ] Terminal shows "Started ClaimServiceApplication"

#### Payment Service (Port 8085)
- [ ] Listed in Eureka as "PAYMENT-SERVICE"
- [ ] Status: UP
- [ ] Terminal shows "Started PaymentServiceApplication"

#### API Gateway (Port 8080)
- [ ] Listed in Eureka as "API-GATEWAY"
- [ ] Status: UP
- [ ] Terminal shows "Started ApiGatewayApplication"

## ✅ Frontend Verification

### Open Frontend
- [ ] Navigate to `frontend` folder
- [ ] Double-click `index.html`
- [ ] Page loads in browser
- [ ] See "Insurance Claim Management" header
- [ ] See Login and Register forms

## ✅ Functional Testing

### Test 1: User Registration
- [ ] Fill in registration form:
  - Username: `testuser`
  - Password: `password123`
  - Email: `test@example.com`
  - Role: `USER`
- [ ] Click "Register"
- [ ] See success message
- [ ] Form clears

### Test 2: User Login
- [ ] Enter username: `testuser`
- [ ] Enter password: `password123`
- [ ] Click "Login"
- [ ] See success message
- [ ] Auth section disappears
- [ ] App section appears
- [ ] See username in header
- [ ] See "Logout" button

### Test 3: Create Claim
- [ ] In "Create New Claim" section
- [ ] Enter Policy ID: `123e4567-e89b-12d3-a456-426614174000`
- [ ] Enter Amount: `5000`
- [ ] Click "Submit Claim"
- [ ] See success message with Claim ID
- [ ] **Write down the Claim ID**: ___________________________

### Test 4: View Claim
- [ ] In "View Claim Status" section
- [ ] Enter the Claim ID from Test 3
- [ ] Click "View Claim"
- [ ] See claim details displayed
- [ ] Status shows: "SUBMITTED"

### Test 5: Admin Registration
- [ ] Click "Logout"
- [ ] Fill in registration form:
  - Username: `admin`
  - Password: `admin123`
  - Email: `admin@example.com`
  - Role: `ADMIN`
- [ ] Click "Register"
- [ ] See success message

### Test 6: Admin Login
- [ ] Enter username: `admin`
- [ ] Enter password: `admin123`
- [ ] Click "Login"
- [ ] See success message
- [ ] See "Change Claim Status (Admin)" section

### Test 7: Approve Claim
- [ ] In "Change Claim Status (Admin)" section
- [ ] Enter the Claim ID from Test 3
- [ ] Select: "Approve"
- [ ] Click "Update Status"
- [ ] See success message
- [ ] Status updated to "APPROVED"

### Test 8: Process Payment
- [ ] Click "Logout"
- [ ] Login as `testuser` / `password123`
- [ ] In "Process Payment" section
- [ ] Enter the approved Claim ID
- [ ] Click "Process Payment"
- [ ] See payment details:
  - [ ] Order ID displayed
  - [ ] Amount displayed
  - [ ] Currency displayed
  - [ ] Razorpay Key displayed
- [ ] See success message

## ✅ Integration Verification

### Claim Service → Payment Service
- [ ] Payment processing completed successfully
- [ ] No errors in Claim Service terminal
- [ ] No errors in Payment Service terminal
- [ ] Payment order created in payment_db

### Database Verification
- [ ] Check user_service_db has users
  ```sql
  USE user_service_db;
  SELECT * FROM users;
  ```
- [ ] Check claimdb has claims
  ```sql
  USE claimdb;
  SELECT * FROM claims;
  ```
- [ ] Check payment_db has payments
  ```sql
  USE payment_db;
  SELECT * FROM payments;
  ```

## ✅ Error Handling Verification

### Test Invalid Claim ID
- [ ] Try to view non-existent claim
- [ ] See error message
- [ ] Application doesn't crash

### Test Unapproved Payment
- [ ] Create new claim (status: SUBMITTED)
- [ ] Try to process payment
- [ ] See error: "Claim must be APPROVED"

### Test Invalid Login
- [ ] Try to login with wrong password
- [ ] See error message
- [ ] Can try again

## ✅ Code Verification

### Backend Changes
- [ ] File exists: `backend/Claim-service-backend/src/main/resources/application.yaml`
- [ ] Contains: `payment-url: http://localhost:8085`
- [ ] File exists: `backend/Claim-service-backend/src/main/java/com/insurance/claim/client/PaymentClient.java`
- [ ] Uses endpoint: `/api/payments/create`
- [ ] File exists: `backend/Claim-service-backend/src/main/java/com/insurance/claim/dto/CreatePaymentRequestDTO.java`
- [ ] File exists: `backend/Claim-service-backend/src/main/java/com/insurance/claim/dto/CreatePaymentResponseDTO.java`

### Payment Service Unchanged
- [ ] No modifications in `backend/payment-service/src/main/java/`
- [ ] No modifications in `backend/payment-service/src/main/resources/`

### Notification Service Unchanged
- [ ] No modifications in `backend/notification/`

### Frontend Files
- [ ] File exists: `frontend/index.html`
- [ ] File exists: `frontend/styles.css`
- [ ] File exists: `frontend/app.js`
- [ ] File exists: `frontend/README.md`

## ✅ Documentation Verification

### Documentation Files
- [ ] File exists: `README.md`
- [ ] File exists: `COMPLETE-SETUP-GUIDE.md`
- [ ] File exists: `QUICK-START.md`
- [ ] File exists: `EXECUTION-STEPS.md`
- [ ] File exists: `INTEGRATION-SUMMARY.md`
- [ ] File exists: `PROJECT-SUMMARY.md`
- [ ] File exists: `QUICK-REFERENCE-CARD.md`
- [ ] File exists: `ARCHITECTURE-DIAGRAM.txt`
- [ ] File exists: `VERIFICATION-CHECKLIST.md`

### Automation
- [ ] File exists: `start-all-services.bat`
- [ ] Script runs without errors
- [ ] All services start in correct order

## ✅ No Duplicates Verification

### Check for Duplicates
- [ ] No duplicate files in backend folders
- [ ] No duplicate DTOs
- [ ] No duplicate controllers
- [ ] No duplicate services
- [ ] Empty folders remain empty:
  - [ ] `backend/Insurancebackendpayment/` is empty
  - [ ] `backend/insunoti/` is empty

## ✅ Final Verification

### System Health
- [ ] All 5 services running
- [ ] All services registered in Eureka
- [ ] No errors in any terminal
- [ ] Frontend accessible
- [ ] Complete test flow works

### Integration Success
- [ ] Claim service calls payment service
- [ ] Payment order created successfully
- [ ] Response returned to frontend
- [ ] Data saved in databases

### Documentation Complete
- [ ] All documentation files present
- [ ] Instructions are clear
- [ ] Troubleshooting guide available
- [ ] Architecture documented

## 📊 Verification Results

**Date**: _______________

**Verified By**: _______________

**Overall Status**: 
- [ ] ✅ All checks passed - System ready to use
- [ ] ⚠️ Some issues found - See notes below
- [ ] ❌ Major issues - Review setup

**Notes**:
_____________________________________________________________________________
_____________________________________________________________________________
_____________________________________________________________________________

## 🎉 Success!

If all checkboxes are marked, your system is:
- ✅ Properly configured
- ✅ Fully functional
- ✅ Ready for use
- ✅ Properly documented

**Next Steps**:
1. Save this checklist for reference
2. Share with team members
3. Start using the system
4. Refer to documentation as needed

---

**Congratulations!** Your Insurance Claim Management System is complete and verified.
