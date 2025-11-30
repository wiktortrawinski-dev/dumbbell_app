import React, { useState, useEffect } from 'react';
import CommunityService from '../../services/CommunityService'; // Importujemy nasz łącznik

const WorkoutFeedPage = () => {
    // 1. STAN (Pudełko na dane)
    // Na początku pudełko 'workouts' jest puste []
    const [workouts, setWorkouts] = useState([]);

    // Pudełko 'loading' mówi nam, czy dane jeszcze lecą
    const [loading, setLoading] = useState(true);

    // 2. EFEKT (Co ma się stać po wejściu na stronę)
    useEffect(() => {
        // Wołamy nasz serwis
        CommunityService.getFriendsFeed()
            .then(response => {
                // SUKCES: Backend przysłał dane!
                console.log("Dane z backendu:", response.data); // Zobaczysz to w konsoli przeglądarki (F12)
                setWorkouts(response.data); // Wkładamy dane do pudełka
                setLoading(false); // Przestajemy wyświetlać "Ładowanie..."
            })
            .catch(error => {
                // BŁĄD: Coś poszło nie tak
                console.error("Błąd!", error);
                setLoading(false);
            });
    }, []); // Puste nawiasy [] oznaczają: "Zrób to tylko raz, zaraz po wejściu na stronę"

    // 3. WIDOK (HTML)
    if (loading) {
        return <h2>Ładowanie treningów... ⏳</h2>;
    }

    return (
        <div style={{ padding: '20px' }}>
            <h1>🏋️ Feed Treningowy</h1>

            {workouts.length === 0 ? (
                <p>Brak treningów do wyświetlenia.</p>
            ) : (
                // Pętla: Dla każdego treningu stwórz kafelka
                <div className="feed-list">
                    {workouts.map(workout => (
                        <div key={workout.workoutId} style={{ border: '1px solid #ddd', padding: '15px', marginBottom: '10px', borderRadius: '8px' }}>

                            <h3>{workout.title}</h3>
                            <p>Autor: <strong>{workout.username}</strong></p>
                            <small>Data: {new Date(workout.date).toLocaleString()}</small>

                        </div>
                    ))}
                </div>
            )}
        </div>
    );
};

export default WorkoutFeedPage;