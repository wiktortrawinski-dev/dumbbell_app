import React from 'react';
import { Link } from 'react-router-dom';

const EntryPage = () => {
  return (
    <div>
      <h1>Witaj w aplikacji DUMBbell!</h1>
      <p>Użyj poniższych linków, aby się zalogować lub zarejestrować.</p>
      <nav>
        <Link to="/login">Logowanie</Link> | <Link to="/register">Rejestracja</Link>
      </nav>
    </div>
  );
};

export default EntryPage;