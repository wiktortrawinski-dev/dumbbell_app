import React, { useState, useEffect } from 'react';
import CommunityService from '../../services/CommunityService';
import RelationshipService from '../../services/RelationshipService';

const CommunityPage = () => {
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

    const handleUnfollow = (friendId) => {
        RelationshipService.unfollowUser(friendId)
            .then(() => {
                setFriends(prevFriends => prevFriends.filter(friend => friend.userId !== friendId));
            })
            .catch(error => {
                console.error("Nie udało się odobserwować", error);
                alert("Wystąpił błąd podczas usuwania znajomego.");
            });
    };

    if (loading) {
        return <h2 style={{ textAlign: 'center', marginTop: '50px', color: '#333' }}>Ładowanie... ⏳</h2>;
    }

    return (
        <div style={{ display: 'flex', gap: '30px', padding: '20px', maxWidth: '1200px', margin: '0 auto', color: '#333' }}>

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

            <div style={{ flex: 1 }}>
                <div style={styles.sidebarCard}>
                    <h3 style={{ marginTop: 0, color: '#000' }}>👥 Moi Znajomi</h3>
                    <hr style={{ border: '0', borderTop: '1px solid #ddd', margin: '10px 0' }} />

                    {friends.length === 0 ? (
                        <p style={{ fontSize: '0.9em', color: '#666' }}>Nikogo nie obserwujesz.</p>
                    ) : (
                        <ul style={{ listStyle: 'none', padding: 0, margin: 0 }}>
                            {friends.map(friend => (
                                <li key={friend.userId} style={styles.friendItem}>

                                    <span style={{color: '#333'}}>
                                        ✅ <strong>{friend.username || friend.userName}</strong>
                                    </span>

                                    <button
                                        onClick={() => handleUnfollow(friend.userId)}
                                        style={styles.unfollowBtn}
                                        title="Przestań obserwować"
                                    >
                                        X
                                    </button>
                                </li>
                            ))}
                        </ul>
                    )}
                </div>
            </div>

        </div>
    );
};

// --- STYLE ---
const styles = {
    workoutCard: {
        backgroundColor: '#ffffff',
        color: '#333333',
        border: '1px solid #e0e0e0',
        borderRadius: '10px',
        padding: '20px',
        marginBottom: '20px',
        boxShadow: '0 2px 5px rgba(0,0,0,0.05)'
    },
    sidebarCard: {
        backgroundColor: '#f9f9f9',
        color: '#333333',
        border: '1px solid #e0e0e0',
        borderRadius: '10px',
        padding: '20px',
        position: 'sticky',
        top: '20px'
    },
    friendItem: {
        padding: '10px 0',
        borderBottom: '1px solid #eee',
        display: 'flex',
        justifyContent: 'space-between',
        alignItems: 'center'
    },
    unfollowBtn: {
        backgroundColor: '#ff4d4d',  // red
        color: 'white',
        border: 'none',
        borderRadius: '4px',
        padding: '4px 8px',
        cursor: 'pointer',
        fontSize: '0.8em',
        fontWeight: 'bold',
        marginLeft: '10px'
    }
};

export default CommunityPage;