import { useNavigate } from 'react-router-dom';
import React, { useState, useEffect } from 'react';
import { jwtDecode } from "jwt-decode";
import './HomePage.css'
import WorkoutService from '../services/WorkoutService';
import StatsService from '../services/StatsService';

const HomePage = () => {
    const navigate = useNavigate();

    const [username, setUsername] = useState('');
    const [lastWorkoutDate, setLastWorkoutDate] = useState('No workouts yet');
    const [dailyFact, setDailyFact] = useState('Loading interesting fact...'); // Stan na ciekawostkę
    const [records, setRecords] = useState({
        benchPress: 0,
        squat: 0,
        deadlift: 0
    });

    useEffect(() => {
        const token = localStorage.getItem('authToken');

        if (token) {
            try {
                const decoded = jwtDecode(token);
                setUsername(decoded.sub);
                fetchUserData();
                fetchDailyFact(); // Pobieramy ciekawostkę przy starcie
            } catch (error) {
                console.error('Failed to decode token', error);
                navigate('/login');
            }
        } else {
            navigate('/login');
        }
    }, [navigate]);

    const fetchUserData = async () => {
        try {

            const userString = localStorage.getItem("user");
            const userId = userString ? JSON.parse(userString).userId : null;

            if (!userId) {
                console.error("Nie znaleziono ID użytkownika");
                return;
            }

            const [dateData, statsResponse] = await Promise.all([
                WorkoutService.getLastWorkoutDate(),
                StatsService.getUserStats(userId)
            ]);
            console.log("Otrzymana data z serwisu:", dateData);

            if (dateData) setLastWorkoutDate(dateData);

            if (statsResponse && statsResponse.data) {
                setRecords({
                    benchPress: statsResponse.data.maxBenchWeight || 0,
                    squat: statsResponse.data.maxSquatWeight || 0,
                    deadlift: statsResponse.data.maxDeadliftWeight || 0
                });
            }

        } catch (error) {
            console.error("Error fetching user data via service:", error);
        }
    };

    // Funkcja pobierająca fakt z Twojego Backendu (który pyta OpenAI)
    const fetchDailyFact = async () => {
        const token = localStorage.getItem('authToken');
        try {
            const response = await fetch('http://localhost:8080/api/ai/fact', {
                headers: {
                    'Authorization': `Bearer ${token}`
                }
            });
            if (response.ok) {
                const data = await response.json();
                setDailyFact(data.fact);
            } else {
                setDailyFact("Trening to zdrowie! (API Error)");
            }
        } catch (error) {
            console.error("Error fetching AI fact:", error);
            setDailyFact("Pamiętaj o regeneracji!");
        }
    };

    return (
        <div className="home-page-wrapper">
            <aside className="stats-sidebar">
                <div id="flip-container">
                    <span className="flip-text">Make</span>
                    <div id="flip">
                        <div><div>Gym</div></div>
                        <div><div>lifestyle</div></div>
                        <div><div>Everything</div></div>
                    </div>
                    <span className="flip-text">AweSoMe!</span>
                </div>

                <div className="date-section">
                    <p className="date-label">Last Training </p>
                    <h3 className="current-date">{lastWorkoutDate}</h3>
                </div>

                {/* --- NOWE OKIENKO Z AI FACT --- */}
                <div className="fact-section">
                    <div className="fact-header">
                        <span className="ai-badge">AI</span>
                        <p className="section-title" style={{marginBottom: 0}}>Daily Tip</p>
                    </div>
                    <p className="fact-content">
                        {dailyFact}
                    </p>
                </div>
                {/* ----------------------------- */}

                <div className="pr-section">
                    <p className="section-title">Personal Max Records</p>
                    <div className="stat-card">
                        <span>Bench Press</span>
                        <strong>{records.benchPress} kg</strong>
                    </div>
                    <div className="stat-card">
                        <span>Squat</span>
                        <strong>{records.squat} kg</strong>
                    </div>
                    <div className="stat-card">
                        <span>Deadlift</span>
                        <strong>{records.deadlift} kg</strong>
                    </div>
                </div>
            </aside>

            <main className="main-content">
                <h1>Welcome {username} 💪</h1>
                <p className="subtitle">
                    Track your workouts, add exercises, and monitor progress.
                </p>
                <button className="add-workout-btn" onClick={() => navigate('/createworkout')}>
                    Add New Workout
                </button>
            </main>
        </div>
    );
};

export default HomePage;