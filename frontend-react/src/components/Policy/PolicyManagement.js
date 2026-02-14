import React, { useState } from 'react';
import Header from '../Layout/Header';
import './PolicyManagement.css';

function PolicyManagement({ userRole, onLogout }) {
  const username = localStorage.getItem('username');
  const [message, setMessage] = useState({ type: '', text: '' });

  const showMessage = (type, text) => {
    setMessage({ type, text });
    setTimeout(() => setMessage({ type: '', text: '' }), 4000);
  };

  return (
    <div>
      <Header username={username} userRole={userRole} onLogout={onLogout} />
      
      <div className="container">
        <h1 className="page-title">Policy Management</h1>
        
        {message.text && (
          <div className={`alert alert-${message.type}`}>
            {message.text}
          </div>
        )}

        <div className="card">
          <h2>Insurance Policies</h2>
          <p className="info-text">
            Policy management features allow you to create, view, update, and manage insurance policies.
          </p>
          
          <div className="policy-info">
            <h3>Available Policy Types</h3>
            <div className="policy-grid">
              <div className="policy-card">
                <h4>Health Insurance</h4>
                <p>Comprehensive health coverage for individuals and families</p>
              </div>
              <div className="policy-card">
                <h4>Life Insurance</h4>
                <p>Financial protection for your loved ones</p>
              </div>
              <div className="policy-card">
                <h4>Vehicle Insurance</h4>
                <p>Coverage for cars, bikes, and other vehicles</p>
              </div>
              <div className="policy-card">
                <h4>Home Insurance</h4>
                <p>Protection for your property and belongings</p>
              </div>
            </div>
          </div>

          <div className="note-box">
            <h4>Note:</h4>
            <p>Policy service integration is available. Use valid Policy IDs when creating claims.</p>
            <p>Example Policy ID format: <code>123e4567-e89b-12d3-a456-426614174000</code></p>
          </div>
        </div>
      </div>
    </div>
  );
}

export default PolicyManagement;
