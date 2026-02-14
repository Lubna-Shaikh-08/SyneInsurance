import React from 'react';
import Header from '../Layout/Header';
import './Notifications.css';

function Notifications({ userRole, onLogout }) {
  const username = localStorage.getItem('username');

  return (
    <div>
      <Header username={username} userRole={userRole} onLogout={onLogout} />
      
      <div className="container">
        <h1 className="page-title">Notifications</h1>

        <div className="card">
          <h2>System Notifications</h2>
          <p className="info-text">
            Notifications about your claims, policies, and system updates will appear here.
          </p>
          
          <div className="notification-list">
            <div className="notification-item info">
              <div className="notification-icon">ℹ️</div>
              <div className="notification-content">
                <h4>Welcome to Insurance Management System</h4>
                <p>Your account has been successfully created. You can now manage policies and submit claims.</p>
                <span className="notification-time">Just now</span>
              </div>
            </div>
            
            <div className="empty-state">
              <h3>No new notifications</h3>
              <p>You're all caught up! Notifications will appear here when there are updates.</p>
            </div>
          </div>
        </div>

        <div className="card">
          <h3>Notification Settings</h3>
          <p>Notifications are sent for:</p>
          <ul className="settings-list">
            <li>✓ Claim submission confirmation</li>
            <li>✓ Claim status changes</li>
            <li>✓ Payment processing updates</li>
            <li>✓ Policy updates</li>
            <li>✓ System announcements</li>
          </ul>
        </div>
      </div>
    </div>
  );
}

export default Notifications;
