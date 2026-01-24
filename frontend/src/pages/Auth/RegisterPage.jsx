import React, { useState, useEffect } from 'react';
import { useNavigate } from 'react-router-dom';
import './RegisterPage.css';
import axios from 'axios';
import {validatePassword} from '../../utils/validatepassword';

const RegisterPage = () => {
  const [username, setUsername] = useState('');
  const [password, setPassword] = useState('');
  const [email, setEmail] = useState('');
  const [message, setMessage] = useState('');
  const [isError, setIsError] = useState(false);
  const navigate = useNavigate();
  const [passwordStrength, setPasswordStrength] = useState('');


  useEffect(() => {
    if (message) {
      const timer = setTimeout(() => {
        setMessage('');
        setIsError(false);
      }, 3000);

      return () => clearTimeout(timer);
    }
  }, [message]);

const handleSubmit = (e) => {
  e.preventDefault();

  const emailRegex = /^[A-Za-z0-9._%+-]+@(gmail\.com|outlook\.com|wp\.pl|onet\.pl)$/;
  if (!emailRegex.test(email)) {
    setIsError(true);
    if (!email.includes('@') || email.startsWith('@')) {
      setMessage('Please enter a valid email (e.g. user@gmail.com)');
    } else {
      setMessage('Unsupported domain: use gmail.com, outlook.com, wp.pl or onet.pl');
    }
    return;
  }

    const { score } = validatePassword(password);
        if (score < 4) {
        setIsError(true);
        setMessage('Password is too weak! Use: 8+ chars, uppercase, number, and special char.');
        return;
    }
    setMessage('');
    setIsError(false);

    const registrationData = {
      username: username,
      email: email,
      password: password
    };

    axios.post('/api/auth/register', registrationData)
      .then(response => {
            setIsError(false);
            setMessage('Registration completed successfully! Redirecting to login..');
            setTimeout(() => {
                   navigate('/login');
                 }, 2000);
               })
      .catch(error => {
              const unexpectedErrorMessage = 'An error occurred. Please try again.';

              setIsError(true);

              if (error.response) {
                if (error.response.status === 409) {
                  setMessage(error.response.data.message);
                } else {
                  setMessage(unexpectedErrorMessage);
                }
              } else {
                setMessage(unexpectedErrorMessage);
              }
            });
  };

  return (
      <div className="register-page">
        <div className="box">
          <span className="borderLine"></span>
          <form onSubmit={handleSubmit}>
            <h2>Sign up</h2>

            {message && (
              <div className={`status-message ${isError ? 'error' : 'success'}`}>
                {message}
              </div>
            )}

            <div className="inputBox">
              <input
                type="email"
                required
                placeholder=" "
                value={email}
                onChange={(e) => setEmail(e.target.value)}
                className={isError && !email.includes('@') ? 'input-invalid' : ''}
              />
              <span>Email</span>
              <i></i>
            </div>

            <div className="inputBox">
              <input
                type="text"
                required
                placeholder=" "
                value={username}
                onChange={(e) => setUsername(e.target.value)}
              />
              <span>Username</span>
              <i></i>
            </div>

            <div className="inputBox">
              <input
                type="password"
                required
                placeholder=" "
                value={password}
                onChange={(e) => setPassword(e.target.value)}
              />
              <span>Password</span>
              <i></i>
            </div>

            <div className="links">
              <a href="/login">Already have an account? Login</a>
            </div>

            <input type="submit" id="submit" value="Register" />
          </form>
        </div>
      </div>
    );
  };

  export default RegisterPage;