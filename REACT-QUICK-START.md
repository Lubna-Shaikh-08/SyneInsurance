# React Frontend - Quick Start

## 5-Minute Setup Guide

### Prerequisites Check
- [ ] Node.js 16+ installed
- [ ] Backend services running
- [ ] Port 3000 available

### Step 1: Start Backend (2 minutes)
```cmd
start-all-services.bat
```
Wait for all services to start.

### Step 2: Install React App (2 minutes)
```cmd
cd frontend-react
npm install
```

### Step 3: Start React App (1 minute)
```cmd
npm start
```

Browser opens at: **http://localhost:3000**

## Quick Test

### 1. Register (30 seconds)
- Click "Register here"
- Username: `testuser`
- Email: `test@example.com`
- Password: `password123`
- Role: `Customer`
- Click Register

### 2. Login (15 seconds)
- Username: `testuser`
- Password: `password123`
- Click Login

### 3. Create Claim (30 seconds)
- Go to Claims
- Policy ID: `123e4567-e89b-12d3-a456-426614174000`
- Amount: `5000`
- Click Submit
- **Note the Claim ID**

### 4. Approve Claim (1 minute)
- Logout
- Register as Admin
- Login as Admin
- Go to Claims → Change Status
- Enter Claim ID
- Select Approve
- Click Update

### 5. Process Payment (30 seconds)
- Logout
- Login as testuser
- Go to Payments
- Enter Claim ID
- Click Process Payment
- See payment details ✅

## Troubleshooting

### npm install fails?
```cmd
npm cache clean --force
npm install
```

### Port 3000 busy?
```cmd
set PORT=3001
npm start
```

### Can't connect to backend?
```cmd
# Check backend is running
curl http://localhost:8080/actuator/health
```

## URLs

- **React App**: http://localhost:3000
- **API Gateway**: http://localhost:8080
- **Eureka**: http://localhost:8761

## Next Steps

- Read [REACT-FRONTEND-SETUP.md](REACT-FRONTEND-SETUP.md) for details
- Check [frontend-react/README.md](frontend-react/README.md) for features
- See [COMPLETE-REACT-GUIDE.md](COMPLETE-REACT-GUIDE.md) for comprehensive guide

---

**Total Time**: ~5 minutes
**Status**: Ready to use! 🎉
