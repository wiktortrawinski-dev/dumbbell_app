import React, { useState } from 'react';
import './LoginPage.css';
const LoginPage = () => {
  const [username, setUsername] = useState('');
  const [password, setPassword] = useState('');

  const handleSubmit = (e) => {
    e.preventDefault();
    // logika BACKENDU (np. axios.post('/api/login', ...))
    console.log('Logowanie:', { username, password });
  };

  return (
      <div className="login-page">
        <div className="auth-container">
          <h2>Logowanie</h2>
          <form onSubmit={handleSubmit}>
            <div>
              <label>Nazwa użytkownika:</label>
              <input
                type="text"
                value={username}
                onChange={(e) => setUsername(e.target.value)}
                required
              />
            </div>
            <div>
              <label>Hasło:</label>
              <input
                type="password"
                value={password}
                onChange={(e) => setPassword(e.target.value)}
                required
              />
            </div>
            <button type="submit">Zaloguj się</button>
          </form>
          <p>Nie masz konta? <a href="/register">Zarejestruj się</a></p>
        </div>
      </div>
  );
};

export default LoginPage;