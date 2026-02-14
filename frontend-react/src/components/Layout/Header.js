import React from 'react';
import { Link, useNavigate } from 'react-router-dom';
import './Header.css';

function Header({ username, userRole, onLogout }) {
  const navigate = useNavigate();

  const handleLogout = () => {
    onLogout();
    navigate('/login');
  };

  return (
    <header className="header">
      <div className="header-container">
        <Link to="/dashboard" className="logo">
          <h2>Insurance Management</h2>
        </Link>
        
        <nav className="nav-menu">
          <Link to="/dashboard" className="nav-link">Dashboard</Link>
          <Link to="/policies" className="nav-link">Policies</Link>
          <Link to="/claims" className="nav-link">Claims</Link>
          {userRole === 'USER' && <Link to="/payments" className="nav-link">Payments</Link>}
          {userRole === 'ADMIN' && <Link to="/admin" className="nav-link">Admin</Link>}
          <Link to="/notifications" className="nav-link">Notifications</Link>
        </nav>
        
        <div className="user-section">
          <span className="username">{username}</span>
          <span className="role-badge">{userRole}</span>
          <button onClick={handleLogout} className="btn btn-secondary btn-sm">
            Logout
          </button>
        </div>
      </div>
    </header>
  );
}

export default Header;
