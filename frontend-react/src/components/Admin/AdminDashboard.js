import React from 'react';
import { Link } from 'react-router-dom';
import Header from '../Layout/Header';
import './AdminDashboard.css';

function AdminDashboard({ onLogout }) {
  const username = localStorage.getItem('username');

  return (
    <div>
      <Header username={username} userRole="ADMIN" onLogout={onLogout} />
      
      <div className="container">
        <h1 className="page-title">Administrator Dashboard</h1>

        <div className="admin-grid">
          <div className="stat-card">
            <div className="stat-icon">📊</div>
            <div className="stat-content">
              <h3>System Overview</h3>
              <p>Monitor all system activities</p>
            </div>
          </div>

          <div className="stat-card">
            <div className="stat-icon">👥</div>
            <div className="stat-content">
              <h3>User Management</h3>
              <p>Manage user accounts and roles</p>
            </div>
          </div>

          <div className="stat-card">
            <div className="stat-icon">📋</div>
            <div className="stat-content">
              <h3>Policy Management</h3>
              <p>Create and manage policies</p>
            </div>
          </div>

          <div className="stat-card">
            <div className="stat-icon">📝</div>
            <div className="stat-content">
              <h3>Claim Processing</h3>
              <p>Review and process claims</p>
            </div>
          </div>
        </div>

        <div className="card">
          <h2>Quick Actions</h2>
          <div className="action-grid">
            <Link to="/claims" className="action-button">
              <span className="action-icon">📝</span>
              <span>Process Claims</span>
            </Link>
            <Link to="/policies" className="action-button">
              <span className="action-icon">📋</span>
              <span>Manage Policies</span>
            </Link>
            <Link to="/notifications" className="action-button">
              <span className="action-icon">🔔</span>
              <span>View Notifications</span>
            </Link>
          </div>
        </div>

        <div className="card">
          <h2>Administrator Functions</h2>
          <ul className="admin-functions">
            <li>✓ Approve or reject insurance claims</li>
            <li>✓ Manage insurance policies</li>
            <li>✓ Oversee system operations</li>
            <li>✓ Monitor user activities</li>
            <li>✓ Process payments</li>
            <li>✓ Send notifications to users</li>
          </ul>
        </div>
      </div>
    </div>
  );
}

export default AdminDashboard;
