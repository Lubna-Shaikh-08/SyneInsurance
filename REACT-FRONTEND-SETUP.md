# React Frontend Setup Guide

## Complete Setup Instructions for Insurance Management System

### Prerequisites

1. **Node.js and npm**
   - Download from: https://nodejs.org/
   - Recommended: Node.js 16+ or 18+
   - Verify installation:
     ```cmd
     node --version
     npm --version
     ```

2. **Backend Services Running**
   - All backend services must be running
   - API Gateway on port 8080
   - See backend setup guide for details

### Step-by-Step Setup

#### Step 1: Navigate to React Frontend Directory
```cmd
cd frontend-react
```

#### Step 2: Install Dependencies
```cmd
npm install
```

This will install:
- React 18.2.0
- React Router DOM 6.20.0
- Axios 1.6.2
- React Scripts 5.0.1

**Wait for installation to complete** (may take 2-5 minutes)

#### Step 3: Verify Backend is Running

Before starting the frontend, ensure backend services are running:

1. **Start Backend Services** (if not already running):
   ```cmd
   cd ..
   start-all-services.bat
   ```

2. **Verify Services in Eureka**:
   - Open: http://localhost:8761
   - Check all services are UP:
     - USER-SERVICE
     - CLAIM-SERVICE
     - PAYMENT-SERVICE
     - API-GATEWAY

3. **Test API Gateway**:
   ```cmd
   curl http://localhost:8080/actuator/health
   ```

#### Step 4: Start React Development Server
```cmd
cd frontend-react
npm start
```

The application will:
- Compile the React application
- Open automatically in your default browser
- Run on: http://localhost:3000

**Note**: If port 3000 is busy, React will ask to use another port.

### Complete System Startup Sequence

#### Option 1: Automated (Recommended)

**Terminal 1 - Backend Services**:
```cmd
start-all-services.bat
```
Wait 2 minutes for all services to start

**Terminal 2 - React Frontend**:
```cmd
cd frontend-react
npm start
```

#### Option 2: Manual

**Terminal 1 - Eureka**:
```cmd
cd backend\eureka.v1 1
mvnw.cmd spring-boot:run
```

**Terminal 2 - User Service** (wait 30s):
```cmd
cd backend\user-service
mvnw.cmd spring-boot:run
```

**Terminal 3 - Claim Service** (wait 20s):
```cmd
cd backend\Claim-service-backend
mvnw.cmd spring-boot:run
```

**Terminal 4 - Payment Service** (wait 20s):
```cmd
cd backend\payment-service
mvnw.cmd spring-boot:run
```

**Terminal 5 - API Gateway** (wait 20s):
```cmd
cd backend\api
mvnw.cmd spring-boot:run
```

**Terminal 6 - React Frontend** (wait 20s):
```cmd
cd frontend-react
npm start
```

### Verification

#### 1. Check Backend Services
- Eureka Dashboard: http://localhost:8761
- Should show 4 services registered

#### 2. Check Frontend
- React App: http://localhost:3000
- Should see Login/Register page
- No errors in browser console

#### 3. Test Complete Flow

**Register User**:
1. Click "Register here"
2. Fill form:
   - Username: testuser
   - Email: test@example.com
   - Password: password123
   - Role: Customer
3. Click Register
4. Should redirect to Login

**Login**:
1. Enter credentials
2. Click Login
3. Should see Dashboard

**Create Claim**:
1. Navigate to Claims
2. Enter Policy ID: `123e4567-e89b-12d3-a456-426614174000`
3. Enter Amount: 5000
4. Click Submit
5. Note Claim ID

**Approve Claim (Admin)**:
1. Logout
2. Register as Admin
3. Login
4. Go to Claims → Change Status
5. Enter Claim ID
6. Select Approve
7. Click Update

**Process Payment**:
1. Logout
2. Login as testuser
3. Go to Payments
4. Enter approved Claim ID
5. Click Process Payment
6. See payment details

### Troubleshooting

#### Issue: npm install fails

**Solution 1 - Clear cache**:
```cmd
npm cache clean --force
npm install
```

**Solution 2 - Delete and reinstall**:
```cmd
rmdir /s /q node_modules
del package-lock.json
npm install
```

**Solution 3 - Use different registry**:
```cmd
npm install --registry=https://registry.npmjs.org/
```

#### Issue: Port 3000 already in use

**Solution 1 - Kill process**:
```cmd
netstat -ano | findstr :3000
taskkill /PID <PID> /F
```

**Solution 2 - Use different port**:
```cmd
set PORT=3001
npm start
```

#### Issue: Cannot connect to backend

**Symptoms**:
- Login fails
- API errors in console
- "Network Error" messages

**Solutions**:
1. **Verify backend is running**:
   ```cmd
   curl http://localhost:8080/actuator/health
   ```

2. **Check Eureka dashboard**:
   - Open http://localhost:8761
   - Verify all services are UP

3. **Check API Gateway logs**:
   - Look for errors in API Gateway terminal

4. **Verify API URL**:
   - Open `frontend-react/src/services/api.js`
   - Ensure: `const API_BASE_URL = 'http://localhost:8080';`

5. **Check CORS**:
   - Backend must allow CORS from http://localhost:3000
   - Check browser console for CORS errors

#### Issue: Blank page after login

**Solutions**:
1. **Check browser console** for errors
2. **Clear localStorage**:
   ```javascript
   localStorage.clear()
   ```
3. **Hard refresh**: Ctrl + Shift + R
4. **Check authentication**:
   - Open DevTools → Application → Local Storage
   - Verify authToken exists

#### Issue: Build errors

**Solution**:
```cmd
# Clean install
rmdir /s /q node_modules
rmdir /s /q build
del package-lock.json
npm install
npm start
```

#### Issue: Slow performance

**Solutions**:
1. **Close unused applications**
2. **Increase Node memory**:
   ```cmd
   set NODE_OPTIONS=--max_old_space_size=4096
   npm start
   ```
3. **Disable source maps** (production):
   ```cmd
   set GENERATE_SOURCEMAP=false
   npm run build
   ```

### Development Tips

#### Hot Reload
- Changes to code automatically reload
- No need to restart server
- Check terminal for compilation errors

#### Browser DevTools
- F12 to open DevTools
- Console tab for errors
- Network tab for API calls
- Application tab for localStorage

#### API Testing
- Use Network tab to see API requests
- Check request/response data
- Verify authentication headers

### Production Build

#### Create Production Build
```cmd
npm run build
```

This creates optimized files in `build/` folder.

#### Serve Production Build
```cmd
# Install serve globally
npm install -g serve

# Serve the build
serve -s build -p 3000
```

#### Deploy to Web Server
1. Copy `build/` folder contents to web server
2. Configure web server to serve index.html for all routes
3. Update API_BASE_URL to production backend URL

### Environment Configuration

#### Development (.env.development)
```
REACT_APP_API_URL=http://localhost:8080
```

#### Production (.env.production)
```
REACT_APP_API_URL=https://your-production-api.com
```

Update `src/services/api.js`:
```javascript
const API_BASE_URL = process.env.REACT_APP_API_URL || 'http://localhost:8080';
```

### File Structure Overview

```
frontend-react/
├── node_modules/          # Dependencies (auto-generated)
├── public/
│   └── index.html         # HTML template
├── src/
│   ├── components/        # React components
│   ├── services/          # API services
│   ├── App.js             # Main app
│   ├── App.css            # Global styles
│   ├── index.js           # Entry point
│   └── index.css          # Base styles
├── package.json           # Dependencies & scripts
├── package-lock.json      # Locked versions
└── README.md              # Documentation
```

### Quick Commands Reference

```cmd
# Install dependencies
npm install

# Start development server
npm start

# Create production build
npm run build

# Run tests
npm test

# Clear cache
npm cache clean --force

# Update dependencies
npm update

# Check for outdated packages
npm outdated
```

### System Requirements

- **RAM**: Minimum 4GB, Recommended 8GB+
- **Disk Space**: 500MB for node_modules
- **CPU**: Any modern processor
- **OS**: Windows 10+, macOS, Linux

### Browser Requirements

- Chrome 90+
- Firefox 88+
- Safari 14+
- Edge 90+

### Network Requirements

- Backend API accessible at http://localhost:8080
- Internet connection for npm install
- No proxy issues

### Success Indicators

✅ npm install completes without errors
✅ npm start opens browser automatically
✅ No errors in browser console
✅ Can see Login/Register page
✅ Can register new user
✅ Can login successfully
✅ Dashboard loads correctly
✅ Can navigate between pages
✅ Can create claims
✅ Can process payments

### Next Steps

1. ✅ Backend services running
2. ✅ React frontend running
3. ✅ Can access http://localhost:3000
4. ✅ Can register and login
5. ✅ Test complete workflow
6. ✅ Verify all features work

### Support

**Common Issues**:
- Check REACT-FRONTEND-SETUP.md (this file)
- Check frontend-react/README.md
- Check browser console
- Check backend logs

**Still Having Issues?**:
1. Verify Node.js version (16+)
2. Verify backend is running
3. Clear npm cache
4. Delete node_modules and reinstall
5. Check firewall settings
6. Try different browser

---

**Status**: Ready for Development

**Frontend URL**: http://localhost:3000
**Backend URL**: http://localhost:8080
**Eureka URL**: http://localhost:8761
