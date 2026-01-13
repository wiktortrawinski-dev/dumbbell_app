import React, { useState } from 'react'
import { useNavigate } from 'react-router-dom'
import { useWorkoutStore } from '../../store/workoutStore'

const SaveWorkoutPage = () => {
    const navigate = useNavigate()
    const { setWorkoutDetails, saveWorkout, clearWorkout } = useWorkoutStore()

    const [localName, setLocalName] = useState('')
    const [localDesc, setLocalDesc] = useState('')

    const handleSave = async () => {
        setWorkoutDetails(localName.trim() || "Untitled Workout", localDesc.trim())
        const success = await saveWorkout()
        if (success) {
            clearWorkout()
            navigate('/workouthistory')
        }
    }

    return (
        <div style={{
            maxWidth: '600px',
            margin: '2rem auto',
            padding: '2rem',
            fontFamily: 'system-ui, -apple-system, sans-serif',
            color: '#333'
        }}>
            <h1 style={{
                textAlign: 'center',
                color: '#646cff',
                marginBottom: '2rem',
                fontSize: '1.8rem'
            }}>
                Finish Workout
            </h1>

            <div style={{ display: 'flex', flexDirection: 'column', gap: '1.5rem' }}>
                <div>
                    <label style={{ display: 'block', marginBottom: '8px', fontWeight: '600', color: '#555' }}>
                        Workout Name
                    </label>
                    <input
                        type="text"
                        value={localName}
                        onChange={(e) => setLocalName(e.target.value)}
                        placeholder="e.g. Morning Push Day"
                        style={{
                            width: '100%',
                            padding: '12px',
                            borderRadius: '10px',
                            border: '2px solid #eee',
                            fontSize: '1rem',
                            boxSizing: 'border-box',
                            outline: 'none',
                            transition: 'border-color 0.2s'
                        }}
                        onFocus={(e) => e.target.style.borderColor = '#646cff'}
                        onBlur={(e) => e.target.style.borderColor = '#eee'}
                    />
                </div>

                <div>
                    <label style={{ display: 'block', marginBottom: '8px', fontWeight: '600', color: '#555' }}>
                        Notes & Description
                    </label>
                    <textarea
                        value={localDesc}
                        onChange={(e) => setLocalDesc(e.target.value)}
                        placeholder="How was it?"
                        style={{
                            width: '100%',
                            height: '120px',
                            padding: '12px',
                            borderRadius: '10px',
                            border: '2px solid #eee',
                            fontSize: '1rem',
                            boxSizing: 'border-box',
                            resize: 'vertical',
                            outline: 'none',
                            fontFamily: 'inherit'
                        }}
                        onFocus={(e) => e.target.style.borderColor = '#646cff'}
                        onBlur={(e) => e.target.style.borderColor = '#eee'}
                    ></textarea>
                </div>

                <div style={{ marginTop: '1rem', display: 'flex', flexDirection: 'column', gap: '10px' }}>
                    <button
                        onClick={handleSave}
                        style={{
                            width: '100%',
                            padding: '1rem',
                            backgroundColor: '#4caf50',
                            color: 'white',
                            border: 'none',
                            borderRadius: '12px',
                            fontSize: '1.1rem',
                            fontWeight: 'bold',
                            cursor: 'pointer',
                            boxShadow: '0 4px 12px rgba(76,175,80,0.2)',
                            transition: 'transform 0.1s'
                        }}
                        onMouseDown={(e) => e.target.style.transform = 'scale(0.98)'}
                        onMouseUp={(e) => e.target.style.transform = 'scale(1)'}
                    >
                        Save
                    </button>

                    <button
                        onClick={() => navigate(-1)}
                        style={{
                            width: '100%',
                            padding: '0.8rem',
                            backgroundColor: 'transparent',
                            color: '#888',
                            border: 'none',
                            fontSize: '0.9rem',
                            cursor: 'pointer',
                            textDecoration: 'underline'
                        }}
                    >
                        Go back to editing
                    </button>
                </div>
            </div>
        </div>
    )
}

export default SaveWorkoutPage