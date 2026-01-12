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

        console.log("Response from server successful login:", response.data);
        const token = response.data.token;
        console.log("Token value:", token);
        if (token && typeof token === 'string' && token.includes('.')) {
                     localStorage.setItem('authToken', token);

                     if (response.data.user) {
                                      localStorage.setItem('user', JSON.stringify(response.data.user));
                                      console.log("✅ Zapisano dane użytkownika w LocalStorage:", response.data.user);
                                  } else {
                                      console.warn("⚠️ Backend nie zwrócił pola 'user'. Sprawdź AuthController!");
                                  }

                } else {

                     setMessage('Authorization error: The server did not return a valid token.');
                     setIsError(true);
                     return;
                }


        setMessage('Login successful! Redirecting...');
        setIsError(false);


        setTimeout(() => {
             navigate('/home');
        }, 1500);

      })
      .catch(error => {
        setIsError(true);

        console.error("Login Error Details:", error.response);

          if (error.response) {
            const status = error.response.status;
            const serverMessage = error.response.data.message;

            if (status === 401 || status === 404) {
              setMessage("Incorrect username or password");
            } else if (serverMessage) {
              setMessage(serverMessage);
            } else {
              setMessage(`Server error: ${status}. Please try again.`);
            }
          } else if (error.request) {

            setMessage("No response from server. Check your connection.");
          } else {
            setMessage("An error occurred during login.");
          }
      });
  };

 return (
     <div className="login-page">
       <div className="box">
         <span className="borderLine"></span>
         <form onSubmit={handleSubmit}>
           <h2>Sign in</h2>

           {message && (
             <div className={`status-message ${isError ? 'error' : 'success'}`}>
               {message}
             </div>
           )}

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
             <span></span>
             <a href="/register">Sign up</a>
           </div>

           <input type="submit" id="submit" value="Login" />
         </form>
       </div>
     </div>
   );
 };

 export default LoginPage;