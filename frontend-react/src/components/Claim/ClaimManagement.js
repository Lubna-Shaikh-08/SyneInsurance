import React, { useState } from 'react';
import Header from '../Layout/Header';
import { claimService } from '../../services/api';
import './ClaimManagement.css';

function ClaimManagement({ userRole, onLogout }) {
  const username = localStorage.getItem('username');
  const [activeTab, setActiveTab] = useState('create');
  
  // Create Claim State
  const [claimData, setClaimData] = useState({
    policyId: '',
    amount: '',
  });
  
  // View Claim State
  const [viewClaimId, setViewClaimId] = useState('');
  const [claimDetails, setClaimDetails] = useState(null);
  
  // Change Status State (Admin)
  const [statusClaimId, setStatusClaimId] = useState('');
  const [newStatus, setNewStatus] = useState('APPROVED');
  
  const [message, setMessage] = useState({ type: '', text: '' });
  const [loading, setLoading] = useState(false);

  const showMessage = (type, text) => {
    setMessage({ type, text });
    setTimeout(() => setMessage({ type: '', text: '' }), 4000);
  };

  const handleCreateClaim = async (e) => {
    e.preventDefault();
    setLoading(true);
    
    try {
      const response = await claimService.createClaim({
        policyId: claimData.policyId,
        amount: parseFloat(claimData.amount),
      });
      showMessage('success', `Claim created successfully! Claim ID: ${response.data.claimId}`);
      setClaimData({ policyId: '', amount: '' });
    } catch (error) {
      showMessage('error', error.response?.data || 'Failed to create claim');
    } finally {
      setLoading(false);
    }
  };

  const handleViewClaim = async (e) => {
    e.preventDefault();
    setLoading(true);
    
    try {
      const response = await claimService.viewClaim(viewClaimId);
      setClaimDetails(response.data);
      showMessage('success', 'Claim details retrieved');
    } catch (error) {
      showMessage('error', 'Claim not found');
      setClaimDetails(null);
    } finally {
      setLoading(false);
    }
  };

  const handleChangeStatus = async (e) => {
    e.preventDefault();
    setLoading(true);
    
    try {
      const response = await claimService.changeStatus(statusClaimId, newStatus);
      showMessage('success', `Claim status updated to ${response.data.status}`);
      setStatusClaimId('');
    } catch (error) {
      showMessage('error', 'Failed to update claim status');
    } finally {
      setLoading(false);
    }
  };

  return (
    <div>
      <Header username={username} userRole={userRole} onLogout={onLogout} />
      
      <div className="container">
        <h1 className="page-title">Claim Management</h1>
        
        {message.text && (
          <div className={`alert alert-${message.type}`}>
            {message.text}
          </div>
        )}

        <div className="tabs">
          <button
            className={`tab ${activeTab === 'create' ? 'active' : ''}`}
            onClick={() => setActiveTab('create')}
          >
            Create Claim
          </button>
          <button
            className={`tab ${activeTab === 'view' ? 'active' : ''}`}
            onClick={() => setActiveTab('view')}
          >
            View Claim
          </button>
          {userRole === 'ADMIN' && (
            <button
              className={`tab ${activeTab === 'status' ? 'active' : ''}`}
              onClick={() => setActiveTab('status')}
            >
              Change Status
            </button>
          )}
        </div>

        {activeTab === 'create' && (
          <div className="card">
            <h2>Create New Claim</h2>
            <form onSubmit={handleCreateClaim}>
              <div className="form-group">
                <label>Policy ID (UUID)</label>
                <input
                  type="text"
                  value={claimData.policyId}
                  onChange={(e) => setClaimData({ ...claimData, policyId: e.target.value })}
                  placeholder="e.g., 123e4567-e89b-12d3-a456-426614174000"
                  required
                />
              </div>
              
              <div className="form-group">
                <label>Claim Amount</label>
                <input
                  type="number"
                  step="0.01"
                  value={claimData.amount}
                  onChange={(e) => setClaimData({ ...claimData, amount: e.target.value })}
                  placeholder="Enter claim amount"
                  required
                />
              </div>
              
              <button type="submit" className="btn btn-primary" disabled={loading}>
                {loading ? 'Submitting...' : 'Submit Claim'}
              </button>
            </form>
          </div>
        )}

        {activeTab === 'view' && (
          <div className="card">
            <h2>View Claim Status</h2>
            <form onSubmit={handleViewClaim}>
              <div className="form-group">
                <label>Claim ID (UUID)</label>
                <input
                  type="text"
                  value={viewClaimId}
                  onChange={(e) => setViewClaimId(e.target.value)}
                  placeholder="Enter claim ID"
                  required
                />
              </div>
              
              <button type="submit" className="btn btn-primary" disabled={loading}>
                {loading ? 'Loading...' : 'View Claim'}
              </button>
            </form>
            
            {claimDetails && (
              <div className="claim-details">
                <h3>Claim Details</h3>
                <div className="detail-row">
                  <span className="label">Claim ID:</span>
                  <span className="value">{claimDetails.claimId}</span>
                </div>
                <div className="detail-row">
                  <span className="label">Status:</span>
                  <span className={`badge badge-${claimDetails.status.toLowerCase()}`}>
                    {claimDetails.status}
                  </span>
                </div>
              </div>
            )}
          </div>
        )}

        {activeTab === 'status' && userRole === 'ADMIN' && (
          <div className="card">
            <h2>Change Claim Status (Admin)</h2>
            <form onSubmit={handleChangeStatus}>
              <div className="form-group">
                <label>Claim ID (UUID)</label>
                <input
                  type="text"
                  value={statusClaimId}
                  onChange={(e) => setStatusClaimId(e.target.value)}
                  placeholder="Enter claim ID"
                  required
                />
              </div>
              
              <div className="form-group">
                <label>New Status</label>
                <select value={newStatus} onChange={(e) => setNewStatus(e.target.value)}>
                  <option value="APPROVED">Approve</option>
                  <option value="REJECTED">Reject</option>
                </select>
              </div>
              
              <button type="submit" className="btn btn-success" disabled={loading}>
                {loading ? 'Updating...' : 'Update Status'}
              </button>
            </form>
          </div>
        )}
      </div>
    </div>
  );
}

export default ClaimManagement;
