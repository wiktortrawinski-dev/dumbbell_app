import React, { useState, useEffect } from 'react';
import CommunityService from '../../services/CommunityService';

const CommunityFeedPage = () => {
    const [workouts, setWorkouts] = useState([]);
    const [friends, setFriends] = useState([]);
    const [loading, setLoading] = useState(true);

    useEffect(() => {
        CommunityService.getFriendsFeed()
            .then(response => {
                console.log("Paczka z backendu:", response.data);
                setWorkouts(response.data.workouts);
                setFriends(response.data.friends);
                setLoading(false);
            })
            .catch(error => {
                console.error("Błąd pobierania danych!", error);
                setLoading(false);
            });
    }, []);

    if (loading) {
        return <h2 style={{ textAlign: 'center', marginTop: '50px', color: '#333' }}>Ładowanie... ⏳</h2>;
    }

    return (
        // GŁÓWNY KONTENER
        // Dodałem color: '#333', żeby domyślny tekst był ciemny
        <div style={{ display: 'flex', gap: '30px', padding: '20px', maxWidth: '1200px', margin: '0 auto', color: '#333' }}>

            {/* === LEWA KOLUMNA: FEED === */}
            <div style={{ flex: 3 }}>
                <h1 style={{ color: '#333' }}>🏋️ Feed Treningowy</h1>

                {workouts.length === 0 ? (
                    <p style={{ color: '#666' }}>Brak treningów. Twoi znajomi się lenią!</p>
                ) : (
                    <div className="feed-list">
                        {workouts.map(workout => (
                            <div key={workout.workoutId} style={styles.workoutCard}>
                                <div style={{ display: 'flex', justifyContent: 'space-between', alignItems: 'center' }}>
                                    <h3 style={{ margin: '0 0 10px 0', color: '#000' }}>{workout.title}</h3>
                                    <span style={{ fontSize: '0.8em', color: '#666' }}>
                                        {new Date(workout.date).toLocaleDateString()}
                                    </span>
                                </div>
                                <p style={{ margin: 0, color: '#333' }}>Autor: <strong>@{workout.username}</strong></p>
                            </div>
                        ))}
                    </div>
                )}
            </div>

            {/* === PRAWA KOLUMNA: ZNAJOMI === */}
            <div style={{ flex: 1 }}>
                <div style={styles.sidebarCard}>
                    <h3 style={{ marginTop: 0, color: '#000' }}>👥 Moi Znajomi</h3>
                    <hr style={{ border: '0', borderTop: '1px solid #ddd', margin: '10px 0' }} />

                    {friends.length === 0 ? (
                        <p style={{ fontSize: '0.9em', color: '#666' }}>Nikogo nie obserwujesz.</p>
                    ) : (
                        <ul style={{ listStyle: 'none', padding: 0, margin: 0 }}>
                            {friends.map(friend => (
                                <li key={friend.userId} style={{ padding: '8px 0', borderBottom: '1px solid #eee', color: '#333' }}>
                                    ✅ <strong>{friend.userName}</strong>
                                </li>
                            ))}
                        </ul>
                    )}
                </div>
            </div>

        </div>
    );
};

// Style z wymuszonymi kolorami tła i tekstu
const styles = {
    workoutCard: {
        backgroundColor: '#ffffff', // Białe tło kafelka
        color: '#333333',           // Ciemny tekst
        border: '1px solid #e0e0e0',
        borderRadius: '10px',
        padding: '20px',
        marginBottom: '20px',
        boxShadow: '0 2px 5px rgba(0,0,0,0.05)'
    },
    sidebarCard: {
        backgroundColor: '#f9f9f9', // Lekko szare tło paska bocznego
        color: '#333333',           // Ciemny tekst
        border: '1px solid #e0e0e0',
        borderRadius: '10px',
        padding: '20px',
        position: 'sticky',
        top: '20px'
    }
};

export default CommunityFeedPage;