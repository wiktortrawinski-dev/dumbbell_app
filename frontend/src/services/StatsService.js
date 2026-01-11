import axios from 'axios';

// Ustawiamy podstawowy URL
const API_URL = "http://localhost:8080/api/stats";

const StatsService = {
    /**
     * Pobiera obliczone statystyki dla KONKRETNEGO użytkownika.
     * @param {number|string} userId - ID zalogowanego użytkownika
     */
    getUserStats: (userId) => {
        // 1. Sprawdzamy, czy userId zostało podane (dla bezpieczeństwa)
        if (!userId) {
            console.error("BŁĄD: Próbujesz pobrać statystyki bez podania ID użytkownika!");
            return Promise.reject("Brak userId");
        }

        // 2. Doklejamy ID do adresu URL
        // Wynik: http://localhost:8080/api/stats/5
        return axios.get(`${API_URL}/${userId}`, {
            // headers: { Authorization: `Bearer ${localStorage.getItem('token')}` }
        });
    }
};

export default StatsService;