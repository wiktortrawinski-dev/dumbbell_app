import { useNavigate } from 'react-router-dom';
import React, { useState, useEffect } from 'react';
import { jwtDecode } from "jwt-decode";
import './HomePage.css'
const HomePage = () => {
    const navigate = useNavigate();

    const goToCreateWorkout = () => {
        navigate('/createworkout');
    };

    const[username,setUsername] = useState('');
    const [lastWorkoutDate, setLastWorkoutDate] = useState('No workouts yet');

    useEffect(()=> {
        const token = localStorage.getItem('authToken');

        if(token){
            try {
                const decoded = jwtDecode(token);
                setUsername(decoded.sub);
                const mockDate = "01 January 2026";
                                setLastWorkoutDate(mockDate);

                }catch(error){
                    console.error('Failed to decode token',error);
                    }
            }
        },[])

   return (
       <div className="home-page-wrapper">
           <aside className="stats-sidebar">
               {/* flip animation */}
               <div id="flip-container">
                   <span className="flip-text">Make</span>
                   <div id="flip">
                       <div><div>Gym</div></div>
                       <div><div>lifestyle</div></div>
                       <div><div>Everything</div></div>
                   </div>
                   <span className="flip-text">AweSoMe!</span>
               </div>

               <div className="date-section">
                   <p className="date-label">Last Training Day</p>
                   <h3 className="last-workout-date">{lastWorkoutDate}</h3>
               </div>

               <div className="pr-section">
                   <p className="section-title">Personal Max Records</p>
                   <div className="stat-card">
                       <span>Bench Press</span>
                       <strong>100 kg</strong>
                   </div>
                   <div className="stat-card">
                       <span>Squat</span>
                       <strong>140 kg</strong>
                   </div>
                   <div className="stat-card">
                       <span>Deadlift</span>
                       <strong>180 kg</strong>
                   </div>
               </div>
           </aside>

           <main className="main-content">
               <h1>Welcome {username} 💪</h1>
               <p className="subtitle">
                   Track your workouts, add exercises, and monitor progress.
               </p>
               <button className="add-workout-btn" onClick={goToCreateWorkout}>
                   Add New Workout
               </button>
           </main>
       </div>
   );
};

   export default HomePage;