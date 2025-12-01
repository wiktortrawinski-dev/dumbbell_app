// import React from 'react';
// import { Navigate, Outlet } from 'react-router-dom';
//
// const PrivateRoute = () => {
//     // 1. Sprawdzamy czy token istnieje w localStorage
//     const token = localStorage.getItem('token');
//
//     // 2. Logika bramkarza:
//     // Jeśli token jest -> wyświetl stronę (Outlet)
//     // Jeśli tokena brak -> przekieruj do logowania (Navigate)
//     return token ? <Outlet /> : <Navigate to="/login" />;
// };
//
// export default PrivateRoute;