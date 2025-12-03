import axios from 'axios';

// Ustawiamy podstawowy URL dla Twojego Backendu (Spring Boot)
const API_URL = "http://localhost:8080/api/stats";

const StatsService = {
    /**
     * Pobiera obliczone statystyki z serwera.
     * W przyszłości token JWT będzie dodawany do nagłówka.
     */
    getUserStats: () => {
        // Zwracamy Promise z wynikiem zapytania GET
        return axios.get(API_URL, {
            // TUTAJ MOGĄ BYĆ NAGŁÓWKI DLA AUTORYZACJI
            // headers: { Authorization: `Bearer ${localStorage.getItem('token')}` }
        });
    }
};

export default StatsService;