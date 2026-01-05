import React, { useEffect, useState } from "react";
import { useParams, useNavigate } from "react-router-dom";
import WorkoutService from "../../services/WorkoutService";

const WorkoutDetailsPage = () => {
    const { id } = useParams();
    const [workout, setWorkout] = useState(null);
    const navigate = useNavigate();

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

    if (!workout) return <p>Loading details...</p>;

    return (
        <div style={{ maxWidth: '600px', margin: '2rem auto' }}>
            <button onClick={() => navigate(-1)}>Back</button>
            <h2>{workout.title}</h2>
            <p>{workout.notes}</p>

            <h3>Exercises:</h3>
            {workout.loggedExercises.map((ex, idx) => (
                <div key={idx} style={{ borderBottom: '1px solid #eee', padding: '10px 0' }}>
                    <strong>{ex.exerciseName}</strong>
                    <ul>
                        {ex.sets.map((set, sIdx) => (
                            <li key={sIdx}>
                                Set {sIdx + 1}: {set.reps} reps x {set.weight} kg
                            </li>
                        ))}
                    </ul>
                </div>
            ))}
        </div>
    );
};

export default WorkoutDetailsPage;