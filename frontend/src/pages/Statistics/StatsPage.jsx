import React, { useState, useEffect } from 'react';
import StatsService from '../../services/StatsService';
import AchievementsSection from './AchievementsSection';
import './StatsPage.css'

const StatsPage = () => {
    const [statsData, setStatsData] = useState(null);
    const [loading, setLoading] = useState(true);

    useEffect(() => {
        const userString = localStorage.getItem("user");
        const userId = userString ? JSON.parse(userString).userId : 1;

        // 2. Przekaż to ID do serwisu!
        StatsService.getUserStats(userId)
           .then(response => {
                console.log("Dane z backendu:", response.data);
                setStatsData({
                    totalWorkouts: response.data.totalWorkouts,
                    bestSquat: response.data.maxSquatWeight,
                    bestBench: response.data.maxBenchWeight,
                    bestDeadlift: response.data.maxDeadliftWeight,
                    totalWeight: response.data.totalWeight,
                    totalWorkoutTime: response.data.totalWorkoutTime,
                    averageWorkoutTime: response.data.averageWorkoutTime,
                    lastTrainingDate: response.data.lastWorkoutDate,
                    achievements: response.data.achievements
                });
                setLoading(false);
            })
            .catch(error => {
                console.error("BŁĄD POŁĄCZENIA Z API:", error);
                setLoading(false);
            });
    }, []);

// Funkcja formatująca: Tylko godziny i minuty (bez sekund)
    const formatDuration = (totalSeconds) => {
        if (!totalSeconds) return "0 min";

        // Zamieniamy sekundy na pełne minuty
        const totalMinutes = Math.floor(totalSeconds / 60);
        const hours = Math.floor(totalMinutes / 60);
        const minutes = totalMinutes % 60;

        // 1. Jeśli ponad godzina (np. 1h 20m)
        if (hours > 0) {
            // Jeśli minuty to 0 (np. równe 2h), pokaż samo "2h"
            return minutes > 0 ? `${hours}h ${minutes}m` : `${hours}h`;
        }

        // 2. Jeśli mniej niż godzina, ale więcej niż 0 minut (np. 45 min)
        if (minutes > 0) {
            return `${minutes} min`;
        }

        // 3. Jeśli trening trwał np. 30 sekund (mniej niż minutę)
        return "< 1 min";
    };

    if (loading) {
        return <h2 style={{ padding: '20px', color: 'white' }}>Loading stats... 📈</h2>;
    }

    return (
        <div style={{ padding: '20px', color: 'white' }}>
        <h1 style={{ textAlign: 'center', marginBottom: '20px' }}>📈 Your stats</h1>
            {statsData && (
                <div className="dashboard-layout">
                    {/* KOLUMNA LEWA: Kafelki ze statystykami */}
                    <div className="left-column">
                        <div className="stats-grid" style={{
                            display: 'grid',
                            gridTemplateColumns: '1fr 1fr', // Tworzymy dwie kolumny
                            gap: '20px'
                        }}>

                            {/* 1. Łącznie treningów (SZEROKI - span 2) */}
                            <div style={{ ...cardStyle, gridColumn: 'span 2' }}>
                                <h2 style={labelStyle}>Training sessions</h2>
                                <p style={dataStyle}>{statsData.totalWorkouts}</p>
                                <small style={{ color: '#888' }}>Total workouts completed</small>
                            </div>

                            {/* 2. Rekordy (SZEROKI - span 2) */}
                            <div style={cardStyle}>
                                <h2 style={labelStyle}>Records (1 Rep Max)</h2>
                                <p style={{ color: '#fff', margin: '5px 0' }}>Squat: <strong>{statsData.bestSquat} kg</strong></p>
                                <p style={{ color: '#fff', margin: '5px 0' }}>Bench: <strong>{statsData.bestBench} kg</strong></p>
                                <p style={{ color: '#fff', margin: '5px 0' }}>Deadlift: <strong>{statsData.bestDeadlift} kg</strong></p>
                            </div>

                            <div style={cardStyle}>
                                <h2 style={labelStyle}>Total weight</h2>
                                <div style={{ display: 'flex', alignItems:'baseline', gap: '8px'}}>
                                    <p style={dataStyle}>{statsData.totalWeight}kg</p>
                                    <span style={{ color: '#888', fontSize: '1.1em' }}></span>
                                </div>
                                <small style={{ color: '#888' }}>Total weight you lifted</small>
                            </div>

                            {/* 3. Czas (WĄSKI - domyślnie 1 kolumna) */}
                            <div style={cardStyle}>
                                <h2 style={labelStyle}>Gym time</h2>
                                <div style={{ display: 'flex', alignItems: 'baseline', gap: '8px' }}>
                                    <p style={dataStyle}>{formatDuration(statsData.totalWorkoutTime)}</p>
                                    <span style={{ color: '#888', fontSize: '1.1em' }}></span>
                                </div>
                                <small style={{ color: '#888' }}>Total workout time</small>
                            </div>

                            {/* 4. Średnia (WĄSKI - domyślnie 1 kolumna) */}
                            <div style={cardStyle}>
                                <h2 style={labelStyle}>Session time</h2>
                                <div style={{ display: 'flex', alignItems: 'baseline', gap: '8px' }}>
                                    <p style={dataStyle}>{formatDuration(statsData.averageWorkoutTime)}</p>
                                    <span style={{ color: '#888', fontSize: '1.1em' }}></span>
                                </div>
                                <small style={{ color: '#888' }}>Average workout time</small>
                            </div>

                            {/* 5. Ostatni trening (SZEROKI - span 2) */}
                            <div style={{ ...cardStyle, gridColumn: 'span 2' }}>
                                <h2 style={labelStyle}>Last session</h2>
                                <p style={dataStyle}>{statsData.lastTrainingDate}</p>
                                <small style={{ color: '#888' }}>Date of last workout</small>
                            </div>
                        </div>
                    </div>

                    {/* KOLUMNA PRAWA: Lista Osiągnięć */}
                    <div className="right-column">
                        {/* Przekazujemy achievementsData, jeśli je masz, lub null, wtedy komponent użyje domyślnych */}
                        <AchievementsSection achievements={statsData?.achievements} />

                    </div>

                </div>
            )}
        </div>
    );
};

// Twoje style (dodałem ciemniejsze tło, żeby białe ikony i grayscale wyglądały dobrze)
const cardStyle = {
    backgroundColor: '#1e1e1e',
    border: '1px solid #333',
    padding: '20px',
    borderRadius: '10px',
    boxShadow: '0 4px 6px rgba(0,0,0,0.3)'
};

const labelStyle = {
    color: '#888',
    fontSize: '1.2em',
    marginBottom: '10px'
};

const dataStyle = {
    fontSize: '2.5em',
    fontWeight: 'bold',
    margin: '10px 0',
    color: '#fff'
};

export default StatsPage;