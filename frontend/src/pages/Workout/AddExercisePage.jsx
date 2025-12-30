import React, { useState, useEffect } from 'react'
import { useNavigate, useSearchParams } from 'react-router-dom'
import { useWorkoutStore } from '../../store/workoutStore'
import { useTemplateStore } from '../../store/templateStore'
const AddExercisePage = () => {
    const [exercises, setExercises] = useState([])
    const [loading, setLoading] = useState(true)
    const [searchParams] = useSearchParams()
    const navigate = useNavigate()


    const addExerciseToWorkout = useWorkoutStore((s) => s.addExercise)
    const addExerciseToTemplate = useTemplateStore((s) => s.addExerciseToTemplate)

    useEffect(() => {
        fetch('http://localhost:8080/api/exercise_definitions')
            .then((r) => r.json())
            .then((data) => {
                setExercises(data)
                setLoading(false)
            })
            .catch(() => setLoading(false))
    }, [])

    const handleAdd = (ex) => {
        const mode = searchParams.get('mode')

        if (mode === 'template') {
            addExerciseToTemplate(ex)
        } else {
            addExerciseToWorkout(ex)
        }

        navigate(-1)
    }

    if (loading) return <div style={{ textAlign: 'center', padding: '4rem', fontSize: '1.2rem' }}>Loading...</div>

    return (
        <div style={{ maxWidth: '700px', margin: '2rem auto', padding: '1rem' }}>
            <h1 style={{ textAlign: 'center', color: '#646cff', marginBottom: '2rem' }}>
                Choose exercise
            </h1>

            <div
                style={{
                    display: 'grid',
                    gridTemplateColumns: 'repeat(auto-fill, minmax(180px, 1fr))',
                    gap: '1rem',
                    margin: '2rem 0',
                }}
            >
                {exercises.map((ex) => (
                    <button
                        key={ex.exerciseDefinitionId}
                        onClick={() => handleAdd(ex)}
                        style={{
                            padding: '1.4rem',
                            borderRadius: '12px',
                            backgroundColor: '#646cff',
                            color: 'white',
                            border: 'none',
                            fontWeight: '600',
                            cursor: 'pointer',
                            transition: '0.2s',
                        }}
                        onMouseOver={(e) => (e.currentTarget.style.backgroundColor = '#535bf2')}
                        onMouseOut={(e) => (e.currentTarget.style.backgroundColor = '#646cff')}
                    >
                        {ex.name}
                        <br />
                        <small style={{ opacity: 0.9 }}>{ex.bodyPart || 'Full body'}</small>
                    </button>
                ))}
            </div>

            <div style={{ textAlign: 'center' }}>
                <button
                    onClick={() => navigate(-1)}
                    style={{
                        padding: '0.8rem 2rem',
                        background: '#999',
                        color: 'white',
                        border: 'none',
                        borderRadius: '8px',
                        cursor: 'pointer',
                    }}
                >
                    Cancel
                </button>
            </div>
        </div>
    )
}

export default AddExercisePage