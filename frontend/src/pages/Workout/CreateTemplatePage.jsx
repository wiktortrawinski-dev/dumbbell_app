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
        if (!templateName.trim()) return;
        const success = await saveTemplate(templateName.trim());
        if (success) {
            navigate('/templates');
        }
    };

    return (
        <div style={{ maxWidth: '600px', margin: '0 auto', padding: '2rem', fontFamily: 'system-ui, -apple-system, sans-serif' }}>

            <header style={{ textAlign: 'center', marginBottom: '2rem' }}>
                <h1 style={{ color: '#ffffff', marginBottom: '0.5rem', fontSize: '2rem' }}>New Template</h1>
                <p style={{ color: '#b3b3b3', fontSize: '1rem' }}>Plan your routine by adding exercises below.</p>
            </header>

            <div style={{ textAlign: 'center', marginBottom: '2.5rem' }}>
                <button
                    onClick={() => navigate('/addexercise?mode=template')}
                    style={{
                        padding: '1rem 2.5rem',
                        backgroundColor: '#646cff',
                        color: 'white',
                        border: 'none',
                        borderRadius: '12px',
                        cursor: 'pointer',
                        fontWeight: 'bold',
                        fontSize: '1rem',
                        boxShadow: '0 4px 10px rgba(100, 108, 255, 0.2)',
                        transition: 'transform 0.2s'
                    }}
                    onMouseEnter={(e) => e.target.style.transform = 'translateY(-2px)'}
                    onMouseLeave={(e) => e.target.style.transform = 'translateY(0)'}
                >
                    + Add Exercises
                </button>
            </div>

            <div style={{ minHeight: '100px' }}>
                {templateExercises.length === 0 ? (
                    <div style={{ textAlign: 'center', padding: '2rem', border: '2px dashed #eee', borderRadius: '16px', color: '#aaa' }}>
                        No exercises added yet
                    </div>
                ) : (
                    templateExercises.map((ex, index) => (
                        <div key={ex.tempId} style={{
                            background: '#fff',
                            padding: '1.2rem 1.5rem',
                            borderRadius: '16px',
                            marginBottom: '1rem',
                            display: 'flex',
                            justifyContent: 'space-between',
                            alignItems: 'center',
                            boxShadow: '0 2px 8px rgba(0,0,0,0.05)',
                            border: '1px solid #f0f0f0'
                        }}>
                            <div style={{ display: 'flex', alignItems: 'center', gap: '1rem' }}>
                                <span style={{
                                    background: '#f0f2ff',
                                    color: '#646cff',
                                    width: '28px',
                                    height: '28px',
                                    borderRadius: '50%',
                                    display: 'flex',
                                    alignItems: 'center',
                                    justifyContent: 'center',
                                    fontWeight: 'bold',
                                    fontSize: '0.8rem'
                                }}>
                                    {index + 1}
                                </span>
                                <div>
                                    <div style={{ fontWeight: '600', color: '#333', fontSize: '1.1rem' }}>{ex.name}</div>
                                    <div style={{ fontSize: '0.85rem', color: '#888', textTransform: 'uppercase', letterSpacing: '0.5px' }}>
                                        {ex.bodyPart || 'Full Body'}
                                    </div>
                                </div>
                            </div>
                            <button
                                onClick={() => removeExerciseFromTemplate(ex.tempId)}
                                style={{
                                    background: '#fff5f5',
                                    border: 'none',
                                    color: '#ff4444',
                                    cursor: 'pointer',
                                    width: '32px',
                                    height: '32px',
                                    borderRadius: '50%',
                                    display: 'flex',
                                    alignItems: 'center',
                                    justifyContent: 'center',
                                    fontSize: '1.2rem',
                                    transition: 'background 0.2s'
                                }}
                                onMouseOver={(e) => e.target.style.background = '#ffebeb'}
                                onMouseOut={(e) => e.target.style.background = '#fff5f5'}
                            >
                                ×
                            </button>
                        </div>
                    ))
                )}
            </div>

            {templateExercises.length > 0 && (
                <div style={{ marginTop: '3rem', display: 'flex', flexDirection: 'column', gap: '1rem' }}>
                    <button
                        onClick={() => setShowNameModal(true)}
                        style={{
                            width: '100%',
                            padding: '1.2rem',
                            backgroundColor: '#4caf50',
                            color: 'white',
                            border: 'none',
                            borderRadius: '14px',
                            fontSize: '1.1rem',
                            fontWeight: 'bold',
                            cursor: 'pointer',
                            boxShadow: '0 4px 12px rgba(76,175,80,0.2)'
                        }}
                    >
                        Save Template
                    </button>
                    <button
                        onClick={() => { clearTemplate(); navigate(-1); }}
                        style={{ background: 'none', border: 'none', color: '#999', cursor: 'pointer', textDecoration: 'underline' }}
                    >
                        Discard changes
                    </button>
                </div>
            )}


            {showNameModal && (
                <div style={{
                    position: 'fixed',
                    top: 0, left: 0, right: 0, bottom: 0,
                    backgroundColor: 'rgba(0,0,0,0.6)',
                    backdropFilter: 'blur(4px)',
                    display: 'flex',
                    alignItems: 'center',
                    justifyContent: 'center',
                    zIndex: 1000,
                    padding: '1rem'
                }}>
                    <div style={{
                        background: 'white',
                        padding: '2.5rem 2rem',
                        borderRadius: '24px',
                        width: '100%',
                        maxWidth: '400px',
                        textAlign: 'center',
                        boxShadow: '0 20px 40px rgba(0,0,0,0.2)'
                    }}>
                        <h2 style={{ marginBottom: '0.5rem', color: '#333' }}>Give it a name</h2>
                        <p style={{ color: '#777', marginBottom: '2rem', fontSize: '0.9rem' }}>How would you like to call this routine?</p>

                        <input
                            type="text"
                            autoFocus
                            placeholder="e.g. Full Body Split"
                            value={templateName}
                            onChange={(e) => setTemplateName(e.target.value)}
                            style={{
                                width: '100%',
                                padding: '1rem',
                                borderRadius: '12px',
                                border: '2px solid #eee',
                                marginBottom: '2rem',
                                fontSize: '1rem',
                                boxSizing: 'border-box',
                                outline: 'none',
                                textAlign: 'center'
                            }}
                        />

                        <div style={{ display: 'flex', gap: '1rem' }}>
                            <button
                                onClick={() => setShowNameModal(false)}
                                style={{
                                    flex: 1,
                                    padding: '1rem',
                                    background: '#f5f5f5',
                                    border: 'none',
                                    borderRadius: '12px',
                                    cursor: 'pointer',
                                    fontWeight: '600',
                                    color: '#666'
                                }}
                            >
                                Cancel
                            </button>
                            <button
                                onClick={handleSaveTemplate}
                                disabled={!templateName.trim()}
                                style={{
                                    flex: 2,
                                    padding: '1rem',
                                    backgroundColor: templateName.trim() ? '#4caf50' : '#ccc',
                                    color: 'white',
                                    border: 'none',
                                    borderRadius: '12px',
                                    fontWeight: 'bold',
                                    cursor: templateName.trim() ? 'pointer' : 'not-allowed'
                                }}
                            >
                                Save Template
                            </button>
                        </div>
                    </div>
                </div>
            )}
        </div>
    );
};

export default CreateTemplatePage;