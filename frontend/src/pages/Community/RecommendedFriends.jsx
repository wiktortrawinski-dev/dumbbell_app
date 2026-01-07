import React, { useState } from 'react';
import RecommendedFriendCard from './RecommendedFriendCard';

function RecommendedFriends({ data }) {
    // 1. Stan do przechowywania tekstu z inputa
    const [searchTerm, setSearchTerm] = useState('');

    // 2. Filtrowanie danych w locie
    // Jeśli data jest null/undefined, używamy pustej tablicy []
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
                // 3. Podpięcie inputa pod stan
                value={searchTerm}
                onChange={(e) => setSearchTerm(e.target.value)}
            />

            {/* 4. Mapujemy po PRZEFILTROWANEJ liście */}
            {filteredData.map(user => (
                <RecommendedFriendCard key={user.userId} data={user} />
            ))}

            {/* Wyświetl komunikat, jeśli po filtrowaniu lista jest pusta */}
            {filteredData.length === 0 && (
                <p style={{color: '#888', textAlign: 'center'}}>
                    {searchTerm ? "Nie znaleziono pasujących osób." : "Brak propozycji."}
                </p>
            )}
        </div>
    );
}

export default RecommendedFriends;