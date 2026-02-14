# Complete React Frontend Integration Guide

## Overview

This guide covers the complete setup and integration of the React frontend with the Insurance Management System backend.

## What's New

### React Frontend Features
- ✅ Modern React 18 application
- ✅ Component-based architecture
- ✅ React Router for navigation
- ✅ Axios for API calls
- ✅ Role-based routing
- ✅ Protected routes
- ✅ Responsive design
- ✅ Clean UI/UX

### Aligned with SRS Requirements
- ✅ User registration and authentication
- ✅ Policy creation and management
- ✅ Claim submission and processing
- ✅ Payment processing
- ✅ Notification system
- ✅ Admin dashboard
- ✅ Service discovery integration
- ✅ API Gateway routing

## Prerequisites

### 1. Node.js and npm
```cmd
# Download from: https://nodejs.org/
# Verify installation
node --version  # Should be 16+ or 18+
npm --version   # Should be 8+
```

### 2. Backend Services
All backend services must be running:
- Eureka Server (8761)
- User Service (8081)
- Claim Service (8083)
- Payment Service (8085)
- API Gateway (8080)

## Complete Setup Process

### Step 1: Start Backend Services

```cmd
# From project root
start-all-services.bat
```

Wait 2 minutes for all services to start, then verify:
- Eureka: http://localhost:8761
- All 4 services should be UP

### Step 2: Install React Frontend

```cmd
# Navigate to React frontend
cd frontend-react

# Install dependencies
npm install
```

This installs:
- react (18.2.0)
- react-dom (18.2.0)
- react-router-dom (6.20.0)
- axios (1.6.2)
- react-scripts (5.0.1)

### Step 3: Start React Application

```cmd
npm start
```

The application will:
- Compile React code
- Start development server
- Open browser at http://localhost:3000

## Application Structure

### Pages and Routes

| Route | Component | Access | Description |
|-------|-----------|--------|-------------|
| `/login` | Login | Public | User login |
| `/register` | Register | Public | User registration |
| `/dashboard` | Dashboard | Protected | Main dashboard |
| `/policies` | PolicyManagement | Protected | Policy management |
| `/claims` | ClaimManagement | Protected | Claim management |
| `/payments` | PaymentProcessing | Protected (USER) | Payment processing |
| `/notifications` | Notifications | Protected | Notifications |
| `/admin` | AdminDashboard | Protected (ADMIN) | Admin dashboard |

### Component Hierarchy

```
App
├── Router
    ├── Login (Public)
    ├── Register (Public)
    └── Protected Routes
        ├── Dashboard
        │   └── Header
        ├── PolicyManagement
        │   └── Header
        ├── ClaimManagement
        │   └── Header
        ├── PaymentProcessing
        │   └── Header
        ├── Notifications
        │   └── Header
        └── AdminDashboard (ADMIN only)
            └── Header
```

## User Workflows

### Customer Workflow

#### 1. Registration
```
Navigate to /register
→ Fill form (username, email, password, role: USER)
→ Submit
→ Redirect to /login
```

#### 2. Login
```
Navigate to /login
→ Enter credentials
→ Submit
→ Redirect to /dashboard
```

#### 3. Create Claim
```
Navigate to /claims
→ Click "Create Claim" tab
→ Enter Policy ID (UUID)
→ Enter Amount
→ Submit
→ Receive Claim ID
```

#### 4. View Claim Status
```
Navigate to /claims
→ Click "View Claim" tab
→ Enter Claim ID
→ Submit
→ View status (SUBMITTED/APPROVED/REJECTED)
```

#### 5. Process Payment
```
Navigate to /payments
→ Enter approved Claim ID
→ Submit
→ Receive payment order details
```

### Administrator Workflow

#### 1. Login as Admin
```
Register with role: ADMIN
→ Login
→ Access admin features
```

#### 2. Approve/Reject Claim
```
Navigate to /claims
→ Click "Change Status" tab
→ Enter Claim ID
→ Select status (APPROVED/REJECTED)
→ Submit
→ Claim status updated
```

#### 3. Admin Dashboard
```
Navigate to /admin
→ View system overview
→ Access quick actions
→ Monitor operations
```

## API Integration

### Authentication Flow

```javascript
// Login
POST /auth/validate
Headers: Authorization: Basic base64(username:password)
Response: User roles

// Store in localStorage
localStorage.setItem('authToken', 'Basic ...')
localStorage.setItem('username', username)
localStorage.setItem('role', role)
```

### API Service Layer

Located in `src/services/api.js`:

```javascript
// Axios instance with interceptors
const api = axios.create({
  baseURL: 'http://localhost:8080',
  headers: { 'Content-Type': 'application/json' }
});

// Auto-attach auth token
api.interceptors.request.use(config => {
  const token = localStorage.getItem('authToken');
  if (token) config.headers.Authorization = token;
  return config;
});
```

### API Endpoints

#### Auth Service
```javascript
authService.register(userData)
authService.login(username, password)
```

#### Claim Service
```javascript
claimService.createClaim(claimData)
claimService.viewClaim(claimId)
claimService.changeStatus(claimId, status)
claimService.processPayment(claimId)
```

#### Policy Service
```javascript
policyService.createPolicy(policyData)
policyService.getPolicy(policyId)
policyService.getAllPolicies()
```

#### Payment Service
```javascript
paymentService.createPayment(paymentData)
paymentService.verifyPayment(verificationData)
```

## State Management

### Authentication State
- Managed in App.js
- Stored in localStorage
- Checked on app load
- Cleared on logout

### Component State
- Local state with useState
- Form data
- Loading states
- Error/success messages

### Route Protection
```javascript
<Route 
  path="/dashboard" 
  element={
    isAuthenticated ? 
    <Dashboard /> : 
    <Navigate to="/login" />
  } 
/>
```

## Styling

### Global Styles
- `src/index.css` - Base styles
- `src/App.css` - Global app styles

### Component Styles
- Each component has its own CSS file
- Scoped to component
- Consistent naming convention

### Design System
- Primary Color: #667eea
- Secondary Color: #764ba2
- Success: #28a745
- Error: #dc3545
- Warning: #ffc107
- Info: #17a2b8

## Development

### Hot Reload
- Changes auto-reload
- Fast refresh
- Preserves component state

### DevTools
- React DevTools extension
- Browser DevTools
- Network tab for API calls
- Console for errors

### Debugging
```javascript
// Add console logs
console.log('Data:', data);

// Use debugger
debugger;

// Check state in React DevTools
```

## Testing

### Manual Testing Checklist

#### Authentication
- [ ] Can register new user
- [ ] Can login with credentials
- [ ] Invalid credentials show error
- [ ] Token stored in localStorage
- [ ] Can logout
- [ ] Logout clears localStorage

#### Navigation
- [ ] Can navigate between pages
- [ ] Protected routes redirect to login
- [ ] Admin routes only for ADMIN
- [ ] Back button works
- [ ] Direct URL access works

#### Claims
- [ ] Can create claim
- [ ] Can view claim status
- [ ] Admin can change status
- [ ] Status updates correctly
- [ ] Error handling works

#### Payments
- [ ] Can process payment
- [ ] Only approved claims work
- [ ] Payment details displayed
- [ ] Error messages shown

## Production Build

### Create Build
```cmd
npm run build
```

### Build Output
```
build/
├── static/
│   ├── css/
│   ├── js/
│   └── media/
├── index.html
└── asset-manifest.json
```

### Serve Build
```cmd
npm install -g serve
serve -s build -p 3000
```

### Deploy
1. Copy `build/` contents to web server
2. Configure server for SPA routing
3. Update API URL for production
4. Enable HTTPS

## Troubleshooting

### Common Issues

#### 1. npm install fails
```cmd
npm cache clean --force
rm -rf node_modules package-lock.json
npm install
```

#### 2. Port 3000 in use
```cmd
set PORT=3001
npm start
```

#### 3. Cannot connect to backend
- Verify backend running
- Check API_BASE_URL in api.js
- Check CORS settings
- Check network tab

#### 4. Blank page
- Check browser console
- Clear localStorage
- Hard refresh (Ctrl+Shift+R)
- Check authentication

#### 5. Build errors
```cmd
rm -rf node_modules build
npm install
npm run build
```

## Performance Optimization

### Code Splitting
```javascript
// Lazy load components
const Dashboard = React.lazy(() => import('./components/Dashboard'));

// Use Suspense
<Suspense fallback={<Loading />}>
  <Dashboard />
</Suspense>
```

### Memoization
```javascript
// Memo for expensive computations
const memoizedValue = useMemo(() => computeExpensiveValue(a, b), [a, b]);

// Callback for functions
const memoizedCallback = useCallback(() => doSomething(a, b), [a, b]);
```

## Security

### Best Practices
- ✅ No sensitive data in code
- ✅ Auth token in localStorage only
- ✅ HTTPS in production
- ✅ Input validation
- ✅ XSS protection (React default)
- ✅ CSRF protection (backend)

### Environment Variables
```
# .env.development
REACT_APP_API_URL=http://localhost:8080

# .env.production
REACT_APP_API_URL=https://api.production.com
```

## Comparison: React vs Vanilla JS

| Feature | React | Vanilla JS |
|---------|-------|------------|
| Setup | npm install | None |
| Build | Required | None |
| Routing | React Router | Manual |
| State | Hooks | Manual |
| Components | Reusable | Manual |
| Performance | Optimized | Manual |
| Scalability | Excellent | Limited |
| Maintenance | Easy | Harder |
| Learning Curve | Moderate | Low |

## Migration from Vanilla JS

If you were using the vanilla JS frontend:

### What Changed
- ✅ Same functionality
- ✅ Better structure
- ✅ Easier maintenance
- ✅ Better performance
- ✅ Modern tooling

### What Stayed Same
- ✅ Same API endpoints
- ✅ Same authentication
- ✅ Same workflows
- ✅ Same features

## Next Steps

1. ✅ Backend services running
2. ✅ React frontend installed
3. ✅ Application running
4. ✅ Test all features
5. ✅ Deploy to production

## Support

### Documentation
- REACT-FRONTEND-SETUP.md - Setup guide
- frontend-react/README.md - Frontend docs
- TROUBLESHOOTING-GUIDE.md - Common issues

### Resources
- React Docs: https://react.dev/
- React Router: https://reactrouter.com/
- Axios: https://axios-http.com/

---

**Status**: ✅ Complete and Ready

**Frontend**: http://localhost:3000
**Backend**: http://localhost:8080
**Eureka**: http://localhost:8761
