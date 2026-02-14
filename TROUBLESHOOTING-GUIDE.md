# Troubleshooting Guide

Common issues and their solutions.

## 🔴 Services Won't Start

### Issue: Port Already in Use

**Symptoms:**
- Error: "Port 8080 is already in use"
- Service fails to start

**Solution:**
```cmd
# Find process using the port
netstat -ano | findstr :8080

# Kill the process (replace PID with actual process ID)
taskkill /PID <PID> /F
```

**Repeat for all ports:** 8080, 8081, 8083, 8085, 8761

### Issue: Maven Build Fails

**Symptoms:**
- Compilation errors
- Dependency download fails

**Solution:**
```cmd
# Clean and rebuild
cd backend\[service-name]
mvnw.cmd clean install

# If still fails, delete .m2 cache
rmdir /s /q %USERPROFILE%\.m2\repository
mvnw.cmd clean install
```

### Issue: Java Version Mismatch

**Symptoms:**
- "Unsupported class file major version"
- "Java version not supported"

**Solution:**
```cmd
# Check Java version
java -version

# Should be Java 17 or higher
# If not, install Java 17+ and set JAVA_HOME
```

## 🔴 Database Issues

### Issue: Cannot Connect to MySQL

**Symptoms:**
- "Communications link failure"
- "Access denied for user"

**Solution:**
```cmd
# Check if MySQL is running
net start MySQL80

# Test connection
mysql -u root -p

# If password wrong, reset it
# Or update application.yaml files with correct password
```

### Issue: Database Doesn't Exist

**Symptoms:**
- "Unknown database"
- Service fails to start

**Solution:**
```sql
# Connect to MySQL
mysql -u root -p

# Create databases
CREATE DATABASE user_service_db;
CREATE DATABASE claimdb;
CREATE DATABASE payment_db;

# Verify
SHOW DATABASES;
```

### Issue: Table Creation Fails

**Symptoms:**
- "Table doesn't exist"
- JPA errors

**Solution:**
- Check `ddl-auto: update` in application.yaml
- Ensure database user has CREATE privileges
- Manually create tables if needed

## 🔴 Eureka Issues

### Issue: Services Not Registering

**Symptoms:**
- Eureka dashboard shows no services
- Services running but not visible

**Solution:**
1. **Wait longer** - Registration takes 30-60 seconds
2. **Check Eureka URL** in application.yaml:
   ```yaml
   eureka:
     client:
       service-url:
         defaultZone: http://localhost:8761/eureka
   ```
3. **Restart services** in order:
   - Eureka first
   - Wait 30 seconds
   - Start other services

### Issue: Service Shows as DOWN

**Symptoms:**
- Service listed but status is DOWN
- Red status in Eureka

**Solution:**
- Check service logs for errors
- Verify health endpoint: `http://localhost:[port]/actuator/health`
- Restart the service

## 🔴 Frontend Issues

### Issue: CORS Errors

**Symptoms:**
- "Access-Control-Allow-Origin" error
- API calls fail in browser console

**Solution:**
1. **Ensure API Gateway is running** on port 8080
2. **Check CORS configuration** in backend services
3. **Use local server** instead of file://
   ```cmd
   cd frontend
   python -m http.server 3000
   ```

### Issue: 404 Not Found

**Symptoms:**
- API calls return 404
- Endpoints not found

**Solution:**
1. **Verify all services are running**
2. **Check Eureka dashboard** - all services UP
3. **Wait for registration** - services need time to register
4. **Check endpoint URLs** in app.js match backend

### Issue: Authentication Fails

**Symptoms:**
- Login returns error
- "Invalid credentials"

**Solution:**
1. **Verify user exists** in database:
   ```sql
   USE user_service_db;
   SELECT * FROM users WHERE username = 'testuser';
   ```
2. **Check User Service is running** on port 8081
3. **Try registering again** if user doesn't exist
4. **Clear browser cache** and LocalStorage

### Issue: Payment Processing Fails

**Symptoms:**
- "Payment failed" error
- No payment details returned

**Solution:**
1. **Verify claim is APPROVED**:
   ```sql
   USE claimdb;
   SELECT * FROM claims WHERE claim_id = 'YOUR_CLAIM_ID';
   ```
2. **Check Payment Service is running** on port 8085
3. **Verify in Eureka** - PAYMENT-SERVICE is UP
4. **Check Claim Service logs** for Feign client errors
5. **Verify payment URL** in Claim Service application.yaml

## 🔴 Integration Issues

### Issue: Claim Service Can't Call Payment Service

**Symptoms:**
- "Connection refused"
- "Service unavailable"

**Solution:**
1. **Check Payment Service is running**:
   ```cmd
   netstat -ano | findstr :8085
   ```
2. **Verify Feign client configuration**:
   - Check `PaymentClient.java`
   - URL should be: `http://localhost:8085`
3. **Check application.yaml**:
   ```yaml
   application:
     config:
       payment-url: http://localhost:8085
   ```
4. **Check Eureka** - both services registered

### Issue: Wrong DTO Format

**Symptoms:**
- "Cannot deserialize"
- "Missing field" errors

**Solution:**
- Verify DTOs match:
  - `CreatePaymentRequestDTO` in Claim Service
  - `CreatePaymentRequest` in Payment Service
- Check field names and types match
- Ensure Lombok annotations present

## 🔴 Build Issues

### Issue: Compilation Errors

**Symptoms:**
- "Cannot find symbol"
- "Package does not exist"

**Solution:**
```cmd
# Clean and rebuild
mvnw.cmd clean compile

# Update dependencies
mvnw.cmd dependency:resolve

# Reimport in IDE
# File → Invalidate Caches / Restart (IntelliJ)
# Project → Clean (Eclipse)
```

### Issue: Lombok Not Working

**Symptoms:**
- "Cannot find symbol" for getters/setters
- Lombok annotations not processed

**Solution:**
1. **Enable annotation processing** in IDE
2. **Install Lombok plugin** for your IDE
3. **Rebuild project**:
   ```cmd
   mvnw.cmd clean install
   ```

## 🔴 Runtime Issues

### Issue: Out of Memory

**Symptoms:**
- "OutOfMemoryError"
- Services crash

**Solution:**
```cmd
# Increase heap size
set MAVEN_OPTS=-Xmx1024m
mvnw.cmd spring-boot:run
```

### Issue: Slow Performance

**Symptoms:**
- Services take long to respond
- Timeouts

**Solution:**
1. **Check database connections** - not too many
2. **Verify MySQL performance**
3. **Check system resources** - CPU, RAM
4. **Reduce logging** - set to WARN or ERROR

## 🔴 Data Issues

### Issue: Claim Not Found

**Symptoms:**
- "Claim not found" error
- Valid claim ID doesn't work

**Solution:**
```sql
# Check if claim exists
USE claimdb;
SELECT * FROM claims;

# Verify UUID format
# Should be: xxxxxxxx-xxxx-xxxx-xxxx-xxxxxxxxxxxx
```

### Issue: Payment Not Created

**Symptoms:**
- Payment processing succeeds but no record

**Solution:**
```sql
# Check payment database
USE payment_db;
SELECT * FROM payments;

# Check Payment Service logs
# Look for Razorpay API errors
```

## 🔴 Configuration Issues

### Issue: Wrong Database Password

**Symptoms:**
- "Access denied"
- Authentication fails

**Solution:**
Update password in all application.yaml files:
- `backend/user-service/src/main/resources/application.yaml`
- `backend/Claim-service-backend/src/main/resources/application.yaml`
- `backend/payment-service/src/main/resources/application.yaml`

### Issue: Wrong Port Configuration

**Symptoms:**
- Services can't communicate
- Connection refused

**Solution:**
Verify ports in application.yaml:
- User Service: 8081
- Claim Service: 8083
- Payment Service: 8085
- API Gateway: 8080
- Eureka: 8761

## 🔴 Browser Issues

### Issue: LocalStorage Not Working

**Symptoms:**
- Can't stay logged in
- Auth token not saved

**Solution:**
1. **Enable cookies and storage** in browser
2. **Clear browser data**
3. **Try different browser**
4. **Check browser console** for errors

### Issue: UI Not Updating

**Symptoms:**
- Old data shown
- Changes not reflected

**Solution:**
1. **Hard refresh**: Ctrl+F5
2. **Clear cache**: Ctrl+Shift+Delete
3. **Check browser console** for JavaScript errors

## 📋 Diagnostic Commands

### Check Service Status
```cmd
# Check if service is running
netstat -ano | findstr :8080

# Check Java processes
tasklist | findstr java

# Check MySQL
net start | findstr MySQL
```

### Check Logs
```cmd
# Service logs are in terminal windows
# Look for ERROR or WARN messages

# Check Spring Boot logs
# Usually in: target/logs/ or logs/
```

### Test Endpoints
```cmd
# Test API Gateway
curl http://localhost:8080/actuator/health

# Test User Service
curl http://localhost:8081/actuator/health

# Test Claim Service
curl http://localhost:8083/actuator/health

# Test Payment Service
curl http://localhost:8085/actuator/health
```

## 🆘 Still Having Issues?

### Checklist
1. [ ] All prerequisites installed
2. [ ] Databases created
3. [ ] Correct passwords in config
4. [ ] Ports available
5. [ ] Services started in order
6. [ ] Waited for registration
7. [ ] Checked Eureka dashboard
8. [ ] Reviewed service logs

### Clean Restart
```cmd
# Stop all services (close terminals)

# Clean all projects
cd backend\user-service
mvnw.cmd clean

cd ..\Claim-service-backend
mvnw.cmd clean

cd ..\payment-service
mvnw.cmd clean

cd ..\api
mvnw.cmd clean

cd ..\eureka.v1 1
mvnw.cmd clean

# Restart MySQL
net stop MySQL80
net start MySQL80

# Start services again
cd ..\..\..
start-all-services.bat
```

### Get Help
1. **Check documentation** - Read EXECUTION-STEPS.md
2. **Review logs** - Look for specific error messages
3. **Verify setup** - Use VERIFICATION-CHECKLIST.md
4. **Check architecture** - Review ARCHITECTURE-DIAGRAM.txt

## 💡 Tips

- **Start services in order** - Eureka first, then others
- **Wait between starts** - Services need time to register
- **Check Eureka dashboard** - Verify all services UP
- **Read error messages** - They usually tell you what's wrong
- **Check one thing at a time** - Isolate the problem
- **Use diagnostic commands** - Verify each component

---

**Remember**: Most issues are configuration or timing related. Be patient and systematic in troubleshooting.
