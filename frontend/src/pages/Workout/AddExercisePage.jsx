import React, { useState, useEffect } from 'react';
import { useNavigate, useLocation } from 'react-router-dom';

const AddExercisePage = () => {
    const [exercises, setExercises] = useState([]);
    const [selectedExercises, setSelectedExercises] = useState([]);
    const navigate = useNavigate();
    const location = useLocation();

    // Możemy przekazać aktualny workout przez state w navigate()
    const currentWorkout = location.state?.workout || null;

    // Pobieranie wszystkich ćwiczeń z backendu
    useEffect(() => {
        fetch('http://localhost:8080/api/exercise-definitions')
            .then(res => res.json())
            .then(data => setExercises(data))
            .catch(err => console.error('Błąd pobierania ćwiczeń:', err));
    }, []);

    const handleAddExercise = (exercise) => {
        // Dodajemy do listy wybranych ćwiczeń
        setSelectedExercises(prev => [...prev, exercise]);
    };

    const handleSaveWorkout = async () => {
        if (!currentWorkout) {
            alert('Brak aktualnego treningu!');
            return;
        }

        try {
            // Dodajemy wybrane ćwiczenia do backendu dla tego treningu
            const res = await fetch(`http://localhost:8080/api/workouts/${currentWorkout.workoutId}/add-exercises`, {
                method: 'POST',
                headers: { 'Content-Type': 'application/json' },
                body: JSON.stringify(selectedExercises)
            });

            if (!res.ok) throw new Error('Błąd dodawania ćwiczeń');

            alert('Ćwiczenia dodane do treningu!');
            navigate('/createworkout'); // wracamy do strony treningu
        } catch (err) {
            console.error(err);
            alert('Nie udało się dodać ćwiczeń');
        }
    };

    return (
        <div style={{ maxWidth: '600px', margin: '2rem auto', textAlign: 'center' }}>
            <h2>Dodaj ćwiczenia do treningu</h2>

            <div style={{ display: 'flex', flexWrap: 'wrap', gap: '0.5rem', justifyContent: 'center', margin: '1rem 0' }}>
                {exercises.map(ex => (
                    <button
                        key={ex.exerciseDefinitionId}
                        onClick={() => handleAddExercise(ex)}
                        style={{
                            padding: '0.5rem 1rem',
                            borderRadius: '6px',
                            backgroundColor: '#646cff',
                            color: '#fff',
                            border: 'none',
                            cursor: 'pointer'
                        }}
                    >
                        {ex.name}
                    </button>
                ))}
            </div>

            {selectedExercises.length > 0 && (
                <div style={{ marginTop: '1rem' }}>
                    <h3>Wybrane ćwiczenia:</h3>
                    <ul>
                        {selectedExercises.map((ex, index) => (
                            <li key={index}>{ex.name}</li>
                        ))}
                    </ul>
                    <button
                        onClick={handleSaveWorkout}
                        style={{
                            padding: '0.8rem 1.5rem',
                            fontSize: '1rem',
                            cursor: 'pointer',
                            borderRadius: '8px',
                            backgroundColor: '#28a745',
                            color: '#fff',
                            border: 'none',
                            marginTop: '1rem'
                        }}
                    >
                        Zapisz ćwiczenia do treningu
                    </button>
                </div>
            )}
        </div>
    );
};

export default AddExercisePage;