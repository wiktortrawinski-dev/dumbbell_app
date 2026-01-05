import React from 'react';
import { Link, useNavigate, useLocation } from 'react-router-dom';
import { useWorkoutStore } from './store/workoutStore';
import { useTemplateStore } from './store/templateStore';
import './Navbar.css';

const Navbar = () => {
    const clearWorkout = useWorkoutStore((state) => state.clearWorkout);
    const clearTemplate = useTemplateStore((state) => state.clearTemplate);
    const navigate = useNavigate();
    const location = useLocation();

    const handleLogout = () => {
        clearWorkout();
        clearTemplate();
        localStorage.removeItem('authToken');
        navigate('/login');
    };

    const navStyle = {
        position: 'fixed',
        top: 0,
        left: 0,
        width: '100%',
        height: '60px',
        backgroundColor: '#1a1a1a',
        display: 'flex',
        alignItems: 'stretch',
        color: '#fff',
        zIndex: 1000,
        boxSizing: 'border-box',
        boxShadow: '0 2px 10px rgba(0,0,0,0.3)'
    };


    const zoneStyle = {
        flex: 1,
        display: 'flex',
        justifyContent: 'center',
        alignItems: 'center',
        color: '#fff',
        textDecoration: 'none',
        fontWeight: 'bold',
        fontSize: '14px',
        transition: 'all 0.3s ease',
        borderBottom: '3px solid transparent',
        cursor: 'pointer'
    };


    const activeStyle = {
        backgroundColor: '#333',
        borderBottom: '3px solid #4a90e2'
    };

    return (
        <nav style={navStyle}>
            <Link
                to="/home"
                className="nav-item"
                style={{...zoneStyle, ...(location.pathname === '/home' ? activeStyle : {})}}
            >
                Home
            </Link>
            <Link
                to="/feed"
                className="nav-item"
                style={{...zoneStyle, ...(location.pathname === '/feed' ? activeStyle : {})}}
            >
                Friends
            </Link>
            <Link
                to="/workouthistory"
                className="nav-item"
                style={{...zoneStyle, ...(location.pathname === '/workouthistory' ? activeStyle : {})}}
            >
                History
            </Link>
            <Link
                to="/stats"
                className="nav-item"
                style={{...zoneStyle, ...(location.pathname === '/stats' ? activeStyle : {})}}
            >
                Statistics
            </Link>
            <Link
                to="/profile"
                className="nav-item"
                style={{...zoneStyle, ...(location.pathname === '/profile' ? activeStyle : {})}}
            >
                Profile
            </Link>

            <button
                onClick={handleLogout}
                className="nav-item logout-btn"
                style={{
                    ...zoneStyle,
                    border: 'none',
                    height: '100%',
                    margin: 0,
                    alignSelf: 'stretch',
                    backgroundColor: 'transparent',
                    fontFamily: 'inherit'
                }}
            >
                Logout
            </button>
        </nav>
    );
};

export default Navbar;