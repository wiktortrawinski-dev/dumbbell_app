import React, { useEffect } from 'react'
import { useNavigate } from 'react-router-dom'
import { useWorkoutStore } from '../../store/workoutStore'

const CreateWorkoutPage = () => {
    const navigate = useNavigate()
    const { exercises, secondsElapsed, startTimer, tick, clearWorkout } = useWorkoutStore()

    // Timer – uruchamiamy raz i co sekundę aktualizujemy
    useEffect(() => {
        startTimer()
        const interval = setInterval(() => tick(), 1000)
        return () => clearInterval(interval)
    }, [startTimer, tick])

    const formatTime = (s) => {
        const m = String(Math.floor(s / 60)).padStart(2, '0')
        const sec = String(s % 60).padStart(2, '0')
        return `${m}:${sec}`
    }

    return (
        <div style={{ maxWidth: '600px', margin: '0 auto', padding: '2rem', fontFamily: 'system-ui' }}>
            <h1 style={{ textAlign: 'center', color: '#646cff' }}>Twój trening</h1>

            <div style={{ textAlign: 'center', fontSize: '3.8rem', fontWeight: 'bold', color: '#646cff', margin: '2rem 0' }}>
                {formatTime(secondsElapsed)}
            </div>

            <div style={{ textAlign: 'center', margin: '2rem 0' }}>
                <button
                    onClick={() => navigate('/addexercise')}
                    style={{
                        padding: '1rem 3rem',
                        fontSize: '1.2rem',
                        backgroundColor: '#646cff',
                        color: 'white',
                        border: 'none',
                        borderRadius: '12px',
                        cursor: 'pointer',
                    }}
                >
                    + ADD EXERCISE
                </button>
            </div>

            <h2>exercises ({exercises.length})</h2>
            {exercises.length === 0 ? (
                <p style={{ textAlign: 'center', color: '#888', fontStyle: 'italic' }}>
                    Start your workout!!!
                </p>
            ) : (
                <ul style={{ padding: 0, listStyle: 'none' }}>
                    {exercises.map((ex) => (
                        <li
                            key={ex.tempId}
                            style={{
                                background: '#f0f2ff',
                                padding: '1.2rem',
                                margin: '0.8rem 0',
                                borderRadius: '12px',
                                boxShadow: '0 2px 8px rgba(0,0,0,0.1)',
                            }}
                        >
                            <strong style={{ color: '#646cff' }}>{ex.name}</strong>
                            <br />
                            <small style={{ color: '#666' }}>{ex.bodyPart || 'Całe ciało'}</small>
                        </li>
                    ))}
                </ul>
            )}


        </div>
    )
}

export default CreateWorkoutPage