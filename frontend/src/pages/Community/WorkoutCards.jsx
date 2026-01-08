import WorkoutCard from './WorkoutCard.jsx'

function WorkoutCards({ data }){


    return (
            <div className='workouts-list'>
                <h3 style={{
                    fontSize: '24px',
                    color: 'white',
                    marginBottom: '16px',
                    fontWeight: 'bold',
                    textAlign: 'center'
                }}>
                    Najnowsze treningi
                </h3>

               {data && data.map(workout => (
                    <WorkoutCard key={workout.workoutId} data={workout}/>
               ))}

               {data && data.length === 0 && <p style={{textAlign: 'center', color: '#888'}}>Brak treningów do wyświetlenia.</p>}
            </div>
    );
}

export default WorkoutCards