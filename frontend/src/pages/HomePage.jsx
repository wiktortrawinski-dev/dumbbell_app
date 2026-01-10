import { useNavigate } from 'react-router-dom';
import React, { useState, useEffect } from 'react';
import { jwtDecode } from "jwt-decode";
import './HomePage.css'
import WorkoutService from '../services/WorkoutService';

const HomePage = () => {
    const navigate = useNavigate();

    const goToCreateWorkout = () => {
        navigate('/createworkout');
    };

    const[username,setUsername] = useState('');
    const [lastWorkoutDate, setLastWorkoutDate] = useState('No workouts yet');
    const [records, setRecords] = useState({
            benchPress: 0,
            squat: 0,
            deadlift: 0
        });

    useEffect(()=> {
        const token = localStorage.getItem('authToken');

        if (token) {
                    try {
                        const decoded = jwtDecode(token);
                        setUsername(decoded.sub);
                        fetchUserData();
                    } catch (error) {
                        console.error('Failed to decode token', error);
                        navigate('/login');
                    }
                } else {
                    navigate('/login');
                }
            }, [navigate]);
    const fetchUserData = async () => {
            try {

                const [dateData] = await Promise.all([
                    WorkoutService.getLastWorkoutDate(),

                ]);
                console.log("Otrzymana data z serwisu:", dateData);

                if (dateData) setLastWorkoutDate(dateData);

//                 if (recordsData) {
//                     setRecords({
//                         benchPress: recordsData.benchPress || 0,
//                         squat: recordsData.squat || 0,
//                         deadlift: recordsData.deadlift || 0
//                     });
//                 }
            } catch (error) {
                console.error("Error fetching user data via service:", error);
            }
        };

  return (
          <div className="home-page-wrapper">
              <aside className="stats-sidebar">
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
                      <p className="date-label">Last Training </p>
                      <h3 className="current-date">{lastWorkoutDate}</h3>
                  </div>

                  <div className="pr-section">
                      <p className="section-title">Personal Max Records</p>
                      <div className="stat-card">
                          <span>Bench Press</span>
                          <strong>{records.benchPress} kg</strong>
                      </div>
                      <div className="stat-card">
                          <span>Squat</span>
                          <strong>{records.squat} kg</strong>
                      </div>
                      <div className="stat-card">
                          <span>Deadlift</span>
                          <strong>{records.deadlift} kg</strong>
                      </div>
                  </div>
              </aside>

              <main className="main-content">
                  <h1>Welcome {username} 💪</h1>
                  <p className="subtitle">
                      Track your workouts, add exercises, and monitor progress.
                  </p>
                  <button className="add-workout-btn" onClick={() => navigate('/createworkout')}>
                      Add New Workout
                  </button>
              </main>
          </div>
      );
  };

  export default HomePage;