import React, { useState, useEffect } from 'react';
import { useNavigate } from 'react-router-dom';
import axios from 'axios';
import './LoginPage.css';

const LoginPage = () => {
  const navigate = useNavigate();

  const [username, setUsername] = useState('');
  const [password, setPassword] = useState('');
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

    const loginData = { username, password };

    axios.post('/api/auth/login', loginData)
      .then(response => {

        console.log("Odpowiedź z serwera po logowaniu:", response.data);
        const token = response.data.token;
        console.log("Wartość tokena:", token);
        if (token && typeof token === 'string' && token.includes('.')) {
                     localStorage.setItem('authToken', token);

                     if (response.data.user) {
                                      localStorage.setItem('user', JSON.stringify(response.data.user));
                                      console.log("✅ Zapisano dane użytkownika w LocalStorage:", response.data.user);
                                  } else {
                                      console.warn("⚠️ Backend nie zwrócił pola 'user'. Sprawdź AuthController!");
                                  }

                } else {
                     // Jeśli token nie jest poprawny, zatrzymaj przekierowanie i pokaż błąd
                     setMessage('Błąd autoryzacji: Serwer nie zwrócił poprawnego tokena.');
                     setIsError(true);
                     return; // ZATRZYMAJ DALSZE DZIAŁANIE
                }


        setMessage('Logowanie udane! Przekierowanie...');
        setIsError(false);


        setTimeout(() => {
             navigate('/home');
        }, 1500);

      })
      .catch(error => {
        setIsError(true);

        if (error.response && error.response.status === 401) {

            setMessage("Nieprawidłowa nazwa użytkownika lub hasło.");
        } else {

            setMessage('Wystąpił nieoczekiwany błąd logowania. Spróbuj później.');
        }
      });
  };

  return (
      <div className="login-page">
        <div className="auth-container">
          <h2>Logowanie</h2>


          {message && (
            <div className={`message-box ${isError ? 'error' : 'success'}`}>
              {isError && <span>BŁĄD: </span>}
              {message}
            </div>
          )}

          <form onSubmit={handleSubmit}>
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
            <button type="submit">Zaloguj się</button>
          </form>
          <p className="redirect-text">Nie masz konta? <a href="/register">Zarejestruj się</a></p>
        </div>
      </div>
  );
};

export default LoginPage;