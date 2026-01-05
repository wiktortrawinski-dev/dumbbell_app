import React, { useState } from 'react';
import { useNavigate } from 'react-router-dom';
import { useTemplateStore } from '../../store/templateStore';

const CreateTemplatePage = () => {
    const navigate = useNavigate();

    const {
        templateExercises,
        removeExerciseFromTemplate,
        clearTemplate,
        saveTemplate,
        loading,
    } = useTemplateStore();

    const [templateName, setTemplateName] = useState('');
    const [showNameModal, setShowNameModal] = useState(false);

    const handleSaveTemplate = async () => {
        if (!templateName.trim()) {
            alert("Please enter a template name!");
            return;
        }

        const success = await saveTemplate(templateName);

        if (success) {
            alert(`Template "${templateName}" saved!`);
            navigate('/templates');
        } else {
            alert("Failed to save template. Please try again.");
        }
    };

    return (
        <div style={{ maxWidth: '700px', margin: '0 auto', padding: '2rem', fontFamily: 'system-ui' }}>
            <button onClick={() => {clearTemplate(); navigate(-1)}} style={{ background: 'none', border: 'none', color: '#646cff', cursor: 'pointer', marginBottom: '1rem' }}>
                ← Back
            </button>

            <h1 style={{ color: '#333' }}>New Template</h1>
            <p style={{ color: '#666' }}>Add exercises you want to include in this template.</p>

            <div style={{ textAlign: 'center', margin: '2rem 0' }}>
                <button
                    onClick={() => navigate('/addexercise?mode=template')}
                    style={{
                        padding: '0.8rem 2rem',
                        backgroundColor: '#646cff',
                        color: 'white',
                        border: 'none',
                        borderRadius: '10px',
                        cursor: 'pointer',
                        fontWeight: 'bold'
                    }}
                >
                    + Add Exercises
                </button>
            </div>

            {templateExercises.map((ex, index) => (
                <div key={ex.tempId} style={{
                    background: '#f8f9ff',
                    padding: '1rem 1.5rem',
                    borderRadius: '12px',
                    marginBottom: '1rem',
                    display: 'flex',
                    justifyContent: 'space-between',
                    alignItems: 'center',
                    border: '1px solid #e0e4ff'
                }}>
                    <div>
                        <span style={{ fontWeight: 'bold', color: '#646cff', marginRight: '0.5rem' }}>{index + 1}.</span>
                        <span style={{ fontSize: '1.1rem' }}>{ex.name}</span>
                        <small style={{ marginLeft: '10px', color: '#888' }}>{ex.bodyPart}</small>
                    </div>
                    <button
                        onClick={() => removeExerciseFromTemplate(ex.tempId)}
                        style={{ background: 'none', border: 'none', color: '#ff4444', cursor: 'pointer', fontSize: '1.5rem' }}
                    >
                        ×
                    </button>
                </div>
            ))}

            {templateExercises.length > 0 && (
                <button
                    onClick={() => setShowNameModal(true)}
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
                        marginTop: '2rem'
                    }}
                >
                    Save Template
                </button>
            )}

            {showNameModal && (
                <div style={{
                    position: 'fixed',
                    top: 0, left: 0, right: 0, bottom: 0,
                    backgroundColor: 'rgba(0,0,0,0.5)',
                    display: 'flex',
                    alignItems: 'center',
                    justifyContent: 'center',
                    zIndex: 1000
                }}>
                    <div style={{
                        background: 'white',
                        padding: '2rem',
                        borderRadius: '16px',
                        width: '90%',
                        maxWidth: '400px',
                        textAlign: 'center'
                    }}>
                        <h2 style={{ marginTop: 0 }}>Template Name</h2>
                        <input
                            type="text"
                            autoFocus
                            placeholder="e.g. Heavy Push Day"
                            value={templateName}
                            onChange={(e) => setTemplateName(e.target.value)}
                            style={{
                                width: '100%',
                                padding: '0.8rem',
                                borderRadius: '8px',
                                border: '2px solid #ddd',
                                marginBottom: '1.5rem',
                                fontSize: '1rem'
                            }}
                        />
                        <div style={{ display: 'flex', gap: '1rem' }}>
                            <button
                                onClick={() => setShowNameModal(false)}
                                style={{ flex: 1, padding: '0.8rem', border: 'none', borderRadius: '8px', cursor: 'pointer' }}
                            >
                                Cancel
                            </button>
                            <button
                                onClick={handleSaveTemplate}
                                style={{
                                    flex: 1,
                                    padding: '0.8rem',
                                    backgroundColor: '#4caf50',
                                    color: 'white',
                                    border: 'none',
                                    borderRadius: '8px',
                                    fontWeight: 'bold',
                                    cursor: 'pointer'
                                }}
                            >
                                Confirm & Save
                            </button>
                        </div>
                    </div>
                </div>
            )}
        </div>
    );
};

export default CreateTemplatePage;