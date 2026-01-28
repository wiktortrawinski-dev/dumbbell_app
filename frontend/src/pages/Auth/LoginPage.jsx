import React, { useState, useEffect } from 'react';
import { useNavigate } from 'react-router-dom';
import axios from 'axios';
import './LoginPage.css';
import {validatePassword} from '../../utils/validatepassword';

const LoginPage = () => {
  const navigate = useNavigate();

  // 1. Podstawowe stany
  const [username, setUsername] = useState('');
  const [password, setPassword] = useState('');
  const [message, setMessage] = useState('');
  const [isError, setIsError] = useState(false);

  // 2. Sterowanie widokiem: 'login', 'forgot', 'reset'
  const [view, setView] = useState('login');

  // 3. Dane do resetu
  const [email, setEmail] = useState('');
  const [token, setToken] = useState('');
  const [newPassword, setNewPassword] = useState('');
  const [confirmPassword, setConfirmPassword] = useState('');

  useEffect(() => {
    if (message) {
      const timer = setTimeout(() => {
        setMessage('');
        setIsError(false);
      }, 3000);
      return () => clearTimeout(timer);
    }
  }, [message]);

  // FUNKCJA 1: Logowanie
  const handleSubmit = (e) => {
    e.preventDefault();
    setMessage('');
    setIsError(false);
    axios.post('/api/auth/login', { username, password })
      .then(response => {
        const token = response.data.token;
        if (token) {
             localStorage.setItem('authToken', token);
             if (response.data.user) localStorage.setItem('user', JSON.stringify(response.data.user));
             setMessage('Login successful!');
             setTimeout(() => navigate('/home'), 1500);
        }
      })
      .catch(error => {
        setIsError(true);
        setMessage(error.response?.data?.message || "Login failed");
      });
  };

  // FUNKCJA 2: Prośba o kod (Forgot Password)
  const handleForgotPassword = (e) => {
    e.preventDefault();
    axios.post('/api/auth/forgot-password', { email })
      .then(() => {
        setMessage('Code sent! Check your email.');
        setIsError(false);
        setView('reset'); // Przejdź do pola wpisywania kodu
      })
      .catch(() => {
        setMessage('Error occurred. Try again.');
        setIsError(true);
      });
  };

  // FUNKCJA 3: Ustawienie nowego hasła
  const handleResetPassword = (e) => {
    e.preventDefault();
    if (newPassword !== confirmPassword) {
      setMessage("Passwords do not match!");
      setIsError(true);
      return;
    }
    const { score } = validatePassword(newPassword);
            if (score < 4) {
            setIsError(true);
            setMessage('Password is too weak! Use: 8+ chars, uppercase, number, and special char.');
            return;
        }
    axios.post('/api/auth/reset-password', { token, newPassword })
      .then(() => {
        setMessage('Password changed! You can login now.');
        setIsError(false);
        setView('login');
      })
      .catch(() => {
        setMessage('Invalid token or error.');
        setIsError(true);
      });
  };

  return (
    <div className="login-page">
      <div className="box">
        <span className="borderLine"></span>

        <form onSubmit={
          view === 'login' ? handleSubmit :
          view === 'forgot' ? handleForgotPassword :
          handleResetPassword
        }>
          <h2>
            {view === 'login' && 'Sign in'}
            {view === 'forgot' && 'Reset Request'}
            {view === 'reset' && 'New Password'}
          </h2>

          {message && (
            <div className={`status-message ${isError ? 'error' : 'success'}`}>
              {message}
            </div>
          )}

          {/* WIDOK: LOGOWANIE */}
          {view === 'login' && (
            <>
              <div className="inputBox">
                <input type="text" required value={username} onChange={(e) => setUsername(e.target.value)} />
                <span>Username</span><i></i>
              </div>
              <div className="inputBox">
                <input type="password" required value={password} onChange={(e) => setPassword(e.target.value)} />
                <span>Password</span><i></i>
              </div>
              <div className="links">
                <a href="#" onClick={(e) => { e.preventDefault(); setView('forgot'); }}>Forgot Password?</a>
                <a href="/register">Sign up</a>
              </div>
              <input type="submit" id="submit" value="Login" />
            </>
          )}

          {/* WIDOK: PODAWANIE MAILA */}
          {view === 'forgot' && (
            <>
              <div className="inputBox">
                <input type="email" required value={email} onChange={(e) => setEmail(e.target.value)} />
                <span>Email Address</span><i></i>
              </div>
              <div className="links">
                <a href="#" onClick={(e) => { e.preventDefault(); setView('login'); }}>Back to Login</a>
                <span></span>
              </div>
              <input type="submit" id="submit" value="Send Code" />
            </>
          )}

          {/* WIDOK: WPISYWANIE KODU I NOWEGO HASŁA */}
          {view === 'reset' && (
            <>
              <div className="inputBox">
                <input type="text" required value={token} onChange={(e) => setToken(e.target.value)} />
                <span>Reset Token</span><i></i>
              </div>
              <div className="inputBox">
                <input type="password" required value={newPassword} onChange={(e) => setNewPassword(e.target.value)} />
                <span>New Password</span><i></i>
              </div>
              <div className="inputBox">
                <input type="password" required value={confirmPassword} onChange={(e) => setConfirmPassword(e.target.value)} />
                <span>Confirm Password</span><i></i>
              </div>
              <div className="links">
                <a href="#" onClick={(e) => { e.preventDefault(); setView('forgot'); }}>Resend Code</a>
                <span></span>
              </div>
              <input type="submit" id="submit" value="Update Password" />
            </>
          )}
        </form>
      </div>
    </div>
  );
};

export default LoginPage;