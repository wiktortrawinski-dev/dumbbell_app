import React, { useState, useEffect } from 'react'
import { useNavigate, useSearchParams } from 'react-router-dom'
import { useWorkoutStore } from '../../store/workoutStore'
import { useTemplateStore } from '../../store/templateStore'

const AddExercisePage = () => {
    const [exercises, setExercises] = useState([])
    const [loading, setLoading] = useState(true)
    const [searchParams] = useSearchParams()
    const navigate = useNavigate()

    // Stan dla okna wideo
    const [activeVideo, setActiveVideo] = useState(null);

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


    const getEmbedUrl = (url) => {
        if (!url) return null;
        const regExp = /^.*(youtu.be\/|v\/|u\/\w\/|embed\/|watch\?v=|&v=)([^#&?]*).*/;
        const match = url.match(regExp);
        return (match && match[2].length === 11)
            ? `https://www.youtube.com/embed/${match[2]}`
            : url;
    };

    const handleAdd = (ex) => {
        const mode = searchParams.get('mode')
        if (mode === 'template') {
            addExerciseToTemplate(ex)
        } else {
            addExerciseToWorkout(ex)
        }
        navigate(-1)
    }

    if (loading) return <div style={{ textAlign: 'center', padding: '4rem' }}>Loading...</div>

    return (
        <div style={{ maxWidth: '700px', margin: '2rem auto', padding: '1rem' }}>
            <h1 style={{ textAlign: 'center', color: '#646cff', marginBottom: '2rem' }}>
                Choose exercise
            </h1>

            <div style={{
                display: 'grid',
                gridTemplateColumns: 'repeat(auto-fill, minmax(180px, 1fr))',
                gap: '1rem',
                margin: '2rem 0',
            }}>
                {exercises.map((ex) => (
                    <div key={ex.exerciseDefinitionId} style={{ position: 'relative' }}>
                        <button
                            onClick={() => handleAdd(ex)}
                            style={{
                                width: '100%',
                                padding: '1.4rem',
                                borderRadius: '12px',
                                backgroundColor: '#646cff',
                                color: 'white',
                                border: 'none',
                                fontWeight: '600',
                                cursor: 'pointer',
                                height: '100px'
                            }}
                        >
                            {ex.name}
                            <br />
                            <small style={{ opacity: 0.9 }}>{ex.bodyPart || 'Full body'}</small>
                        </button>

                        {ex.videoUrl && (
                            <div
                                onClick={(e) => {
                                    e.stopPropagation();
                                    setActiveVideo(getEmbedUrl(ex.videoUrl));
                                }}
                                style={{
                                    position: 'absolute',
                                    top: '8px',
                                    right: '8px',
                                    backgroundColor: 'rgba(255, 255, 255, 0.3)',
                                    borderRadius: '50%',
                                    width: '30px',
                                    height: '30px',
                                    display: 'flex',
                                    alignItems: 'center',
                                    justifyContent: 'center',
                                    cursor: 'pointer',
                                    fontSize: '14px',
                                    zIndex: 5
                                }}
                            >
                                ▶️
                            </div>
                        )}
                    </div>
                ))}
            </div>

            {/* MODAL DO WIDEO */}
            {activeVideo && (
                <div
                    onClick={() => setActiveVideo(null)}
                    style={{
                        position: 'fixed',
                        top: 0, left: 0, width: '100%', height: '100%',
                        backgroundColor: 'rgba(0,0,0,0.8)',
                        display: 'flex',
                        alignItems: 'center',
                        justifyContent: 'center',
                        zIndex: 1000,
                        padding: '20px'
                    }}
                >
                    <div
                        onClick={(e) => e.stopPropagation()}
                        style={{
                            width: '100%',
                            maxWidth: '560px',
                            position: 'relative',
                            backgroundColor: '#000',
                            borderRadius: '12px',
                            overflow: 'hidden'
                        }}
                    >
                        <button
                            onClick={() => setActiveVideo(null)}
                            style={{
                                position: 'absolute',
                                top: '-40px',
                                right: '0',
                                background: 'none',
                                border: 'none',
                                color: 'white',
                                fontSize: '20px',
                                cursor: 'pointer'
                            }}
                        >
                            Close ✕
                        </button>
                        <div style={{ position: 'relative', paddingBottom: '56.25%', height: 0 }}>
                            <iframe
                                src={activeVideo}
                                style={{
                                    position: 'absolute',
                                    top: 0, left: 0, width: '100%', height: '100%'
                                }}
                                frameBorder="0"
                                allow="accelerometer; autoplay; clipboard-write; encrypted-media; gyroscope; picture-in-picture"
                                allowFullScreen
                            ></iframe>
                        </div>
                    </div>
                </div>
            )}

            <div style={{ textAlign: 'center' }}>
                <button onClick={() => navigate(-1)} style={{ padding: '0.8rem 2rem', borderRadius: '8px', border: 'none', cursor: 'pointer' }}>
                    Cancel
                </button>
            </div>
        </div>
    )
}

export default AddExercisePage