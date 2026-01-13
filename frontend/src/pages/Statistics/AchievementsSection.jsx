import React from 'react';
import './AchievementsSection.css';

const AchievementsSection = ({ achievements = [] }) => {
  // Domyślne dane (na wypadek gdyby coś się ładowało)
  const defaultAchievements = [
    { id: 1, name: "First steps", description: "Complete 1 workout", icon: "workout-1.svg", isUnlocked: false },
    { id: 2, name: "High five", description: "Complete 5 workouts", icon: "workout-5.svg", isUnlocked: false },
    { id: 3, name: "Flow", description: "Complete 10 workouts", icon: "workout-10.svg", isUnlocked: false },
    { id: 4, name: "Gym king", description: "Complete 50 workouts", icon: "workout-50.svg", isUnlocked: false },
    { id: 5, name: "Legend", description: "Complete 100 workouts", icon: "workout-100.svg", isUnlocked: false },
    { id: 6, name: "First friend", description: "Add first friend", icon: "friend-1.svg", isUnlocked: false },
    { id: 7, name: "Friendly", description: "Add 3 friends", icon: "friend-3.svg", isUnlocked: false },
    { id: 8, name: "Social Leader", description: "Add 10 friends", icon: "friend-10.svg", isUnlocked: false },
    { id: 9, name: "Architect", description: "Create your first template", icon: "layout.svg", isUnlocked: false },
    { id: 10, name: "Beast", description: "Lift 100 000kg in total", icon: "trophy.svg", isUnlocked: false },
    { id: 11, name: "Early Bird", description: "Start workout before 8:00 am", icon: "sun.svg", isUnlocked: false },
    { id: 12, name: "Night Owl", description: "Start workout after 10:00 pm", icon: "moon.svg", isUnlocked: false },
  ];

  // Jeśli przyszły prawdziwe dane (długość > 0), użyj ich. W przeciwnym razie default.
  const data = (achievements && achievements.length > 0) ? achievements : defaultAchievements;

  return (
    <div className="achievements-section">
      <h2 className="section-title">Achievements</h2>
      <div className="achievements-grid">
        {data.map((ach) => {
          // Sprawdzamy oba pola (dla pewności)
          const isActive = ach.unlocked === true || ach.isUnlocked === true;

          return (
            <div
              key={ach.id || ach.name}
              className={`achievement-card ${isActive ? 'unlocked' : 'locked'}`}
            >
              <div className="achievement-icon-wrapper">
                <img
                  src={`/Achievements/${ach.icon}`}
                  alt={ach.name}
                  className="achievement-img"
                />
              </div>
              <div className="achievement-text">
                <h3>{ach.name}</h3>
                <p>{ach.description}</p>
              </div>
            </div>
          );
        })}
      </div>
    </div>
  );
};

export default AchievementsSection;