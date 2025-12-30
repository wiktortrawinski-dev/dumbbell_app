import React from 'react';
import { Link,useNavigate } from 'react-router-dom';
import { useWorkoutStore } from './store/workoutStore';
import { useTemplateStore } from './store/templateStore';

const Navbar = () => {
    const clearWorkout = useWorkoutStore((state) => state.clearWorkout);
    const clearTemplate = useTemplateStore((state) => state.clearTemplate);
    const navStyle = {
        position: 'fixed',
        top: 0,
        left: 0,
        width: '100%',
        height: '60px',
        backgroundColor: '#333',
        display: 'flex',
        justifyContent: 'space-evenly', // rozstawienie przycisków równomiernie
        alignItems: 'center',
        color: '#fff',
        zIndex: 1000,
        boxSizing: 'border-box'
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

    const navigate = useNavigate();

    const handleLogout = () => {
        clearWorkout();
        clearTemplate();
        localStorage.removeItem('authToken'); //usun token
        navigate('/login')
        }
    const buttonStyle = {
            ...linkStyle, // dziedzicz style linków (kolor, font)
            backgroundColor: 'transparent',
            border: 'none',
            cursor: 'pointer',
            fontFamily: 'inherit',
            width: 'auto',
            height: 'auto',
            display: 'inline-block',
            padding: '5px 10px',
            margin: 0
        };

    return (
        <nav style={navStyle}>
            <Link to="/home" style={linkStyle}>Home</Link>
            <Link to="/feed" style={linkStyle}>Friends</Link>
            <Link to="/workouthistory" style={linkStyle}>Workout History</Link>
            <Link to="/stats" style={linkStyle}>Statistics</Link>
            <Link to="/profile" style={linkStyle}>My profile</Link>
            <button onClick={handleLogout} style={buttonStyle}>
                Logout
            </button>
        </nav>
    );
};

export default Navbar;

