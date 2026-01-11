import React from 'react';
import './AchievementsSection.css';

const AchievementsSection = ({ achievements = [] }) => {
  // Domyślne dane (na wypadek gdyby coś się ładowało)
  const defaultAchievements = [
    { id: 1, name: "Pierwsze kroki", description: "Wykonaj 1 trening", icon: "workout-1.svg", isUnlocked: false },
    { id: 2, name: "Dobry początek", description: "Wykonaj 5 treningów", icon: "workout-5.svg", isUnlocked: false },
    { id: 3, name: "Wchodzisz w rytm", description: "Wykonaj 10 treningów", icon: "workout-10.svg", isUnlocked: false },
    { id: 4, name: "Stały bywalec", description: "Wykonaj 50 treningów", icon: "workout-50.svg", isUnlocked: false },
    { id: 5, name: "Legenda", description: "Wykonaj 100 treningów", icon: "workout-100.svg", isUnlocked: false },
    { id: 6, name: "Pierwszy kontakt", description: "Dodaj pierwszego znajomego", icon: "friend-1.svg", isUnlocked: false },
    { id: 7, name: "Towarzyski", description: "Dodaj 3 znajomych", icon: "friend-3.svg", isUnlocked: false },
    { id: 8, name: "Lider grupy", description: "Dodaj 10 znajomych", icon: "friend-10.svg", isUnlocked: false },
    { id: 9, name: "Architekt", description: "Stwórz własny szablon", icon: "layout.svg", isUnlocked: false },
    { id: 10, name: "Bestia", description: "Podnieś łącznie 1000kg", icon: "trophy.svg", isUnlocked: false },
    { id: 11, name: "Skowronek", description: "Zrób trening przed 8:00", icon: "sun.svg", isUnlocked: false },
    { id: 12, name: "Nocny marek", description: "Zrób trening po 22:00", icon: "moon.svg", isUnlocked: false },
  ];

  // Jeśli przyszły prawdziwe dane (długość > 0), użyj ich. W przeciwnym razie default.
  const data = (achievements && achievements.length > 0) ? achievements : defaultAchievements;

  return (
    <div className="achievements-section">
      <h2 className="section-title">Osiągnięcia</h2>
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