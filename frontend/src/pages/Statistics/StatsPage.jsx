import React, { useState, useEffect } from 'react';
import StatsService from '../../services/StatsService';

const StatsPage = () => {
    // 1. STAN (Pudełko na dane statystyczne)
    // Zamiast tablicy treningów, będziemy przechowywać obiekt z danymi, np.
    // { totalWorkouts: 42, bestSquat: 100 }
    const [statsData, setStatsData] = useState(null);
    const [loading, setLoading] = useState(true);

    // 2. EFEKT (Co ma się stać po wejściu na stronę)
    useEffect(() => {
        StatsService.getUserStats() // <--- WYSYŁAMY ZAPYTANIE DO BACKENDU
                    .then(response => {
                        // SUKCES: response.data to jest Twój StatsResponse DTO z Javy
                        console.log("Dane z backendu:", response.data);

                        // Używamy danych z Javy
                        setStatsData({
                            totalWorkouts: response.data.totalWorkouts,
                            bestSquat: response.data.maxSquatWeight, // Dostosowanie nazwy z DTO Javy
                            bestBench: response.data.maxBenchWeight, // Dostosowanie nazwy z DTO Javy
                            currentStreak: 7, // To pole nie jest w DTO, używamy stałej
                            lastTrainingDate: response.data.lastWorkoutDate,
                        });

                        setLoading(false);
                    })
                    .catch(error => {
                        console.error("BŁĄD POŁĄCZENIA Z API:", error);
                        setLoading(false);
                    });

            }, []); // Uruchom tylko raz!

    // 3. WIDOK (HTML)
    if (loading) {
        return <h2 style={{ padding: '20px' }}>Ładowanie statystyk... 📈</h2>;
    }

    // Wyświetl, gdy dane są już załadowane
    return (
        <div style={{ padding: '20px' }}>
            <h1>📈 Twoje Statystyki Postępu</h1>

            {statsData && (
                <div style={{ display: 'grid', gridTemplateColumns: 'repeat(2, 1fr)', gap: '20px', marginTop: '30px' }}>

                    {/* KAWAŁEK 1: Liczba treningów */}
                    <div style={cardStyle}>
                        <h2>Łącznie treningów</h2>
                        <p style={dataStyle}>{statsData.totalWorkouts}</p>
                        <small>Od początku korzystania z aplikacji</small>
                    </div>

                    {/* KAWAŁEK 2: Najlepsze wyniki */}
                    <div style={cardStyle}>
                        <h2>Rekordy (1 Rep Max)</h2>
                        <p>Przysiad: **{statsData.bestSquat} kg**</p>
                        <p>Wyciskanie: **{statsData.bestBench} kg**</p>
                    </div>

                    {/* KAWAŁEK 3: Passa */}
                     <div style={cardStyle}>
                        <h2>Aktualna Passa</h2>
                        <p style={dataStyle}>{statsData.currentStreak} dni</p>
                        <small>Trenujesz regularnie!</small>
                    </div>

                     {/* KAWAŁEK 4: Ostatni trening */}
                     <div style={cardStyle}>
                        <h2>Ostatni trening</h2>
                        <p style={dataStyle}>{statsData.lastTrainingDate}</p>
                        <small>Data ostatniego zalogowanego treningu</small>
                    </div>
                </div>
            )}
        </div>
    );
};

// Podstawowe style dla kafelków (możesz je przenieść do App.css)
const cardStyle = {
    border: '1px solid #ddd',
    padding: '20px',
    borderRadius: '10px',
    boxShadow: '0 2px 4px rgba(0,0,0,0.1)'
};

const dataStyle = {
    fontSize: '2.5em',
    fontWeight: 'bold',
    margin: '10px 0'
};


export default StatsPage;