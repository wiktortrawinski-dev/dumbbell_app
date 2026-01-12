import React, { useState } from 'react';
import FriendCard from './FriendCard';

function FriendCards({ data }) {
    const [searchTerm, setSearchTerm] = useState('');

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
                Your Friends
            </h3>

            <input
                type="text"
                placeholder="Szukaj znajomych..."
                className="search-input"
                value={searchTerm}
                onChange={(e) => setSearchTerm(e.target.value)}
            />

            {filteredFriends.map(friend => (
                <FriendCard key={friend.userId} data={friend}/>
            ))}

            {filteredFriends.length === 0 && (
                <p style={{color: '#888', textAlign: 'center'}}>
                    {searchTerm ? "Nie znaleziono znajomego." : "Brak znajomych."}
                </p>
            )}
        </div>
    );
}

export default FriendCards;