import React, { useState, useEffect } from 'react';
import './RegisterPage.css';
import axios from 'axios';

const RegisterPage = () => {
  const [username, setUsername] = useState('');
  const [password, setPassword] = useState('');
  const [email, setEmail] = useState('');
  const [message, setMessage] = useState('');
  const [isError, setIsError] = useState(false);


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
    setMessage('');
    setIsError(false);

    const registrationData = {
      username: username,
      email: email,
      password: password
    };

    axios.post('/api/auth/register', registrationData)
      .then(response => {
        setMessage('Rejestracja zakończona sukcesem!');
        setIsError(false);
      })
      .catch(error => {
              const unexpectedErrorMessage = 'Wystąpił błąd. Spróbuj ponownie.';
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
      <div className="auth-container">
        <h2>Rejestracja</h2>


        {message && (
          <div className={`message-box ${isError ? 'error' : 'success'}`}>
            {isError && <span>Error: </span>}
            {message}
          </div>
        )}

        <form onSubmit={handleSubmit}>
          <div className="form-group">
            <label>Email:</label>
            <input
              type="email"
              value={email}
              onChange={(e) => setEmail(e.target.value)}
              placeholder="np. @gmail.com @wp.pl @outlook.com @onet.pl"
              required
            />
          </div>
          <div className="form-group">
            <label>Nazwa użytkownika:</label>
            <input
              type="text"
              value={username}
              onChange={(e) => setUsername(e.target.value)}
              required
            />
          </div>
          <div className="form-group">
            <label>Hasło:</label>
            <input
              type="password"
              value={password}
              onChange={(e) => setPassword(e.target.value)}
              required
            />
          </div>
          <button type="submit" className="btn-submit">Zarejestruj</button>
        </form>
        <p className="redirect-text">
          Masz już konto? <a href="/login">Zaloguj się</a>
        </p>
      </div>
    </div>
  );
};

export default RegisterPage;