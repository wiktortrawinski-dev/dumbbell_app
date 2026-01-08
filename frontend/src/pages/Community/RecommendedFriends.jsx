import React, { useState } from 'react';
import RecommendedFriendCard from './RecommendedFriendCard';

function RecommendedFriends({ data }) {
    const [searchTerm, setSearchTerm] = useState('');

    const filteredData = (data || []).filter(user =>
        user.userName.toLowerCase().includes(searchTerm.toLowerCase())
    );

    return (
        <div className="friends-list">
            <h3 style={{ fontSize: '24px', color: 'white', marginBottom: '16px', fontWeight: 'bold' }}>
                Proponowani dla Ciebie
            </h3>

            <input
                type="text"
                placeholder="Szukaj osób..."
                className="search-input"
                value={searchTerm}
                onChange={(e) => setSearchTerm(e.target.value)}
            />

            {filteredData.map(user => (
                <RecommendedFriendCard key={user.userId} data={user} />
            ))}

            {filteredData.length === 0 && (
                <p style={{color: '#888', textAlign: 'center'}}>
                    {searchTerm ? "Nie znaleziono pasujących osób." : "Brak propozycji."}
                </p>
            )}
        </div>
    );
}

export default RecommendedFriends;