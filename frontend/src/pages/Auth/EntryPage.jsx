import React from 'react';
import { Link } from 'react-router-dom';
import './EntryPage.css';

const EntryPage = () => {
  return (
    <div className="entry-page">
      <div className="content-wrapper">
        <h1 className="title">Witaj w DUMBbell!</h1>
        <p className="subtitle">Wybierz jedną z opcji, aby kontynuować.</p>

        <div className="button-group">

          <Link to="/login" className="btn btn-primary">
            Logowanie
          </Link>

          <Link to="/register" className="btn btn-secondary">
            Rejestracja
          </Link>
        </div>
      </div>
    </div>
  );
};

export default EntryPage;