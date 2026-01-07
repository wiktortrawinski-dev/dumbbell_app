import React, { useState } from 'react';
import HeartIcon from './HeartIcon';
import CommentIcon from './CommentIcon';

function WorkoutCard({ data }) {
    // --- STANY ---
    // Lajki
    const [likes, setLikes] = useState(data.likes);
    const [isLiked, setIsLiked] = useState(data.liked);

    // Komentarze
    const [comments, setComments] = useState([]);          // Lista pobranych komentarzy
    const [showComments, setShowComments] = useState(false); // Czy sekcja jest rozwinięta
    const [commentCount, setCommentCount] = useState(data.comments); // Licznik komentarzy
    const [newCommentText, setNewCommentText] = useState(''); // Treść nowego komentarza
    const [loadingComments, setLoadingComments] = useState(false);

    // --- OBSŁUGA LAJKÓW (Bez zmian) ---
    const handleLikeClick = async () => {
        const previousLikedState = isLiked;
        const previousLikesCount = likes;

        setIsLiked(!previousLikedState);
        setLikes(previousLikedState ? previousLikesCount - 1 : previousLikesCount + 1);

        const token = localStorage.getItem('authToken');

        try {
            let response;
            if (!previousLikedState) {
                response = await fetch(`http://localhost:8080/api/likes/workout/${data.workoutId}`, {
                    method: 'POST',
                    headers: {
                        'Authorization': `Bearer ${token}`,
                        'Content-Type': 'application/json'
                    }
                });
            } else {
                response = await fetch(`http://localhost:8080/api/likes/workout/${data.workoutId}`, {
                    method: 'DELETE',
                    headers: {
                        'Authorization': `Bearer ${token}`,
                        'Content-Type': 'application/json'
                    }
                });
            }

            if (!response.ok) throw new Error('Błąd serwera przy lajkowaniu');

        } catch (error) {
            console.error("Błąd lajkowania:", error);
            setIsLiked(previousLikedState);
            setLikes(previousLikesCount);
        }
    };

    // --- OBSŁUGA KOMENTARZY ---

    // 1. Pobieranie komentarzy po kliknięciu w ikonę
    const toggleComments = () => {
        if (!showComments) {
            // Jeśli otwieramy, to pobierz dane
            setLoadingComments(true);
            const token = localStorage.getItem('authToken');

            fetch(`http://localhost:8080/api/comments/workout/${data.workoutId}`, {
                headers: { 'Authorization': `Bearer ${token}` }
            })
            .then(res => res.json())
            .then(fetchedComments => {
                setComments(fetchedComments);
                setLoadingComments(false);
            })
            .catch(err => {
                console.error("Błąd pobierania komentarzy:", err);
                setLoadingComments(false);
            });
        }
        // Przełącz widoczność
        setShowComments(!showComments);
    };

    // 2. Dodawanie nowego komentarza
    const handleAddComment = async () => {
        if (!newCommentText.trim()) return; // Nie wysyłaj pustych

        const token = localStorage.getItem('authToken');

        try {
            const response = await fetch(`http://localhost:8080/api/comments/workout/${data.workoutId}`, {
                method: 'POST',
                headers: {
                    'Authorization': `Bearer ${token}`,
                    'Content-Type': 'application/json'
                },
                body: JSON.stringify({ text: newCommentText })
            });

            if (response.ok) {
                const newComment = await response.json();

                // Aktualizuj stan: dodaj nowy komentarz na koniec listy + zwiększ licznik
                setComments([...comments, newComment]);
                setCommentCount(prev => prev + 1);
                setNewCommentText(''); // Wyczyść pole
            } else {
                alert("Nie udało się dodać komentarza.");
            }
        } catch (err) {
            console.error("Błąd sieci:", err);
        }
    };

    return (
        <div>
            <article className={'workout-card'}>
                {/* --- NAGŁÓWEK KARTY --- */}
                <header>
                    <span style={{fontWeight: 'bold'}}>{data.username}</span>
                    <span style={{color: '#aaa', fontSize: '0.9rem'}}>
                        {new Date(data.date).toLocaleDateString()}
                    </span>
                </header>

                <h3>{data.title}</h3>
                <p>{data.notes}</p>

                {/* --- STOPKA (Przyciski) --- */}
                <footer className='card-footer'>
                    <div className='action-button' onClick={handleLikeClick}>
                        <HeartIcon filled={isLiked} />
                        <span className="count">{likes}</span>
                    </div>

                    {/* Kliknięcie tutaj otwiera sekcję komentarzy */}
                    <div className='action-button' onClick={toggleComments}>
                        <CommentIcon />
                        <span className="count">{commentCount}</span>
                    </div>
                </footer>

                {/* --- SEKCJA KOMENTARZY (Rozwijana) --- */}
                {showComments && (
                    <div style={{ marginTop: '16px', borderTop: '1px solid #3e4042', paddingTop: '12px' }}>

                        {/* Lista komentarzy */}
                        <div style={{ maxHeight: '300px', overflowY: 'auto', marginBottom: '12px' }}>
                            {loadingComments && <p style={{fontSize: '0.9rem', color: '#aaa'}}>Ładowanie...</p>}

                            {!loadingComments && comments.length === 0 && (
                                <p style={{fontSize: '0.9rem', color: '#aaa'}}>Brak komentarzy. Bądź pierwszy!</p>
                            )}

                            {comments.map(comment => (
                                <div key={comment.commentId} style={{ marginBottom: '8px', padding: '8px', backgroundColor: '#3a3b3c', borderRadius: '8px' }}>
                                    <div style={{ display: 'flex', justifyContent: 'space-between', marginBottom: '4px' }}>
                                        <span style={{ fontWeight: 'bold', fontSize: '0.9rem' }}>{comment.username}</span>
                                        <span style={{ fontSize: '0.75rem', color: '#aaa' }}>
                                            {new Date(comment.createdAt).toLocaleString()}
                                        </span>
                                    </div>
                                    <p style={{ margin: 0, fontSize: '0.95rem' }}>{comment.text}</p>
                                </div>
                            ))}
                        </div>

                        {/* Input do dodawania */}
                        <div style={{ display: 'flex', gap: '8px', alignItems: 'center', width: '100%' }}>
                            <input
                                type="text"
                                placeholder="Napisz komentarz..."
                                value={newCommentText}
                                onChange={(e) => setNewCommentText(e.target.value)}
                                onKeyDown={(e) => e.key === 'Enter' && handleAddComment()}
                                style={{
                                    flex: 1,                  // TO JEST KLUCZ: Input zajmuje całe wolne miejsce
                                    minWidth: 0,              // Zapobiega "wypychaniu" flexboxa
                                    padding: '10px 14px',     // Trochę większy padding dla wygody
                                    borderRadius: '20px',
                                    border: '1px solid #555', // Lekka ramka, żeby było widać input
                                    backgroundColor: '#3a3b3c',
                                    color: 'white',
                                    outline: 'none',
                                    fontSize: '0.95rem'
                                }}
                            />
                            <button
                                onClick={handleAddComment}
                                style={{
                                    flexShrink: 0,            // Przycisk nie może się skurczyć
                                    width: 'auto',            // Przycisk ma szerokość tekstu "Wyślij"
                                    backgroundColor: '#2D88FF',
                                    color: 'white',
                                    border: 'none',
                                    borderRadius: '20px',     // Też zaokrąglony
                                    padding: '8px 16px',
                                    cursor: 'pointer',
                                    fontWeight: '600',
                                    whiteSpace: 'nowrap'      // Tekst w przycisku nie będzie się łamał
                                }}
                            >
                                Wyślij
                            </button>
                        </div>
                    </div>
                )}
            </article>
        </div>
    );
}

export default WorkoutCard;