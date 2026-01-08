import React, { useState } from 'react';
import { Link } from 'react-router-dom'; // 1. Import Linka

function RecommendedFriendCard({ data }) {
    const [isFollowed, setIsFollowed] = useState(false);

    const handleFollow = () => {
        const token = localStorage.getItem('authToken');

        fetch(`http://localhost:8080/api/relationships/follow/${data.userId}`, {
            method: 'POST',
            headers: {
                'Authorization': `Bearer ${token}`,
                'Content-Type': 'application/json'
            }
        })
        .then(response => {
            if (response.ok) {
                setIsFollowed(true);
            } else {
                alert("Błąd podczas obserwowania!");
            }
        })
        .catch(err => console.error("Błąd sieci:", err));
    };

    if (isFollowed) return null;

    return (
        <article className="friend-card">
            {/* 2. Owijamy nazwę Linkiem do profilu */}
            <Link
                to={`/profile/${data.userId}`}
                style={{
                    textDecoration: 'none',
                    color: 'inherit',
                    fontWeight: '500',
                    cursor: 'pointer',
                    flex: 1 // Opcjonalnie: zajmuje dostępną przestrzeń, żeby łatwiej trafić
                }}
            >
                {data.userName}
            </Link>

            <button
                className="follow-button card-button"
                onClick={handleFollow}
            >
                + Obserwuj
            </button>
        </article>
    );
}

export default RecommendedFriendCard;