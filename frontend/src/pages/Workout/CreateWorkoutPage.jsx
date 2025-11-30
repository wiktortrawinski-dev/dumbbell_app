import React, { useState, useEffect } from 'react';
import { useNavigate } from 'react-router-dom';

const CreateWorkoutPage = () => {
    const [secondsElapsed, setSecondsElapsed] = useState(0);
    const [selectedExercises, setSelectedExercises] = useState([]);

    const navigate = useNavigate();

    const handleAddExercise = () => {
        navigate('/addexercise');
    };

    // Timer startuje po wejściu
    useEffect(() => {
        const interval = setInterval(() => {
            setSecondsElapsed(prev => prev + 1);
        }, 1000);

        return () => clearInterval(interval);
    }, []);

    // Pobieranie ćwiczeń wybranych na stronie AddExercise
    useEffect(() => {
        const saved = JSON.parse(localStorage.getItem("pendingExercises") || "[]");
        setSelectedExercises(saved);
    }, []);

    // Zapis treningu (na razie tylko exercises)
    const handleSave = () => {
        alert("Saving workout with exercises:\n" + JSON.stringify(selectedExercises, null, 2));
    };

    const formatTime = (totalSeconds) => {
        const minutes = Math.floor(totalSeconds / 60).toString().padStart(2, '0');
        const seconds = (totalSeconds % 60).toString().padStart(2, '0');
        return `${minutes}:${seconds}`;
    };

    return (
        <div style={{ maxWidth: '600px', margin: '0 auto', padding: '2rem' }}>
            <h2>Your workout</h2>

            {/* Timer */}
            <div style={{ marginBottom: '1rem', fontSize: '1.2rem', fontWeight: 'bold' }}>
                Timer: {formatTime(secondsElapsed)}
            </div>

            {/* Przycisk dodania ćwiczeń */}
            <button onClick={handleAddExercise} style={{ marginBottom: '2rem' }}>
                ADD EXERCISE
            </button>

            <h3>Exercises:</h3>
            {selectedExercises.length === 0 && <p>No exercises added yet.</p>}
            <ul>
                {selectedExercises.map((ex, index) => (
                    <li key={index}>
                        {ex.name} ({ex.bodyPart})
                    </li>
                ))}
            </ul>

            {/* Zapis treningu */}
            <button onClick={handleSave} style={{ marginTop: '2rem' }}>
                SAVE WORKOUT
            </button>
        </div>
    );
};

export default CreateWorkoutPage;