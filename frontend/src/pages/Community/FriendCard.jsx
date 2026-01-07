import React, { useState } from 'react';

function FriendCard({ data }) {
    const [isRemoved, setIsRemoved] = useState(false);

    const handleUnfollow = () => {
        const token = localStorage.getItem('authToken');

        // Pytamy dla pewności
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
                // Jeśli sukces, ukrywamy kartę
                setIsRemoved(true);
            } else {
                alert("Błąd podczas usuwania ze znajomych.");
            }
        })
        .catch(err => console.error("Błąd sieci:", err));
    };

    // Jeśli usunięto, nie renderuj nic (karta znika)
    if (isRemoved) return null;

    return (
        <div>
            <article className="friend-card">
                <span>{data.userName}</span>
                <button 
                    className="unfollow-button card-button" // Dodana klasa card-button
                    onClick={handleUnfollow}
                >
                    Unfollow
                </button>
            </article>
        </div>
    );
}

export default FriendCard;