@echo off
echo ========================================
echo Insurance Claim Management System
echo Starting All Services...
echo ========================================
echo.

echo [1/5] Starting Eureka Server (Port 8761)...
start "Eureka Server" cmd /k "cd backend\eureka.v1 1 && mvnw.cmd spring-boot:run"
echo Waiting 30 seconds for Eureka to start...
timeout /t 30 /nobreak

echo.
echo [2/5] Starting User Service (Port 8081)...
start "User Service" cmd /k "cd backend\user-service && mvnw.cmd spring-boot:run"
echo Waiting 20 seconds...
timeout /t 20 /nobreak

echo.
echo [3/5] Starting Claim Service (Port 8083)...
start "Claim Service" cmd /k "cd backend\Claim-service-backend && mvnw.cmd spring-boot:run"
echo Waiting 20 seconds...
timeout /t 20 /nobreak

echo.
echo [4/5] Starting Payment Service (Port 8085)...
start "Payment Service" cmd /k "cd backend\payment-service && mvnw.cmd spring-boot:run"
echo Waiting 20 seconds...
timeout /t 20 /nobreak

echo.
echo [5/5] Starting API Gateway (Port 8080)...
start "API Gateway" cmd /k "cd backend\api && mvnw.cmd spring-boot:run"

echo.
echo ========================================
echo All services are starting!
echo ========================================
echo.
echo Check individual windows for startup status
echo.
echo Service URLs:
echo - Eureka Dashboard: http://localhost:8761
echo - API Gateway: http://localhost:8080
echo - User Service: http://localhost:8081
echo - Claim Service: http://localhost:8083
echo - Payment Service: http://localhost:8085
echo.
echo Frontend: Open frontend\index.html in your browser
echo.
pause
