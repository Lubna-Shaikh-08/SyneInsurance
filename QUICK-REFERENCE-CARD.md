# Quick Reference Card

## 🚀 Start System
```cmd
start-all-services.bat
```
Wait 2 minutes, then open `frontend/index.html`

## 🔗 Service URLs
- Frontend: `frontend/index.html`
- API Gateway: http://localhost:8080
- Eureka Dashboard: http://localhost:8761

## 📝 Test Flow
1. Register USER → Login
2. Create Claim (note Claim ID)
3. Logout → Register ADMIN → Login
4. Approve Claim
5. Logout → Login as USER
6. Process Payment

## 🗄️ Database Setup
```sql
CREATE DATABASE user_service_db;
CREATE DATABASE claimdb;
CREATE DATABASE payment_db;
```

## 🔧 Troubleshooting

### Services won't start?
- Check ports: 8080, 8081, 8083, 8085, 8761
- Verify MySQL is running
- Check database passwords in application.yaml

### Frontend not working?
- Ensure API Gateway is running (port 8080)
- Check browser console for errors
- Verify all services in Eureka dashboard

### Payment fails?
- Claim must be APPROVED first
- Verify Payment Service is running (port 8085)
- Check claim service logs

## 📂 Key Files

### Modified (Backend)
- `backend/Claim-service-backend/src/main/resources/application.yaml`
- `backend/Claim-service-backend/src/main/java/com/insurance/claim/client/PaymentClient.java`
- `backend/Claim-service-backend/src/main/java/com/insurance/claim/service/ClaimService.java`
- `backend/Claim-service-backend/src/main/java/com/insurance/claim/controller/ClaimController.java`

### Created (Frontend)
- `frontend/index.html`
- `frontend/styles.css`
- `frontend/app.js`

### Documentation
- `COMPLETE-SETUP-GUIDE.md` - Full setup
- `QUICK-START.md` - Quick start
- `EXECUTION-STEPS.md` - Step-by-step
- `INTEGRATION-SUMMARY.md` - Technical details
- `PROJECT-SUMMARY.md` - Overview

## ✅ What Changed
- Claim Service: Integrated with Payment Service
- Frontend: Complete application created
- Documentation: Comprehensive guides added

## ❌ What Didn't Change
- Payment Service: Untouched
- Notification Service: Untouched
- Other services: No modifications

## 🎯 Success Indicators
- ✅ Eureka shows 4 services
- ✅ Can register/login users
- ✅ Can create and view claims
- ✅ Admin can approve claims
- ✅ Can process payments
- ✅ Payment returns order details

## 📞 Need Help?
Read: `EXECUTION-STEPS.md` for detailed troubleshooting
