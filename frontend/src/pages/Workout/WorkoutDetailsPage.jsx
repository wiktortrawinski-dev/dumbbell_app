import React, { useEffect, useState } from "react";
import { useParams, useNavigate, useLocation } from "react-router-dom";
import WorkoutService from "../../services/WorkoutService";

const WorkoutDetailsPage = () => {
    const { id } = useParams();
    const [workout, setWorkout] = useState(null);
    const navigate = useNavigate();
    const location = useLocation();

    const hideNotes = location.state?.hideNotes || false;

    useEffect(() => {
        const fetchDetails = async () => {
            try {
                const data = await WorkoutService.getWorkoutById(id);
                setWorkout(data);
            } catch (err) {
                console.error("Error fetching workout details:", err);
            }
        };
        fetchDetails();
    }, [id]);

    if (!workout) return <p style={{ color: '#e4e6eb', textAlign: 'center' }}>Loading details...</p>;

    return (
        <div style={{ maxWidth: '650px', margin: '2rem auto', fontFamily: 'Inter, system-ui, sans-serif', padding: '0 1rem' }}>
            <header style={{ marginBottom: '2rem' }}>
                <h1 style={{ fontSize: '2rem', margin: '0 0 0.5rem 0', color: '#e4e6eb' }}>{workout.title}</h1>

                {!hideNotes && workout.notes && (
                    <p style={{ color: '#e4e6eb', fontSize: '1.1rem', fontStyle: 'italic', lineHeight: '1.5' }}>
                        {workout.notes}
                    </p>
                )}
            </header>

            <h3 style={{ fontSize: '1.2rem', color: '#e4e6eb', marginBottom: '1rem', borderBottom: '2px solid #3b82f6', display: 'inline-block' }}>
                Exercises
            </h3>

            <div style={{ display: 'flex', flexDirection: 'column', gap: '1.5rem' }}>
                {workout.loggedExercises.map((ex, idx) => (
                    <div key={idx} style={{
                        backgroundColor: '#fff',
                        borderRadius: '12px',
                        padding: '1.5rem',
                        boxShadow: '0 4px 6px -1px rgba(0,0,0,0.1), 0 2px 4px -1px rgba(0,0,0,0.06)',
                        border: '1px solid #f0f0f0'
                    }}>
                        <strong style={{ fontSize: '1.25rem', color: '#1a1a1a', display: 'block', marginBottom: '1rem' }}>
                            {ex.exerciseName}
                        </strong>

                        <div style={{ display: 'flex', flexDirection: 'column', gap: '0.5rem' }}>
                            {ex.sets.map((set, sIdx) => (
                                <div key={sIdx} style={{
                                    display: 'flex',
                                    justifyContent: 'space-between',
                                    alignItems: 'center',
                                    padding: '0.5rem 0.75rem',
                                    backgroundColor: sIdx % 2 === 0 ? '#f8fafc' : 'transparent',
                                    borderRadius: '6px'
                                }}>
                                    <span style={{ color: '#64748b', fontWeight: '600', fontSize: '0.85rem' }}>SET {sIdx + 1}</span>
                                    <div style={{ color: '#334155' }}>
                                        <span style={{ fontWeight: 'bold' }}>{set.reps}</span> <small>reps</small>
                                        <span style={{ margin: '0 8px', color: '#cbd5e1' }}>|</span>
                                        <span style={{ fontWeight: 'bold' }}>{set.weight}</span> <small>kg</small>
                                    </div>
                                </div>
                            ))}
                        </div>
                    </div>
                ))}
            </div>
        </div>
    );
};

export default WorkoutDetailsPage;