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
                    currentStreak: 7,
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

    if (loading) {
        return <h2 style={{ padding: '20px', color: 'white' }}>Ładowanie statystyk... 📈</h2>;
    }

    return (
        <div style={{ padding: '20px', color: 'white' }}>
            <h1>📈 Twoje Statystyki Postępu</h1>

            {statsData && (
                <div className="dashboard-layout">

                    {/* KOLUMNA LEWA: Kafelki ze statystykami */}
                    <div className="left-column">
                        <div className="stats-grid">
                            <div style={cardStyle}>
                                <h2 style={labelStyle}>Łącznie treningów</h2>
                                <p style={dataStyle}>{statsData.totalWorkouts}</p>
                                <small style={{ color: '#888' }}>Od początku</small>
                            </div>

                            <div style={cardStyle}>
                                <h2 style={labelStyle}>Rekordy (1 Rep Max)</h2>
                                <p style={{ color: '#fff', margin: '5px 0' }}>Przysiad: <strong>{statsData.bestSquat} kg</strong></p>
                                <p style={{ color: '#fff', margin: '5px 0' }}>Wyciskanie: <strong>{statsData.bestBench} kg</strong></p>
                            </div>

                            <div style={cardStyle}>
                                <h2 style={labelStyle}>Aktualna Passa</h2>
                                <p style={dataStyle}>{statsData.currentStreak} dni</p>
                                <small style={{ color: '#888' }}>Trenujesz regularnie!</small>
                            </div>

                            <div style={cardStyle}>
                                <h2 style={labelStyle}>Ostatni trening</h2>
                                <p style={dataStyle}>{statsData.lastTrainingDate}</p>
                                <small style={{ color: '#888' }}>Data ostatniego treningu</small>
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