# Insurance Microservices Integration Plan

## Integration Flow

### 1. User Registration & Authentication (User Service)
- Admin registers users
- Users login and receive JWT token
- Token contains user role (ADMIN/USER)

### 2. Policy Management (Policy Service)
- **ADMIN**: Create, update, activate, deactivate policies
- **USER**: View active policies, get policy details

### 3. Claim Management (Claim Service)
- **USER**: Create claim (must have valid policy)
- **USER/ADMIN**: View claim details
- **ADMIN**: Approve/reject claims
- **USER**: Process payment for approved claims

### 4. Payment Processing (Payment Service)
- **USER**: Make payment for approved claims
- Sends notification via Kafka after payment

### 5. Notifications (Notification Service)
- Listens to Kafka topics
- Sends notifications for:
  - Claim status changes
  - Payment confirmations
  - Policy updates

## API Endpoints

### User Service (Port 8081)
```
POST   /api/auth/register          - Register user (Public)
POST   /api/auth/login             - Login (Public)
GET    /api/auth/me                - Get current user (Authenticated)
GET    /api/auth/admin/test        - Admin test (ADMIN only)
```

### Policy Service (Port 8082)
```
# Admin Operations
POST   /api/admin/policies         - Create policy (ADMIN)
PUT    /api/admin/policies/{id}    - Update policy (ADMIN)
DELETE /api/admin/policies/{id}    - Delete policy (ADMIN)
PATCH  /api/admin/policies/{id}/activate   - Activate (ADMIN)
PATCH  /api/admin/policies/{id}/deactivate - Deactivate (ADMIN)

# User Operations
GET    /api/policies               - Get active policies (USER/ADMIN)
GET    /api/policies/{id}          - Get policy details (USER/ADMIN)
```

### Claim Service (Port 8083)
```
POST   /api/claims                 - Create claim (USER)
GET    /api/claims/{id}            - View claim (USER/ADMIN)
PATCH  /api/claims/{id}/status     - Change status (ADMIN)
POST   /api/claims/{id}/payment    - Process payment (USER)
```

### Payment Service (Port 8085)
```
POST   /api/payments               - Make payment (USER)
GET    /api/payments/claim/{claimId} - Get by claim (USER/ADMIN)
```

### Notification Service (Port 8084)
```
GET    /api/notifications          - Get all notifications (USER/ADMIN)
```

## Integration Steps

### Step 1: Add JWT Validation to All Services
- Copy JWT filter and service to each microservice
- Configure security to validate tokens

### Step 2: Add Feign Clients
- Policy Service → User Service (validate user)
- Claim Service → Policy Service (validate policy)
- Claim Service → Payment Service (create payment)

### Step 3: Add Kafka Integration
- Payment Service publishes payment events
- Claim Service publishes claim events
- Notification Service consumes all events

### Step 4: Update Controllers
- Add proper role-based access control
- Add user context from JWT token
- Validate business rules

## Workflow Example

1. **Admin creates policy**
2. **User views policies**
3. **User creates claim**
4. **Admin approves claim**
5. **User makes payment**
6. **Notification sent automatically**

## Security Configuration

All services will:
- Validate JWT tokens
- Extract user information from token
- Enforce role-based access control
- Use same JWT secret across services
