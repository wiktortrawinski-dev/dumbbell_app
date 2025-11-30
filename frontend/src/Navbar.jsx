import React from 'react';
import { Link } from 'react-router-dom';

const Navbar = () => {
    const navStyle = {
        position: 'fixed',
        top: 0,
        left: 0,
        width: '100%',
        height: '60px',
        backgroundColor: '#333',
        display: 'flex',
        justifyContent: 'space-around', // rozstawienie przycisków równomiernie
        alignItems: 'center',
        color: '#fff',
        zIndex: 1000
    };

    const linkStyle = {
        color: '#fff',
        textDecoration: 'none',
        fontWeight: 'bold',
        fontSize: '16px'
    };

    const linkHover = {
        textDecoration: 'underline'
    };

    return (
        <nav style={navStyle}>
            <Link to="/home" style={linkStyle}>Home</Link>
            <Link to="/feed" style={linkStyle}>Friends</Link>
            <Link to="/workouthistory" style={linkStyle}>Workout History</Link>
            <Link to="/" style={linkStyle}>Statistics</Link>
            <Link to="/" style={linkStyle}>My profile</Link>
        </nav>
    );
};

export default Navbar;

