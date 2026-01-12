import React, { useState } from 'react';
import { Link } from 'react-router-dom';

function FriendCard({ data, onUnfollow }) {
    const [isLoading, setIsLoading] = useState(false);

    const handleUnfollow = () => {
        const token = localStorage.getItem('authToken');
        if (!window.confirm(`Czy na pewno chcesz przestać obserwować ${data.userName}?`)) return;

        setIsLoading(true);

        fetch(`http://localhost:8080/api/relationships/unfollow/${data.userId}`, {
            method: 'POST',
            headers: { 'Authorization': `Bearer ${token}`, 'Content-Type': 'application/json' }
        })
        .then(response => {
            if (response.ok) {
                if (onUnfollow) onUnfollow();
            } else {
                alert("Błąd usuwania.");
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
        <div>
            <article className="friend-card" style={{ display: 'flex', alignItems: 'center', justifyContent: 'space-between' }}>
                <Link to={`/profile/${data.userId}`} style={{ textDecoration: 'none', color: 'inherit', display: 'flex', alignItems: 'center', flex: 1, minWidth: 0 }}>
                    {renderAvatar()}
                    <span style={{ fontWeight: 'bold', whiteSpace: 'nowrap', overflow: 'hidden', textOverflow: 'ellipsis' }}>
                        {data.userName}
                    </span>
                </Link>

                <button
                    className="unfollow-button card-button"
                    onClick={handleUnfollow}
                    disabled={isLoading}
                    style={{ marginLeft: '10px' }}
                >
                    Unfollow
                </button>
            </article>
        </div>
    );
}

export default FriendCard;