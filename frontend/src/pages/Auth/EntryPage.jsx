import React from 'react';
import { Link } from 'react-router-dom';
import './EntryPage.css';

const EntryPage = () => {
  return (
    <div className="entry-page">
      <div className="content-wrapper">
        <h1 className="title">Welcome in DUMBbell!</h1>
        <p className="subtitle">Choose one option to continue</p>

        <div className="button-group">

          <Link to="/login" className="btn btn-primary">
            Sign in
          </Link>

          <Link to="/register" className="btn btn-secondary">
            Sign up
          </Link>
        </div>
      </div>
    </div>
  );
};

export default EntryPage;