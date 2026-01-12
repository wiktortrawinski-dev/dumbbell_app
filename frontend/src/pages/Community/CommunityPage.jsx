import React, { useEffect, useState } from 'react';
import RecommendedFriendCard from './RecommendedFriendCard';
import FriendCard from './FriendCard';
import WorkoutCards from './WorkoutCards';
import './index.css';

function CommunityPage() {
    const [communityData, setCommunityData] = useState({
        recommendedFriends: [],
        workouts: [],
        friends: []
    });

    const [loading, setLoading] = useState(true);
    const [error, setError] = useState(null);

    const loadFeed = () => {
        const token = localStorage.getItem('authToken');
        if (!token) return Promise.reject("Brak tokena");

        return fetch('http://localhost:8080/api/community/feed', {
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
        });
    };

    useEffect(() => {
        const token = localStorage.getItem('authToken');
        if (!token) {
            setError("Brak tokena logowania");
            setLoading(false);
            return;
        }

        loadFeed()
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

    const handleFollowUser = (user) => {
        setCommunityData(prevData => ({
            ...prevData,
            recommendedFriends: prevData.recommendedFriends.filter(u => u.userId !== user.userId),
            friends: [user, ...prevData.friends]
        }));

        loadFeed()
            .then(data => {
                setCommunityData(prevData => ({
                    ...prevData,
                    workouts: data.workouts
                }));
            })
            .catch(err => console.error("Błąd odświeżania feedu po follow:", err));
    };

    const handleUnfollowUser = (user) => {
        setCommunityData(prevData => ({
            ...prevData,
            friends: prevData.friends.filter(u => u.userId !== user.userId),
            recommendedFriends: [user, ...prevData.recommendedFriends],
            workouts: prevData.workouts.filter(w => w.username !== user.userName)
        }));
    };

    if (loading) return <div style={{color: 'white', padding: '20px'}}>Ładowanie...</div>;
    if (error) return <div style={{color: 'red', padding: '20px'}}>Błąd: {error}</div>;

    return (
        <div className="feed">
            <div className="friend-list">
                {communityData.recommendedFriends.map(user => (
                    <RecommendedFriendCard
                        key={user.userId}
                        data={user}
                        onFollow={() => handleFollowUser(user)}
                    />
                ))}
            </div>

            <WorkoutCards data={communityData.workouts} />

            <div className="friend-list">
                {communityData.friends.map(user => (
                    <FriendCard
                        key={user.userId}
                        data={user}
                        onUnfollow={() => handleUnfollowUser(user)}
                    />
                ))}
            </div>
        </div>
    );
}

export default CommunityPage;