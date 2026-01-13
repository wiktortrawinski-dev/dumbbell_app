import React, { useEffect, useState } from "react";
import { useNavigate } from "react-router-dom";
import WorkoutService from "../../services/WorkoutService";
import WorkoutCard from "../Community/WorkoutCard";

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
                console.error('Error while downloading workouts:', err);
            } finally {
                setLoading(false);
            }
        };
        fetchWorkouts();
    }, []);

    return (
        <div style={{ maxWidth: '600px', margin: '2rem auto',backgroundColor: '#18191a', minHeight: '100vh' }}>
            <div style={{ textAlign: 'center', marginBottom: '20px' }}>
                <h1 style={{ color: 'white' }}>Training history</h1>
                <button
                    onClick={handleAddWorkout}
                    style={{
                        marginTop: '10px',
                        padding: '0.8rem 1.5rem',
                        fontSize: '1rem',
                        cursor: 'pointer',
                        borderRadius: '20px',
                        backgroundColor: '#2D88FF',
                        color: '#fff',
                        border: 'none',
                        fontWeight: 'bold'
                    }}
                >
                    + Add Workout
                </button>
            </div>

            {loading ? (
                <p style={{ textAlign: 'center', color: '#aaa' }}>Loading workouts...</p>
            ) : workouts.length === 0 ? (
                <p style={{ textAlign: 'center', color: '#aaa' }}>0 saved workouts</p>
            ) : (
                <div className="workouts-list">
                    {workouts.map(workout => (
                        <div key={workout.workoutId} style={{ marginBottom: '16px' }}>
                            <WorkoutCard data={workout} />
                        </div>
                    ))}
                </div>
            )}
        </div>
    );
};

export default WorkoutHistoryPage;