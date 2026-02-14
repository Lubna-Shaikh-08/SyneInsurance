import React from 'react';
import { Link } from 'react-router-dom';
import Header from '../Layout/Header';
import './Dashboard.css';

function Dashboard({ userRole, onLogout }) {
  const username = localStorage.getItem('username');

  return (
    <div className="dashboard-container">
      <Header username={username} userRole={userRole} onLogout={onLogout} />
      
      <div className="container">
        <div className="welcome-section">
          <h1>Welcome to Insurance Management System</h1>
          <p>Manage your insurance policies, claims, and payments efficiently</p>
        </div>

        <div className="dashboard-grid">
          {userRole === 'ADMIN' ? (
            <>
              <Link to="/admin" className="dashboard-card admin-card">
                <div className="card-icon">👨‍💼</div>
                <h3>Admin Dashboard</h3>
                <p>Manage claims, policies, and users</p>
              </Link>
              
              <Link to="/policies" className="dashboard-card">
                <div className="card-icon">📋</div>
                <h3>Policy Management</h3>
                <p>Create and manage insurance policies</p>
              </Link>
              
              <Link to="/claims" className="dashboard-card">
                <div className="card-icon">📝</div>
                <h3>Claim Processing</h3>
                <p>Review and process customer claims</p>
              </Link>
              
              <Link to="/notifications" className="dashboard-card">
                <div className="card-icon">🔔</div>
                <h3>Notifications</h3>
                <p>View system notifications</p>
              </Link>
            </>
          ) : (
            <>
              <Link to="/policies" className="dashboard-card">
                <div className="card-icon">📋</div>
                <h3>My Policies</h3>
                <p>View and manage your insurance policies</p>
              </Link>
              
              <Link to="/claims" className="dashboard-card">
                <div className="card-icon">📝</div>
                <h3>Submit Claim</h3>
                <p>File a new insurance claim</p>
              </Link>
              
              <Link to="/payments" className="dashboard-card">
                <div className="card-icon">💳</div>
                <h3>Payments</h3>
                <p>Process claim payments</p>
              </Link>
              
              <Link to="/notifications" className="dashboard-card">
                <div className="card-icon">🔔</div>
                <h3>Notifications</h3>
                <p>View your notifications</p>
              </Link>
            </>
          )}
        </div>

        <div className="info-section">
          <div className="card">
            <h3>System Features</h3>
            <ul className="feature-list">
              <li>✓ User Registration and Authentication</li>
              <li>✓ Policy Creation and Management</li>
              <li>✓ Claim Submission and Processing</li>
              <li>✓ Payment Processing Integration</li>
              <li>✓ Real-time Notifications</li>
              <li>✓ Role-based Access Control</li>
            </ul>
          </div>
        </div>
      </div>
    </div>
  );
}

export default Dashboard;
