import React, { useState } from 'react';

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
                // Jeśli sukces, zmieniamy stan na zaobserwowany
                setIsFollowed(true);
            } else {
                alert("Błąd podczas obserwowania!");
            }
        })
        .catch(err => console.error("Błąd sieci:", err));
    };

    // Jeśli już zaobserwowaliśmy, nie wyświetlamy karty (lub zmieniamy przycisk)
    // Opcja A: Zniknięcie karty po kliknięciu:
    if (isFollowed) return null;

    return (
        <article className="friend-card">
            <span style={{ fontWeight: '500' }}>{data.userName}</span>

            <button
                className="follow-button card-button" // Dodana klasa card-button dla wyglądu
                onClick={handleFollow}
            >
                + Obserwuj
            </button>
        </article>
    );
}

export default RecommendedFriendCard;