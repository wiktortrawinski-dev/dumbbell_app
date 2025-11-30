import React from 'react';
import { useNavigate } from 'react-router-dom';

const WorkoutHistoryPage = () => {
    const navigate = useNavigate();

    const handleAddWorkout = () => {
        // Przekierowanie do strony tworzenia treningu
        navigate('/createworkout');
    };

    return (
        <div style={{ maxWidth: '600px', margin: '2rem auto', textAlign: 'center' }}>
            <h2>Historia treningów</h2>
            <p>Na razie brak zapisanych treningów.</p>
            <button
                onClick={handleAddWorkout}
                style={{
                    padding: '0.8rem 1.5rem',
                    fontSize: '1rem',
                    cursor: 'pointer',
                    borderRadius: '8px',
                    backgroundColor: '#646cff',
                    color: '#fff',
                    border: 'none',
                    marginTop: '1rem'
                }}
            >
                Add Workout
            </button>
        </div>
    );
};

export default WorkoutHistoryPage;