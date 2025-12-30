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

    if (loading) return <div style={{ textAlign: 'center', marginTop: '50px' }}>Loading...</div>;

    return (
        <div style={{ maxWidth: '800px', margin: '0 auto', padding: '2rem', fontFamily: 'system-ui' }}>
            <button
                onClick={() => navigate(-1)}
                style={{ background: 'none', border: 'none', color: '#646cff', cursor: 'pointer', marginBottom: '1rem', fontSize: '1rem' }}
            >
                ← Back
            </button>

            <div style={{ display: 'flex', justifyContent: 'space-between', alignItems: 'center', marginBottom: '2rem' }}>
                <h1 style={{ color: '#333', margin: 0 }}>Workout Templates</h1>
                {templates.length > 0 && (
                    <button
                        onClick={() => navigate('/templates/create')}
                        style={{ padding: '0.5rem 1rem', backgroundColor: '#646cff', color: 'white', border: 'none', borderRadius: '8px', cursor: 'pointer' }}
                    >
                        + Add New
                    </button>
                )}
            </div>

            {templates.length === 0 ? (
                <div style={{ background: '#f8f9ff', padding: '3rem', borderRadius: '16px', border: '2px dashed #ccd0ff', textAlign: 'center' }}>
                    <p style={{ color: '#666', marginBottom: '1.5rem' }}>You don't have any templates yet.</p>
                    <button
                        onClick={() => navigate('/templates/create')}
                        style={{ padding: '1rem 2rem', backgroundColor: '#646cff', color: 'white', border: 'none', borderRadius: '12px', cursor: 'pointer', fontWeight: 'bold' }}
                    >
                        + Create New Template
                    </button>
                </div>
            ) : (
                <div style={{ display: 'grid', gap: '1rem' }}>
                    {templates.map((template) => (
                        <div
                            key={template.id}
                            style={{
                                padding: '1.5rem',
                                background: 'white',
                                borderRadius: '12px',
                                boxShadow: '0 2px 8px rgba(0,0,0,0.05)',
                                border: '1px solid #eee',
                                display: 'flex',
                                justifyContent: 'space-between',
                                alignItems: 'center'
                            }}
                        >
                            <div style={{ flex: 1, paddingRight: '1rem' }}>
                                <h3 style={{ margin: '0 0 0.5rem 0', color: '#333' }}>{template.name}</h3>

                                <div style={{ fontSize: '0.85rem', color: '#666', lineHeight: '1.4' }}>
                                    {template.exercises && template.exercises.length > 0 ? (
                                        <span>
                                            <strong>Exercises: </strong>
                                            {template.exercises
                                                .sort((a, b) => a.order - b.order)
                                                .map(ex => ex.exerciseName)
                                                .join(', ')}
                                        </span>
                                    ) : (
                                        <span>No exercises added</span>
                                    )}
                                </div>
                            </div>

                            <button
                                onClick={() => handleUseTemplate(template)}
                                style={{
                                    padding: '0.6rem 1.2rem',
                                    border: '1px solid #646cff',
                                    color: '#646cff',
                                    background: 'white',
                                    borderRadius: '8px',
                                    cursor: 'pointer',
                                    fontWeight: '600',
                                    whiteSpace: 'nowrap'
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