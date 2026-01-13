import React, { useEffect, useState } from 'react';
import { useNavigate } from 'react-router-dom';
import TemplateService from "../../services/TemplateService";
import { useWorkoutStore } from '../../store/workoutStore'

const TemplatesPage = () => {
    const navigate = useNavigate();
    const [templates, setTemplates] = useState([]);
    const [loading, setLoading] = useState(true);
    const addExerciseToWorkout = useWorkoutStore((s) => s.addExercise)

    const handleUseTemplate = (template) => {
        useWorkoutStore.getState().clearWorkout();
        template.exercises.forEach(ex => {
            addExerciseToWorkout({
                exerciseDefinitionId: ex.exerciseId,
                name: ex.exerciseName,
                bodyPart: ex.bodyPart,
                sets: []
            });
        });
        navigate('/createworkout');
    };

    useEffect(() => {
        const fetchTemplates = async () => {
            try {
                const data = await TemplateService.getAllTemplates();
                setTemplates(data);
            } catch (error) {
                console.error("Error fetching templates:", error);
            } finally {
                setLoading(false);
            }
        };
        fetchTemplates();
    }, []);

    if (loading) return (
        <div style={{ textAlign: 'center', marginTop: '50px', color: '#fff' }}>
            Loading...
        </div>
    );

    return (
        <div style={{ maxWidth: '800px', margin: '0 auto', padding: '2rem', fontFamily: 'system-ui, -apple-system, sans-serif' }}>


            <div style={{ display: 'flex', justifyContent: 'space-between', alignItems: 'center', marginBottom: '2.5rem' }}>
                <h1 style={{
                    color: '#ffffff',
                    margin: 0,
                    fontSize: '2.2rem',
                    fontWeight: '800',
                    letterSpacing: '-0.5px'
                }}>
                    Workout Templates
                </h1>
                {templates.length > 0 && (
                    <button
                        onClick={() => navigate('/templates/create')}
                        style={{
                            padding: '0.7rem 1.2rem',
                            backgroundColor: '#646cff',
                            color: 'white',
                            border: 'none',
                            borderRadius: '10px',
                            cursor: 'pointer',
                            fontWeight: 'bold',
                            boxShadow: '0 4px 10px rgba(100, 108, 255, 0.3)'
                        }}
                    >
                        + Add New
                    </button>
                )}
            </div>

            {templates.length === 0 ? (
                <div style={{
                    background: 'rgba(255, 255, 255, 0.05)',
                    padding: '4rem 2rem',
                    borderRadius: '24px',
                    border: '2px dashed rgba(255, 255, 255, 0.2)',
                    textAlign: 'center'
                }}>
                    <p style={{ color: '#b3b3b3', marginBottom: '2rem', fontSize: '1.1rem' }}>
                        You don't have any templates yet.
                    </p>
                    <button
                        onClick={() => navigate('/templates/create')}
                        style={{
                            padding: '1rem 2.5rem',
                            backgroundColor: '#646cff',
                            color: 'white',
                            border: 'none',
                            borderRadius: '14px',
                            cursor: 'pointer',
                            fontWeight: 'bold',
                            fontSize: '1rem'
                        }}
                    >
                        + Create Your First Template
                    </button>
                </div>
            ) : (
                <div style={{ display: 'grid', gap: '1.2rem' }}>
                    {templates.map((template) => (
                        <div
                            key={template.id}
                            style={{
                                padding: '1.5rem',
                                background: 'white',
                                borderRadius: '16px',
                                boxShadow: '0 4px 15px rgba(0,0,0,0.1)',
                                border: '1px solid #f0f0f0',
                                display: 'flex',
                                justifyContent: 'space-between',
                                alignItems: 'center'
                            }}
                        >
                            <div style={{ flex: 1, paddingRight: '1.5rem' }}>
                                <h3 style={{ margin: '0 0 0.6rem 0', color: '#1a1a1a', fontSize: '1.2rem' }}>
                                    {template.name}
                                </h3>

                                <div style={{ fontSize: '0.9rem', color: '#666', lineHeight: '1.5' }}>
                                    {template.exercises && template.exercises.length > 0 ? (
                                        <div style={{ display: 'flex', flexWrap: 'wrap', gap: '6px' }}>
                                            {template.exercises
                                                .sort((a, b) => a.order - b.order)
                                                .map((ex, i) => (
                                                    <span key={i} style={{
                                                        background: '#f0f2ff',
                                                        color: '#646cff',
                                                        padding: '2px 8px',
                                                        borderRadius: '6px',
                                                        fontSize: '0.8rem',
                                                        fontWeight: '500'
                                                    }}>
                                                        {ex.exerciseName}
                                                    </span>
                                                ))}
                                        </div>
                                    ) : (
                                        <span style={{ fontStyle: 'italic' }}>No exercises added</span>
                                    )}
                                </div>
                            </div>

                            <button
                                onClick={() => handleUseTemplate(template)}
                                style={{
                                    padding: '0.7rem 1.4rem',
                                    border: '2px solid #646cff',
                                    color: '#646cff',
                                    background: 'transparent',
                                    borderRadius: '10px',
                                    cursor: 'pointer',
                                    fontWeight: 'bold',
                                    whiteSpace: 'nowrap',
                                    transition: 'all 0.2s'
                                }}
                                onMouseOver={(e) => {
                                    e.target.style.background = '#646cff';
                                    e.target.style.color = '#fff';
                                }}
                                onMouseOut={(e) => {
                                    e.target.style.background = 'transparent';
                                    e.target.style.color = '#646cff';
                                }}
                            >
                                Use Template
                            </button>
                        </div>
                    ))}
                </div>
            )}
        </div>
    );
};

export default TemplatesPage;