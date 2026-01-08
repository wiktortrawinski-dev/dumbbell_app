import React, { useEffect, useState } from 'react';
import RecommendedFriends from './RecommendedFriends';
import WorkoutCards from './WorkoutCards';
import FriendCards from './FriendCards';
import './index.css';

function CommunityPage() {
    const [communityData, setCommunityData] = useState({
        recommendedFriends: [],
        workouts: [],
        friends: []
    });

    const [loading, setLoading] = useState(true);
    const [error, setError] = useState(null);

    useEffect(() => {
        const token = localStorage.getItem('authToken');

        if (!token) {
            setError("Brak tokena logowania");
            setLoading(false);
            return;
        }

        fetch('http://localhost:8080/api/community/feed', {
            method: 'GET',
            headers: {
                'Content-Type': 'application/json',
                'Authorization': `Bearer ${token}`
            }
        })
        .then(response => {
            if (response.status === 403) {
                throw new Error('Sesja wygasła lub brak dostępu (403). Spróbuj się przelogować.');
            }
            if (!response.ok) {
                throw new Error('Błąd pobierania danych: ' + response.status);
            }
            return response.json();
        })
        .then(data => {
            setCommunityData(data);
            setLoading(false);
        })
        .catch(err => {
            console.error(err);
            setError(err.message);
            setLoading(false);
        });
    }, []);

    if (loading) return <div style={{color: 'white', padding: '20px'}}>Ładowanie...</div>;
    if (error) return <div style={{color: 'red', padding: '20px'}}>Błąd: {error}</div>;

    return (
        <div className="feed">
            <RecommendedFriends data={communityData.recommendedFriends} />
            <WorkoutCards data={communityData.workouts} />
            <FriendCards data={communityData.friends} />
        </div>
    );
}

export default CommunityPage;