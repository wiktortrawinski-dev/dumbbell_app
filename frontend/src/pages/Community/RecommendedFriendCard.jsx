import React, { useState } from 'react';
import { Link } from 'react-router-dom';

function RecommendedFriendCard({ data, onFollow }) {
    const [isLoading, setIsLoading] = useState(false);

    const handleFollow = () => {
        const token = localStorage.getItem('authToken');
        setIsLoading(true);

        fetch(`http://localhost:8080/api/relationships/follow/${data.userId}`, {
            method: 'POST',
            headers: {
                'Authorization': `Bearer ${token}`,
                'Content-Type': 'application/json'
            }
        })
        .then(response => {
            if (response.ok) {
                if (onFollow) onFollow();
            } else {
                alert("Błąd podczas obserwowania!");
            }
        })
        .catch(err => console.error("Błąd sieci:", err))
        .finally(() => setIsLoading(false));
    };

    const renderAvatar = () => {
        if (data.profilePictureUrl) {
            return <img src={data.profilePictureUrl} alt="Av" className="avatar-sidebar" />;
        }
        return (
            <div className="avatar-sidebar" style={{ display: 'flex', justifyContent: 'center', alignItems: 'center', color: '#fff', fontSize: '0.8rem', fontWeight: 'bold' }}>
                {data.userName ? data.userName.charAt(0).toUpperCase() : '?'}
            </div>
        );
    };

    return (
        <article className="friend-card" style={{ display: 'flex', alignItems: 'center', justifyContent: 'space-between' }}>
            <Link to={`/profile/${data.userId}`} style={{ textDecoration: 'none', color: 'inherit', display: 'flex', alignItems: 'center', flex: 1, minWidth: 0 }}>
                {renderAvatar()}
                <span style={{ fontWeight: '500', whiteSpace: 'nowrap', overflow: 'hidden', textOverflow: 'ellipsis' }}>
                    {data.userName}
                </span>
            </Link>

            <button
                className="follow-button card-button"
                onClick={handleFollow}
                disabled={isLoading}
                style={{ marginLeft: '10px' }}
            >
                {isLoading ? '...' : '+ Follow'}
            </button>
        </article>
    );
}

export default RecommendedFriendCard;