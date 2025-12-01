import { useNavigate } from 'react-router-dom';
import React, { useState, useEffect } from 'react';
import { jwtDecode } from "jwt-decode";

const HomePage = () => {
    const navigate = useNavigate();

    const goToCreateWorkout = () => {
        navigate('/createworkout');
    };

    const[username,setUsername] = useState('');

    useEffect(()=> {
        const token = localStorage.getItem('authToken');

        if(token){
            try {
                const decoded = jwtDecode(token);
                setUsername(decoded.sub);
                }catch(error){
                    console.error('Failed to decode token',error);
                    }
            }
        },[]) //wykonaj tylko raz po wejsciu

    return (
        <div
            style={{
                display: 'flex',
                flexDirection: 'column',
                justifyContent: 'space-between', // rozstawia elementy w pionie
                height: '80vh', // cała wysokość ekranu
                padding: '2rem',
                position: 'relative'
            }}
        >
            {/* Napis na samej górze */}
            <h1 style={{ textAlign: 'center' }}>Welcome {username} 💪</h1>
            <p style={{ textAlign: 'center' }}>Track your workouts, add exercises, and monitor progress.</p>

            {/* Przycisk w prawym dolnym rogu */}
            <button
                onClick={goToCreateWorkout}
                style={{
                    position: 'absolute',
                    bottom: '2rem',
                    right: '2rem',
                    padding: '1rem 2rem',
                    fontSize: '1rem'
                }}
            >
                Add New Workout
            </button>
        </div>
    );
};

export default HomePage;