import React, { useState } from 'react';
import { Link } from 'react-router-dom'; // 1. Import Linka

function FriendCard({ data }) {
    const [isRemoved, setIsRemoved] = useState(false);

    const handleUnfollow = () => {
        const token = localStorage.getItem('authToken');

        if (!window.confirm(`Czy na pewno chcesz przestać obserwować ${data.userName}?`)) {
            return;
        }

        fetch(`http://localhost:8080/api/relationships/unfollow/${data.userId}`, {
            method: 'POST',
            headers: {
                'Authorization': `Bearer ${token}`,
                'Content-Type': 'application/json'
            }
        })
        .then(response => {
            if (response.ok) {
                setIsRemoved(true);
            } else {
                alert("Błąd podczas usuwania ze znajomych.");
            }
        })
        .catch(err => console.error("Błąd sieci:", err));
    };

    if (isRemoved) return null;

    return (
        <div>
            <article className="friend-card">
                {/* 2. Owijamy nazwę Linkiem do profilu */}
                <Link
                    to={`/profile/${data.userId}`}
                    style={{
                        textDecoration: 'none',
                        color: 'inherit',
                        cursor: 'pointer',
                        fontWeight: 'bold', // Zachowujemy pogrubienie jeśli było
                        flex: 1
                    }}
                >
                    {data.userName}
                </Link>

                <button
                    className="unfollow-button card-button"
                    onClick={handleUnfollow}
                >
                    Unfollow
                </button>
            </article>
        </div>
    );
}

export default FriendCard;