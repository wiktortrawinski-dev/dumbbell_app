import React, { useEffect, useState } from "react";
import { useNavigate } from "react-router-dom";
import WorkoutService from "../../services/WorkoutService";
import { formatWorkoutDuration } from '../../utils/fromsecondstoHMS';

const WorkoutHistoryPage = () => {
    const [workouts, setWorkouts] = useState([]);
    const [loading, setLoading] = useState(true);
    const navigate = useNavigate();

    const handleAddWorkout = () => {

        navigate('/createworkout');
    };
    useEffect(() => {
        const fetchWorkouts = async () => {
            try {
                const data = await WorkoutService.getUserWorkouts();
                setWorkouts(data);
            } catch (err) {
                console.error('Błąd podczas pobierania treningów:', err);
            } finally {
                setLoading(false);
            }
        };

        fetchWorkouts();
        }, []);
    return (
        <div style={{ maxWidth: '600px', margin: '2rem auto', textAlign: 'center' }}>
            <h2>Training history</h2>
            {loading ? (
                <p>Loading workouts...</p>
            ) : workouts.length === 0 ? (
                <p>0 saved workouts</p>
            ) : (
                <ul style={{ listStyle: 'none', padding: 0 }}>
                    {workouts.map(workout => (
                        <li
                            key={workout.workoutId}
                            style={{
                                border: '1px solid #ddd',
                                borderRadius: '8px',
                                padding: '1rem',
                                marginBottom: '1rem',
                                textAlign: 'left'
                            }}
                        >
                            <h3>{workout.title}</h3>
                            <p>{workout.notes}</p>
{/*                             <p>Duration: {workout.secondsDuration} seconds</p> */}
                            <p>Duration: {formatWorkoutDuration(workout.secondsDuration)}</p>
{/*                             <p>Duration: {workout.secondsDuration}:{workout.secondsDuration}:{workout.secondsDuration}</p> */}
                            <p>Date: {new Date(workout.workoutDate + "Z").toLocaleString('pl-PL')}</p>
                        </li>
                    ))}
                </ul>
            )}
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