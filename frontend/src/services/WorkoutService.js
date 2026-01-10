
import axios from "axios";

const API_URL = "http://localhost:8080/api/workouts";

class WorkoutService {
    getAuthHeader = () => {
        const token = localStorage.getItem("authToken");
        return token ? { "Authorization": `Bearer ${token}` } : {};
    }

    handleError = (error) => {
        if (error.response) {
            console.error("Błąd serwera:", error.response.status, error.response.data);
            throw new Error(error.response.data.message || `Błąd ${error.response.status}`);
        } else if (error.request) {
            console.error("Brak odpowiedzi od serwera");
            throw new Error("Nie można połączyć się z serwerem");
        } else {
            console.error("Błąd zapytania:", error.message);
            throw new Error(error.message);
        }
    }
    async saveWorkout(workoutData) {
        const token = localStorage.getItem("authToken");

        if (!token) {
            throw new Error("Brak tokenu autoryzacji – użytkownik nie jest zalogowany");
        }

        try {
            console.log("Wysyłam dane...");
            const response = await axios.post(API_URL, workoutData, {
                headers: {
                    "Authorization": `Bearer ${token}`,
                    "Content-Type": "application/json"
                }
            });
            console.log("Serwer odpowiedział!");

            // Jeśli dotarliśmy tutaj – zapytanie się udało (status 2xx)
            console.log("Workout zapisany pomyślnie!", response.data);
            return response.data; // zwracamy dane zwrócone przez serwer (np. zapisany workout z ID)

        } catch (error) {

            console.log("ERROR");
            if (error.response) {
                // Serwer odpowiedział kodem błędu
                console.error("Błąd serwera:", error.response.status, error.response.data);
                throw new Error(error.response.data.message || `Błąd ${error.response.status}`);
            } else if (error.request) {
                // Zapytanie wyszło, ale nie dostało odpowiedzi (np. serwer wyłączony)
                console.error("Brak odpowiedzi od serwera", error.request);
                throw new Error("Nie można połączyć się z serwerem");
            } else {
                // Inny błąd (np. zły format danych)
                console.error("Błąd konfiguracji zapytania", error.message);
                throw new Error(error.message);
            }
        }
    }
    async getUserWorkouts() {
        const token = localStorage.getItem("authToken");
        const response = await axios.get(API_URL, {
            headers: { Authorization: `Bearer ${token}` }
        });
        return response.data;
    }
    async getWorkoutById(id) {
            try {
                const response = await axios.get(`${API_URL}/${id}`, {
                    headers: this.getAuthHeader()
                });
                return response.data;
            } catch (error) {
                return this.handleError(error);
            }
        }
    async getLastWorkoutDate() {
            try {
                const response = await axios.get(`${API_URL}/last-date`, {
                    headers: this.getAuthHeader()
                });
                return response.data;
            } catch (error) {
                console.error("Failed to fetch last date training");
                return null;
            }
        }


        async getPersonalRecords() {
            try {

                const response = await axios.get(`${API_URL}/records`, {
                    headers: this.getAuthHeader()
                });
                return response.data;
            } catch (error) {
                return this.handleError(error);
            }
        }
}

export default new WorkoutService();