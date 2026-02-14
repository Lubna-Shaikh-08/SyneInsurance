# Insurance Management System - React Frontend

## Overview
Modern React-based frontend for the Insurance Management System with complete functionality for policy management, claim processing, and payment integration.

## Features

### User Features (Customer)
- User registration and authentication
- View and manage insurance policies
- Submit insurance claims
- Track claim status
- Process payments for approved claims
- Receive notifications

### Admin Features (Administrator)
- Admin dashboard with system overview
- Approve or reject claims
- Manage policies
- Oversee system operations
- Process payments
- Send notifications

## Technology Stack

- **React 18.2.0** - UI library
- **React Router DOM 6.20.0** - Routing
- **Axios 1.6.2** - HTTP client
- **React Scripts 5.0.1** - Build tools

## Prerequisites

- Node.js 14+ and npm
- Backend services running (User, Claim, Payment, API Gateway, Eureka)
- MySQL databases configured

## Installation

### 1. Install Dependencies
```cmd
cd frontend-react
npm install
```

### 2. Configure API Endpoint
The application is configured to connect to the API Gateway at `http://localhost:8080`.

If your backend is running on a different port, update `src/services/api.js`:
```javascript
const API_BASE_URL = 'http://localhost:YOUR_PORT';
```

## Running the Application

### Development Mode
```cmd
npm start
```

The application will open at `http://localhost:3000`

### Production Build
```cmd
npm run build
```

This creates an optimized production build in the `build` folder.

## Project Structure

```
frontend-react/
├── public/
│   └── index.html              # HTML template
├── src/
│   ├── components/
│   │   ├── Admin/              # Admin dashboard
│   │   │   ├── AdminDashboard.js
│   │   │   └── AdminDashboard.css
│   │   ├── Auth/               # Authentication
│   │   │   ├── Login.js
│   │   │   ├── Register.js
│   │   │   └── Auth.css
│   │   ├── Claim/              # Claim management
│   │   │   ├── ClaimManagement.js
│   │   │   └── ClaimManagement.css
│   │   ├── Dashboard/          # Main dashboard
│   │   │   ├── Dashboard.js
│   │   │   └── Dashboard.css
│   │   ├── Layout/             # Layout components
│   │   │   ├── Header.js
│   │   │   └── Header.css
│   │   ├── Notification/       # Notifications
│   │   │   ├── Notifications.js
│   │   │   └── Notifications.css
│   │   ├── Payment/            # Payment processing
│   │   │   ├── PaymentProcessing.js
│   │   │   └── PaymentProcessing.css
│   │   └── Policy/             # Policy management
│   │       ├── PolicyManagement.js
│   │       └── PolicyManagement.css
│   ├── services/
│   │   └── api.js              # API service layer
│   ├── App.js                  # Main app component
│   ├── App.css                 # Global styles
│   ├── index.js                # Entry point
│   └── index.css               # Base styles
├── package.json                # Dependencies
└── README.md                   # This file
```

## Usage Guide

### 1. Register New User
- Navigate to Register page
- Fill in username, email, password
- Select role (Customer or Administrator)
- Click Register
- Redirected to Login page

### 2. Login
- Enter username and password
- Click Login
- Redirected to Dashboard

### 3. Customer Workflow

#### Create Claim
1. Navigate to Claims page
2. Click "Create Claim" tab
3. Enter Policy ID (UUID format)
4. Enter claim amount
5. Click "Submit Claim"
6. Note the Claim ID returned

#### View Claim Status
1. Navigate to Claims page
2. Click "View Claim" tab
3. Enter Claim ID
4. Click "View Claim"
5. Status displayed

#### Process Payment
1. Navigate to Payments page
2. Enter approved Claim ID
3. Click "Process Payment"
4. Payment order details displayed

### 4. Administrator Workflow

#### Approve/Reject Claim
1. Navigate to Claims page
2. Click "Change Status" tab
3. Enter Claim ID
4. Select status (Approve/Reject)
5. Click "Update Status"

## API Integration

The frontend communicates with the backend through the API Gateway at `http://localhost:8080`.

### Endpoints Used

#### Authentication
- `POST /auth/register` - Register user
- `GET /auth/validate` - Validate credentials

#### Claims
- `POST /claims/create` - Create claim
- `POST /claims/view` - View claim
- `POST /claims/change-status` - Update status (Admin)
- `POST /claims/process-payment/{claimId}` - Process payment

#### Policies
- `POST /policies/create` - Create policy
- `GET /policies/{policyId}` - Get policy
- `GET /policies/all` - Get all policies

#### Payments
- `POST /api/payments/create` - Create payment
- `POST /api/payments/verify` - Verify payment

## Authentication

The application uses Basic Authentication:
- Credentials are base64 encoded
- Token stored in localStorage
- Token sent in Authorization header for all API requests
- Automatic logout on token expiration

## Routing

Protected routes require authentication:
- `/login` - Login page (public)
- `/register` - Registration page (public)
- `/dashboard` - Main dashboard (protected)
- `/policies` - Policy management (protected)
- `/claims` - Claim management (protected)
- `/payments` - Payment processing (protected, USER only)
- `/notifications` - Notifications (protected)
- `/admin` - Admin dashboard (protected, ADMIN only)

## State Management

- Local component state using React hooks
- Authentication state in App component
- User data stored in localStorage
- No external state management library needed

## Styling

- CSS Modules for component-specific styles
- Global styles in App.css and index.css
- Responsive design with CSS Grid and Flexbox
- Modern gradient backgrounds
- Consistent color scheme

## Error Handling

- API errors caught and displayed to user
- Form validation
- Loading states during API calls
- User-friendly error messages
- Automatic message dismissal

## Browser Support

- Chrome (latest)
- Firefox (latest)
- Safari (latest)
- Edge (latest)

## Development

### Available Scripts

- `npm start` - Start development server
- `npm run build` - Create production build
- `npm test` - Run tests
- `npm run eject` - Eject from Create React App

### Adding New Features

1. Create component in appropriate folder
2. Add route in App.js if needed
3. Create API service in services/api.js
4. Add styling in component CSS file

## Troubleshooting

### Port 3000 Already in Use
```cmd
# Windows
netstat -ano | findstr :3000
taskkill /PID <PID> /F

# Or use different port
set PORT=3001 && npm start
```

### API Connection Issues
- Verify backend services are running
- Check API_BASE_URL in src/services/api.js
- Ensure CORS is enabled on backend
- Check browser console for errors

### Build Errors
```cmd
# Clear cache and reinstall
rm -rf node_modules package-lock.json
npm install
```

### Authentication Issues
- Clear localStorage: `localStorage.clear()`
- Check credentials are correct
- Verify User Service is running
- Check network tab for API responses

## Production Deployment

### Build for Production
```cmd
npm run build
```

### Serve Production Build
```cmd
# Using serve package
npm install -g serve
serve -s build -p 3000
```

### Environment Variables
Create `.env` file for production:
```
REACT_APP_API_URL=http://your-api-gateway-url
```

Update api.js to use environment variable:
```javascript
const API_BASE_URL = process.env.REACT_APP_API_URL || 'http://localhost:8080';
```

## Testing

### Manual Testing Checklist
- [ ] User registration works
- [ ] User login works
- [ ] Dashboard loads correctly
- [ ] Can create claims
- [ ] Can view claim status
- [ ] Admin can approve/reject claims
- [ ] Can process payments
- [ ] Notifications display
- [ ] Logout works
- [ ] Protected routes redirect to login

## Performance

- Code splitting with React.lazy (can be added)
- Optimized production build
- Minimal dependencies
- Efficient re-renders with React hooks

## Security

- No sensitive data in localStorage except auth token
- HTTPS recommended for production
- Input validation on forms
- XSS protection through React
- CSRF protection through backend

## Future Enhancements

- Real-time notifications with WebSocket
- File upload for claim documents
- Advanced search and filtering
- Data visualization with charts
- Export reports to PDF
- Multi-language support
- Dark mode theme

## Support

For issues:
1. Check browser console for errors
2. Verify backend services are running
3. Check API Gateway is accessible
4. Review network tab in DevTools
5. Clear cache and localStorage

## License

Part of Insurance Management System project.
