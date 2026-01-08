import React, { useState } from 'react';
import { Link } from 'react-router-dom';
import HeartIcon from './HeartIcon';
import CommentIcon from './CommentIcon';

function WorkoutCard({ data }) {
    const [likes, setLikes] = useState(data.likes);
    const [isLiked, setIsLiked] = useState(data.liked);

    const [comments, setComments] = useState([]);
    const [showComments, setShowComments] = useState(false);
    const [commentCount, setCommentCount] = useState(data.comments);
    const [newCommentText, setNewCommentText] = useState('');
    const [loadingComments, setLoadingComments] = useState(false);

    const formatDuration = (seconds) => {
        if (!seconds) return null;
        const h = Math.floor(seconds / 3600);
        const m = Math.floor((seconds % 3600) / 60);

        if (h > 0) {
            return `${h}h ${m}m`;
        }
        return `${m}m`;
    };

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

    const toggleComments = () => {
        if (!showComments) {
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
        setShowComments(!showComments);
    };

    const handleAddComment = async () => {
        if (!newCommentText.trim()) return;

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

                setComments([...comments, newComment]);
                setCommentCount(prev => prev + 1);
                setNewCommentText('');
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
                <header>
                    <Link
                        to={`/profile/${data.userId}`}
                        style={{ textDecoration: 'none', color: 'inherit' }}
                    >
                        <span style={{fontWeight: 'bold', cursor: 'pointer'}}>{data.username}</span>
                    </Link>

                    <span style={{color: '#aaa', fontSize: '0.9rem'}}>
                        {new Date(data.date).toLocaleDateString()}
                        {data.duration > 0 && ` • ${formatDuration(data.duration)}`}
                    </span>
                </header>

                <h3>{data.title}</h3>
                <p>{data.notes}</p>

                <footer className='card-footer'>
                    <div className='action-button' onClick={handleLikeClick}>
                        <HeartIcon filled={isLiked} />
                        <span className="count">{likes}</span>
                    </div>

                    <div className='action-button' onClick={toggleComments}>
                        <CommentIcon />
                        <span className="count">{commentCount}</span>
                    </div>
                </footer>

                {showComments && (
                    <div style={{ marginTop: '16px', borderTop: '1px solid #3e4042', paddingTop: '12px' }}>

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

                        <div style={{ display: 'flex', gap: '8px', alignItems: 'center', width: '100%' }}>
                            <input
                                type="text"
                                placeholder="Napisz komentarz..."
                                value={newCommentText}
                                onChange={(e) => setNewCommentText(e.target.value)}
                                onKeyDown={(e) => e.key === 'Enter' && handleAddComment()}
                                style={{
                                    flex: 1,
                                    minWidth: 0,
                                    padding: '10px 14px',
                                    borderRadius: '20px',
                                    border: '1px solid #555',
                                    backgroundColor: '#3a3b3c',
                                    color: 'white',
                                    outline: 'none',
                                    fontSize: '0.95rem'
                                }}
                            />
                            <button
                                onClick={handleAddComment}
                                style={{
                                    flexShrink: 0,
                                    width: 'auto',
                                    backgroundColor: '#2D88FF',
                                    color: 'white',
                                    border: 'none',
                                    borderRadius: '20px',
                                    padding: '8px 16px',
                                    cursor: 'pointer',
                                    fontWeight: '600',
                                    whiteSpace: 'nowrap'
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