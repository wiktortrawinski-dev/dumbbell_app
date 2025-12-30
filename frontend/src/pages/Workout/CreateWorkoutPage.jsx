import React, { useEffect, useState } from 'react'
import { useNavigate } from 'react-router-dom'
import { useWorkoutStore } from '../../store/workoutStore'

const CreateWorkoutPage = () => {
    const navigate = useNavigate()
    const { exercises, secondsElapsed, startTimer, tick, addSet, clearWorkout, removeSet, removeExercise } = useWorkoutStore()


    const [currentReps, setCurrentReps] = useState({})
    const [currentWeight, setCurrentWeight] = useState({})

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
        <div style={{ maxWidth: '700px', margin: '0 auto', padding: '2rem', fontFamily: 'system-ui' }}>
            <h1 style={{ textAlign: 'center', color: '#646cff' }}>YOUR WOKOUT</h1>

            <div style={{ textAlign: 'center', fontSize: '3.8rem', fontWeight: 'bold', color: '#646cff' }}>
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
                    + Add exercise
                </button>
            </div>

            {exercises.length === 0 ? (
                <p style={{ textAlign: 'center', color: '#888' }}>Start your workout!!!</p>
            ) : (
                <div>
                    {exercises.map((ex) => (
                        <div
                            key={ex.tempId}
                            style={{
                                background: '#f8f9ff',
                                padding: '1.5rem',
                                margin: '1.5rem 0',
                                borderRadius: '16px',
                                boxShadow: '0 4px 12px rgba(0,0,0,0.1)',
                                position: 'relative',
                            }}
                        >
                        <button
                                    onClick={() => removeExercise(ex.tempId)}
                                    style={{
                                        position: 'absolute',
                                        top: '10px',
                                        right: '10px',
                                        background: 'none',
                                        border: 'none',
                                        color: '#aaa',
                                        cursor: 'pointer',
                                        fontSize: '1.2rem',
                                        padding: '5px',
                                        lineHeight: '1'
                                    }}
                                    onMouseOver={(e) => e.target.style.color = '#ff4444'}
                                    onMouseOut={(e) => e.target.style.color = '#aaa'}
                                >
                                    ×
                                </button>
                            <h3 style={{ margin: '0 0 1rem 0', color: '#646cff' }}>
                                {ex.name} <small style={{ opacity: 0.7 }}>({ex.bodyPart || 'Full body'})</small>
                            </h3>


                            {ex.sets.length > 0 ? (
                                <table style={{ width: '100%', marginBottom: '1rem', borderCollapse: 'collapse' }}>
                                    <thead>
                                        <tr style={{ textAlign: 'left', color: '#888', borderBottom: '1px solid #eee', fontSize: '0.9rem' }}>
                                            <th style={{ padding: '0.5rem', fontWeight: '500' }}>set</th>
                                            <th style={{ padding: '0.5rem', fontWeight: '500' }}>reps</th>
                                            <th style={{ padding: '0.5rem', fontWeight: '500' }}>weight (kg)</th>
                                            <th style={{ width: '40px' }}></th>
                                        </tr>
                                    </thead>
                                    <tbody>
                                        {ex.sets.map((set, i) => (
                                            <tr key={i} style={{ borderBottom: '1px solid #f0f0f0' }}>
                                                <td style={{ padding: '0.8rem 0.5rem', fontWeight: 'bold', color: '#646cff' }}>{i + 1}</td>
                                                <td style={{ padding: '0.8rem 0.5rem' }}>{set.reps}</td>
                                                <td style={{ padding: '0.8rem 0.5rem' }}>{set.weight}</td>
                                                <td style={{ padding: '0.8rem 0.5rem', textAlign: 'right' }}>
                                                    <button
                                                        onClick={() => removeSet(ex.tempId, i)}
                                                        style={{
                                                            background: '#ffebee',
                                                            color: '#ff4444',
                                                            border: 'none',
                                                            borderRadius: '50%',
                                                            width: '28px',
                                                            height: '28px',
                                                            cursor: 'pointer',
                                                            display: 'flex',
                                                            alignItems: 'center',
                                                            justifyContent: 'center',
                                                            fontSize: '1.2rem',
                                                            transition: 'background 0.2s'
                                                        }}
                                                        onMouseOver={(e) => e.target.style.background = '#ffcdd2'}
                                                        onMouseOut={(e) => e.target.style.background = '#ffebee'}
                                                    >
                                                        ×
                                                    </button>
                                                </td>
                                            </tr>
                                        ))}
                                    </tbody>
                                </table>
                            ) : (
                                <p style={{ color: '#999', fontStyle: 'italic', padding: '1rem 0' }}>0 sets done</p>
                            )}



                            <div style={{ display: 'flex', gap: '0.8rem', alignItems: 'center', marginTop: '1rem', flexWrap: 'wrap' }}>
                                <input
                                    type="number"
                                    min="1"
                                    placeholder="reps"
                                    value={currentReps[ex.tempId] || ''}
                                    onChange={(e) => setCurrentReps(prev => ({ ...prev, [ex.tempId]: e.target.value }))}
                                    style={{
                                        width: '90px',
                                        padding: '0.6rem',
                                        borderRadius: '8px',
                                        border: '2px solid #ddd',
                                        fontSize: '1rem',
                                        textAlign: 'center'
                                    }}
                                />
                                <span style={{ fontSize: '1.4rem', fontWeight: 'bold' }}>×</span>
                                <input
                                    type="number"
                                    min="0"
                                    placeholder="weight"
                                    value={currentWeight[ex.tempId] || ''}
                                    onChange={(e) => setCurrentWeight(prev => ({ ...prev, [ex.tempId]: e.target.value }))}
                                    style={{
                                        width: '110px',
                                        padding: '0.6rem',
                                        borderRadius: '8px',
                                        border: '2px solid #ddd',
                                        fontSize: '1rem',
                                        textAlign: 'center'
                                    }}
                                />
                                <button
                                    onClick={() => {

                                        const repsRaw = currentReps[ex.tempId] || ''
                                        const weightRaw = currentWeight[ex.tempId] || ''


                                        const reps = repsRaw === '' ? 0 : parseInt(repsRaw) || 0
                                        const weight = weightRaw === '' ? 0 : parseFloat(weightRaw) || 0


                                        if (reps > 0) {
                                            addSet(ex.tempId, reps, weight)


                                            setCurrentReps(prev => ({ ...prev, [ex.tempId]: '' }))
                                            setCurrentWeight(prev => ({ ...prev, [ex.tempId]: '' }))
                                        }
                                    }}
                                    style={{
                                        padding: '0.6rem 1.2rem',
                                        backgroundColor: '#646cff',
                                        color: 'white',
                                        border: 'none',
                                        borderRadius: '8px',
                                        cursor: 'pointer',
                                        fontWeight: 'bold',
                                        fontSize: '1rem',
                                        boxShadow: '0 2px 8px rgba(100,108,255,0.3)'
                                    }}
                                >
                                    + Add Set
                                </button>
                            </div>
                        </div>
                    ))}
                </div>
            )}

            {exercises.length > 0 && (
                <div style={{ textAlign: 'center', marginTop: '3rem' }}>
                    <button
                        onClick={() => {

                            navigate('/saveworkout');

                        }}
                        style={{
                            background: '#4caf50',
                            color: 'white',
                            padding: '1rem 2.5rem',
                            border: 'none',
                            borderRadius: '12px',
                            fontSize: '1.1rem',
                            fontWeight: 'bold',
                            cursor: 'pointer',
                            boxShadow: '0 4px 12px rgba(76,175,80,0.3)'
                        }}
                    >
                        Save workout
                    </button>

                </div>
            )}
        <button
                                onClick={() => confirm('Are you sure you want to abandon your workout?') && clearWorkout()}
                                style={{ background: '#ff4444', color: 'white', padding: '1rem 2rem', border: 'none', borderRadius: '12px' }}
                            >
                                Cancel Workout
        </button>
        <button
            onClick={() => navigate('/templates')}
            style={{
                background: '#4a4a4a',
                color: 'white',
                padding: '1rem 2rem',
                border: 'none',
                borderRadius: '12px',
                cursor: 'pointer',
                fontWeight: 'bold',
                fontSize: '1rem',
                marginTop: '1rem'
            }}
        >
            Load workout from template
        </button>
        </div>
    )
}

export default CreateWorkoutPage