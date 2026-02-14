import React, { useState, useEffect } from 'react';
import { BrowserRouter as Router, Routes, Route, Navigate } from 'react-router-dom';
import './App.css';
import Login from './components/Auth/Login';
import Register from './components/Auth/Register';
import Dashboard from './components/Dashboard/Dashboard';
import PolicyManagement from './components/Policy/PolicyManagement';
import ClaimManagement from './components/Claim/ClaimManagement';
import PaymentProcessing from './components/Payment/PaymentProcessing';
import Notifications from './components/Notification/Notifications';
import AdminDashboard from './components/Admin/AdminDashboard';

function App() {
  const [isAuthenticated, setIsAuthenticated] = useState(false);
  const [userRole, setUserRole] = useState(null);

  useEffect(() => {
    const token = localStorage.getItem('authToken');
    const role = localStorage.getItem('role');
    if (token) {
      setIsAuthenticated(true);
      setUserRole(role);
    }
  }, []);

  const handleLogin = (role) => {
    setIsAuthenticated(true);
    setUserRole(role);
  };

  const handleLogout = () => {
    localStorage.clear();
    setIsAuthenticated(false);
    setUserRole(null);
  };

  return (
    <Router>
      <div className="App">
        <Routes>
          <Route 
            path="/login" 
            element={!isAuthenticated ? <Login onLogin={handleLogin} /> : <Navigate to="/dashboard" />} 
          />
          <Route 
            path="/register" 
            element={!isAuthenticated ? <Register /> : <Navigate to="/dashboard" />} 
          />
          <Route 
            path="/dashboard" 
            element={isAuthenticated ? <Dashboard userRole={userRole} onLogout={handleLogout} /> : <Navigate to="/login" />} 
          />
          <Route 
            path="/policies" 
            element={isAuthenticated ? <PolicyManagement userRole={userRole} onLogout={handleLogout} /> : <Navigate to="/login" />} 
          />
          <Route 
            path="/claims" 
            element={isAuthenticated ? <ClaimManagement userRole={userRole} onLogout={handleLogout} /> : <Navigate to="/login" />} 
          />
          <Route 
            path="/payments" 
            element={isAuthenticated ? <PaymentProcessing userRole={userRole} onLogout={handleLogout} /> : <Navigate to="/login" />} 
          />
          <Route 
            path="/notifications" 
            element={isAuthenticated ? <Notifications userRole={userRole} onLogout={handleLogout} /> : <Navigate to="/login" />} 
          />
          <Route 
            path="/admin" 
            element={isAuthenticated && userRole === 'ADMIN' ? <AdminDashboard onLogout={handleLogout} /> : <Navigate to="/dashboard" />} 
          />
          <Route path="/" element={<Navigate to={isAuthenticated ? "/dashboard" : "/login"} />} />
        </Routes>
      </div>
    </Router>
  );
}

export default App;
