import React, { useState } from 'react';
import Header from '../Layout/Header';
import { claimService } from '../../services/api';
import './PaymentProcessing.css';

function PaymentProcessing({ userRole, onLogout }) {
  const username = localStorage.getItem('username');
  const [claimId, setClaimId] = useState('');
  const [paymentResult, setPaymentResult] = useState(null);
  const [message, setMessage] = useState({ type: '', text: '' });
  const [loading, setLoading] = useState(false);

  const showMessage = (type, text) => {
    setMessage({ type, text });
    setTimeout(() => setMessage({ type: '', text: '' }), 4000);
  };

  const handleProcessPayment = async (e) => {
    e.preventDefault();
    setLoading(true);
    setPaymentResult(null);
    
    try {
      const response = await claimService.processPayment(claimId);
      setPaymentResult(response.data);
      showMessage('success', 'Payment order created successfully!');
    } catch (error) {
      showMessage('error', error.response?.data || 'Payment processing failed');
    } finally {
      setLoading(false);
    }
  };

  return (
    <div>
      <Header username={username} userRole={userRole} onLogout={onLogout} />
      
      <div className="container">
        <h1 className="page-title">Payment Processing</h1>
        
        {message.text && (
          <div className={`alert alert-${message.type}`}>
            {message.text}
          </div>
        )}

        <div className="card">
          <h2>Process Claim Payment</h2>
          <p className="info-text">Enter the Claim ID to process payment. The claim must be APPROVED.</p>
          
          <form onSubmit={handleProcessPayment}>
            <div className="form-group">
              <label>Claim ID (UUID)</label>
              <input
                type="text"
                value={claimId}
                onChange={(e) => setClaimId(e.target.value)}
                placeholder="Enter approved claim ID"
                required
              />
            </div>
            
            <button type="submit" className="btn btn-primary" disabled={loading}>
              {loading ? 'Processing...' : 'Process Payment'}
            </button>
          </form>
          
          {paymentResult && (
            <div className="payment-result">
              <h3>Payment Order Created</h3>
              <div className="result-grid">
                <div className="result-item">
                  <span className="result-label">Order ID:</span>
                  <span className="result-value">{paymentResult.orderId}</span>
                </div>
                <div className="result-item">
                  <span className="result-label">Amount:</span>
                  <span className="result-value">{paymentResult.currency} {paymentResult.amount}</span>
                </div>
                <div className="result-item">
                  <span className="result-label">Razorpay Key:</span>
                  <span className="result-value">{paymentResult.key}</span>
                </div>
              </div>
              <div className="payment-info">
                <p>✓ Payment order has been created successfully</p>
                <p>✓ You can now proceed with the payment using Razorpay</p>
              </div>
            </div>
          )}
        </div>

        <div className="card">
          <h3>Payment Information</h3>
          <ul className="info-list">
            <li>Only APPROVED claims can be processed for payment</li>
            <li>Payment is processed through Razorpay gateway</li>
            <li>You will receive a payment order ID upon successful processing</li>
            <li>Keep the order ID for payment verification</li>
          </ul>
        </div>
      </div>
    </div>
  );
}

export default PaymentProcessing;
