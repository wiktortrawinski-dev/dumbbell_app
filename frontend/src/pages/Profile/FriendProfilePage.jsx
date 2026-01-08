import React, { useState, useEffect } from 'react';
import { useParams } from 'react-router-dom';
import UserService from '../../services/userService';
import './MyProfilePage.css'; // Używamy tych samych stylów

const FriendProfilePage = () => {
    const { userId } = useParams();

    // Stan profilu
    const [profile, setProfile] = useState(null);
    // Stan przycisku (czy obserwuję)
    const [isFollowed, setIsFollowed] = useState(false);

    const [loading, setLoading] = useState(true);

    useEffect(() => {
        const fetchFriendProfile = async () => {
            try {
                const data = await UserService.getUserById(userId);
                setProfile(data);
                // Ustawiamy stan przycisku na podstawie danych z backendu
                setIsFollowed(data.isFollowed);
            } catch (error) {
                console.error("Błąd pobierania profilu znajomego:", error);
            } finally {
                setLoading(false);
            }
        };

        if (userId) {
            fetchFriendProfile();
        }
    }, [userId]);

    const handleFollowToggle = async () => {
        const token = localStorage.getItem('authToken');
        const previousState = isFollowed; // Zapamiętujemy stan w razie błędu

        // 1. Optimistic UI - zmieniamy od razu
        setIsFollowed(!previousState);

        // Opcjonalnie: Aktualizujemy licznik followersów w locie
        setProfile(prev => ({
            ...prev,
            followersCount: previousState ? prev.followersCount - 1 : prev.followersCount + 1
        }));

        try {
            const url = `http://localhost:8080/api/relationships/${previousState ? 'unfollow' : 'follow'}/${userId}`;

            const response = await fetch(url, {
                method: 'POST',
                headers: {
                    'Authorization': `Bearer ${token}`,
                    'Content-Type': 'application/json'
                }
            });

            if (!response.ok) {
                throw new Error("Błąd requestu");
            }
        } catch (error) {
            console.error("Błąd follow/unfollow:", error);
            // Cofamy zmiany w razie błędu
            setIsFollowed(previousState);
            setProfile(prev => ({
                ...prev,
                followersCount: previousState ? prev.followersCount : prev.followersCount // przywracamy licznik
            }));
            alert("Coś poszło nie tak. Spróbuj ponownie.");
        }
    };

    const getInitials = (name) => name ? name.substring(0, 2).toUpperCase() : '?';

    if (loading) return <div className="loading-text">Ładowanie profilu...</div>;
    if (!profile) return <div className="loading-text">Nie znaleziono użytkownika.</div>;

    return (
        <div className="profile-container">
            <div className="profile-flex-wrapper" style={{ justifyContent: 'center' }}>

                <div className="profile-card">

                    <div className="profile-avatar">
                        {profile.profilePictureUrl ? (
                            <img
                                src={profile.profilePictureUrl}
                                alt="Avatar"
                                className="avatar-img"
                            />
                        ) : (
                            getInitials(profile.username)
                        )}
                    </div>

                    <h1 className="profile-username">{profile.username}</h1>

                    <div className="profile-divider"></div>

                    <div style={{ width: '100%', marginBottom: '30px' }}>
                        <p className="profile-bio-text">
                            {profile.bio || "Użytkownik nie ustawił jeszcze opisu."}
                        </p>
                    </div>

                    <div className="profile-divider"></div>

                    <div className="stats-container">
                        <div className="stat-item">
                            {/* Animacja zmiany licznika */}
                            <span className="stat-value" key={profile.followersCount}>{profile.followersCount}</span>
                            <span className="stat-label">Followers</span>
                        </div>
                        <div className="stat-item">
                            <span className="stat-value">{profile.followingCount}</span>
                            <span className="stat-label">Following</span>
                        </div>
                    </div>

                    {/* PRZYCISK FOLLOW / UNFOLLOW */}
                    <div style={{ marginTop: '30px', width: '100%' }}>
                        <button
                            onClick={handleFollowToggle}
                            className={`btn-base ${isFollowed ? 'btn-gray' : 'btn-blue'}`}
                            style={{
                                width: '200px',
                                padding: '12px 0',
                                fontSize: '1rem',
                                boxShadow: isFollowed ? 'none' : '0 4px 14px rgba(74, 144, 226, 0.4)'
                            }}
                        >
                            {isFollowed ? 'Przestań obserwować' : '+ Obserwuj'}
                        </button>
                    </div>

                </div>
            </div>
        </div>
    );
};

export default FriendProfilePage;