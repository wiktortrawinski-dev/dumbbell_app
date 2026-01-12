import React, { useState } from 'react';
import { Link, useNavigate } from 'react-router-dom';
import HeartIcon from './HeartIcon';
import CommentIcon from './CommentIcon';

function WorkoutCard({ data }) {
    const navigate = useNavigate();
    const [likes, setLikes] = useState(data.likes);
    const [isLiked, setIsLiked] = useState(data.liked);

    const [comments, setComments] = useState([]);
    const [showComments, setShowComments] = useState(false);
    const [commentCount, setCommentCount] = useState(data.comments);
    const [newCommentText, setNewCommentText] = useState('');
    const [loadingComments, setLoadingComments] = useState(false);

    const handleCardClick = () => {
        navigate(`/workout/${data.workoutId}`, {
            state: { hideNotes: !data.notes }
        });
    };

    const formatDuration = (seconds) => {
        if (!seconds) return null;
        const h = Math.floor(seconds / 3600);
        const m = Math.floor((seconds % 3600) / 60);
        if (h > 0) return `${h}h ${m}m`;
        return `${m}m`;
    };

    const handleLikeClick = async (e) => {
        e.stopPropagation();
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
                    headers: { 'Authorization': `Bearer ${token}`, 'Content-Type': 'application/json' }
                });
            } else {
                response = await fetch(`http://localhost:8080/api/likes/workout/${data.workoutId}`, {
                    method: 'DELETE',
                    headers: { 'Authorization': `Bearer ${token}`, 'Content-Type': 'application/json' }
                });
            }
            if (!response.ok) throw new Error('Błąd serwera');
        } catch (error) {
            setIsLiked(previousLikedState);
            setLikes(previousLikesCount);
        }
    };

    const toggleComments = (e) => {
        e.stopPropagation();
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
            .catch(() => setLoadingComments(false));
        }
        setShowComments(!showComments);
    };

    const handleAddComment = async (e) => {
        if (e) e.stopPropagation();
        if (!newCommentText.trim()) return;

        const token = localStorage.getItem('authToken');
        try {
            const response = await fetch(`http://localhost:8080/api/comments/workout/${data.workoutId}`, {
                method: 'POST',
                headers: { 'Authorization': `Bearer ${token}`, 'Content-Type': 'application/json' },
                body: JSON.stringify({ text: newCommentText })
            });

            if (response.ok) {
                const newComment = await response.json();
                setComments([...comments, newComment]);
                setCommentCount(prev => prev + 1);
                setNewCommentText('');
            }
        } catch (err) {
            console.error("Błąd sieci:", err);
        }
    };

    const renderAvatar = () => {
        if (data.profilePictureUrl) {
            return <img src={data.profilePictureUrl} alt="Avatar" className="avatar-small" />;
        }
        return (
            <div className="avatar-small" style={{ display: 'flex', justifyContent: 'center', alignItems: 'center', color: '#fff', fontSize: '1rem', fontWeight: 'bold' }}>
                {data.username ? data.username.charAt(0).toUpperCase() : '?'}
            </div>
        );
    };

    return (
        <div style={{ marginBottom: '16px' }}>
            <article
                className={'workout-card'}
                onClick={handleCardClick}
                style={{
                    cursor: 'pointer',
                    padding: '16px',
                    display: 'flex',
                    flexDirection: 'column',
                    position: 'relative'
                }}
            >

                <div style={{
                    display: 'flex',
                    justifyContent: 'space-between',
                    alignItems: 'flex-start',
                    marginBottom: '8px'
                }}>
                    <div style={{ flex: 1, display: 'flex', alignItems: 'center' }}>
                        {!data.notes && (
                            <>
                                <Link
                                    to={`/profile/${data.userId}`}
                                    onClick={(e) => e.stopPropagation()}
                                    style={{ textDecoration: 'none', display: 'block' }}
                                >
                                    {renderAvatar()}
                                </Link>

                                <Link
                                    to={`/profile/${data.userId}`}
                                    onClick={(e) => {
                                        e.stopPropagation();
                                    }}
                                    style={{
                                        textDecoration: 'none',
                                        color: 'inherit',
                                        position: 'relative',
                                        zIndex: 2
                                    }}
                                >
                                    <span style={{ fontWeight: 'bold', fontSize: '1rem' }}>{data.username}</span>
                                </Link>
                            </>
                        )}
                    </div>

                    <div style={{ textAlign: 'right', color: '#aaa', fontSize: '0.85rem', lineHeight: '1.2' }}>
                        <div>
                            {new Date(data.date).toLocaleDateString()} o {new Date(data.date).toLocaleTimeString([], { hour: '2-digit', minute: '2-digit' })}
                        </div>
                        {data.duration > 0 && (
                            <div style={{ fontSize: '0.75rem', color: '#888', marginTop: '2px' }}>
                                Duration: {formatDuration(data.duration)}
                            </div>
                        )}
                    </div>
                </div>

                <div style={{ textAlign: 'left' }}>
                    <h3 style={{ margin: '0', fontSize: '1.2rem', lineHeight: '1.2' }}>{data.title}</h3>
                    {data.notes && (
                        <p style={{ margin: '6px 0 0 0', color: '#ccc', fontSize: '0.95rem' }}>{data.notes}</p>
                    )}
                </div>

                <footer className='card-footer' style={{ marginTop: '16px' }}>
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
                    <div
                        onClick={(e) => e.stopPropagation()}
                        style={{ marginTop: '16px', borderTop: '1px solid #3e4042', paddingTop: '12px' }}
                    >
                        <div style={{ maxHeight: '300px', overflowY: 'auto', marginBottom: '12px' }}>
                            {loadingComments && <p style={{fontSize: '0.9rem', color: '#aaa'}}>Ładowanie...</p>}
                            {!loadingComments && comments.length === 0 && (
                                <p style={{fontSize: '0.9rem', color: '#aaa'}}>Brak komentarzy.</p>
                            )}
                            {comments.map(comment => (
                                <div key={comment.commentId} style={{ marginBottom: '8px', padding: '8px', backgroundColor: '#3a3b3c', borderRadius: '8px' }}>
                                    <div style={{ display: 'flex', justifyContent: 'space-between', marginBottom: '4px' }}>
                                        <span style={{ fontWeight: 'bold', fontSize: '0.85rem' }}>{comment.username}</span>
                                        <span style={{ fontSize: '0.7rem', color: '#aaa' }}>
                                            {new Date(comment.createdAt).toLocaleString()}
                                        </span>
                                    </div>
                                    <p style={{ margin: 0, fontSize: '0.9rem' }}>{comment.text}</p>
                                </div>
                            ))}
                        </div>

                        <div style={{ display: 'flex', gap: '8px', alignItems: 'center' }}>
                            <input
                                type="text"
                                placeholder="Write Comment..."
                                value={newCommentText}
                                onClick={(e) => e.stopPropagation()}
                                onChange={(e) => setNewCommentText(e.target.value)}
                                onKeyDown={(e) => e.key === 'Enter' && handleAddComment(e)}
                                style={{
                                    flex: 1, padding: '10px 14px', borderRadius: '20px',
                                    border: '1px solid #555', backgroundColor: '#3a3b3c', color: 'white',
                                    outline: 'none', fontSize: '0.9rem'
                                }}
                            />
                            <button
                                onClick={handleAddComment}
                                style={{
                                    backgroundColor: '#2D88FF', color: 'white', border: 'none',
                                    borderRadius: '20px', padding: '8px 16px', cursor: 'pointer', fontWeight: '600'
                                }}
                            >
                                Send
                            </button>
                        </div>
                    </div>
                )}
            </article>
        </div>
    );
}

export default WorkoutCard;