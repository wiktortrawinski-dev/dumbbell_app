import React, { useState } from 'react';
import FriendCard from './FriendCard';

function FriendCards({ data }) {
    // 1. Stan dla wyszukiwarki znajomych
    const [searchTerm, setSearchTerm] = useState('');

    // 2. Logika filtrowania
    const filteredFriends = (data || []).filter(friend =>
        friend.userName.toLowerCase().includes(searchTerm.toLowerCase())
    );

    return (
        <div className='friend-list'>
            <h3 style={{
                fontSize: '24px',
                color: 'white',
                marginBottom: '16px',
                fontWeight: 'bold',
                textAlign: 'center'
            }}>
                Twoi znajomi
            </h3>

            <input
                type="text"
                placeholder="Szukaj znajomych..."
                className="search-input"
                // 3. Podpięcie inputa
                value={searchTerm}
                onChange={(e) => setSearchTerm(e.target.value)}
            />

            {/* 4. Wyświetlanie przefiltrowanej listy */}
            {filteredFriends.map(friend => (
                <FriendCard key={friend.userId} data={friend}/>
            ))}

            {/* Komunikat o braku wyników */}
            {filteredFriends.length === 0 && (
                <p style={{color: '#888', textAlign: 'center'}}>
                    {searchTerm ? "Nie znaleziono znajomego." : "Brak znajomych."}
                </p>
            )}
        </div>
    );
}

export default FriendCards;