import axios from 'axios';

const API_BASE_URL = 'http://localhost:8080';

const api = axios.create({
  baseURL: API_BASE_URL,
  headers: {
    'Content-Type': 'application/json',
  },
});

// Add auth token to requests
api.interceptors.request.use(
  (config) => {
    const token = localStorage.getItem('authToken');
    if (token) {
      config.headers.Authorization = token;
    }
    return config;
  },
  (error) => {
    return Promise.reject(error);
  }
);

// Auth Services
export const authService = {
  register: (userData) => api.post('/auth/register', userData),
  login: (username, password) => {
    const credentials = btoa(`${username}:${password}`);
    return api.get('/auth/validate', {
      headers: {
        Authorization: `Basic ${credentials}`,
      },
    });
  },
};

// Policy Services
export const policyService = {
  createPolicy: (policyData) => api.post('/policies/create', policyData),
  getPolicy: (policyId) => api.get(`/policies/${policyId}`),
  getAllPolicies: () => api.get('/policies/all'),
  updatePolicy: (policyId, policyData) => api.put(`/policies/${policyId}`, policyData),
  deletePolicy: (policyId) => api.delete(`/policies/${policyId}`),
};

// Claim Services
export const claimService = {
  createClaim: (claimData) => api.post('/claims/create', claimData),
  viewClaim: (claimId) => api.post('/claims/view', { claimId }),
  changeStatus: (claimId, status) => api.post('/claims/change-status', { claimId, status }),
  processPayment: (claimId) => api.post(`/claims/process-payment/${claimId}`),
};

// Payment Services
export const paymentService = {
  createPayment: (paymentData) => api.post('/api/payments/create', paymentData),
  verifyPayment: (verificationData) => api.post('/api/payments/verify', verificationData),
};

// Notification Services
export const notificationService = {
  getNotifications: () => api.get('/notifications'),
  markAsRead: (notificationId) => api.put(`/notifications/${notificationId}/read`),
};

export default api;
