import React from 'react';

const HeartIcon = ({ filled = false }) => {
  return (
    <svg
      width="24"
      height="24"
      viewBox="0 0 24 24"
      // Jeśli filled jest true, wypełniamy na czerwono, jeśli nie - brak wypełnienia
      fill={filled ? "red" : "none"}
      // Jeśli filled jest true, brak obrysu. Jeśli nie - szary obrys (#666)
      stroke={filled ? "none" : "#666"}
      strokeWidth="2" // Grubość kreski
      strokeLinecap="round"
      strokeLinejoin="round"
      xmlns="http://www.w3.org/2000/svg"
      style={{ transition: 'all 0.2s ease' }} // Dodaje miłą animację zmiany
    >
      <path d="M12 21.35l-1.45-1.32C5.4 15.36 2 12.28 2 8.5 2 5.42 4.42 3 7.5 3c1.74 0 3.41.81 4.5 2.09C13.09 3.81 14.76 3 16.5 3 19.58 3 22 5.42 22 8.5c0 3.78-3.4 6.86-8.55 11.54L12 21.35z"/>
    </svg>
  );
};

export default HeartIcon;