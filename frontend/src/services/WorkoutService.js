
import axios from "axios";

const API_URL = "http://localhost:8080/api/workouts";

class WorkoutService {
    async saveWorkout(workoutData) {
        const token = localStorage.getItem("authToken");
        console.log("XD#");

        if (!token) {
            throw new Error("Brak tokenu autoryzacji – użytkownik nie jest zalogowany");
        }

        try {
            // Wykonujemy zapytanie i czekamy na odpowiedź
            const response = await axios.post(API_URL, workoutData, {
                headers: {
                    "Authorization": `Bearer ${token}`,
                    "Content-Type": "application/json"
                }
            },
            console.log("DZIALA"),
            );

            // Jeśli dotarliśmy tutaj – zapytanie się udało (status 2xx)
            console.log("Workout zapisany pomyślnie!", response.data);
            console.log("DZIALA");
            return response.data; // zwracamy dane zwrócone przez serwer (np. zapisany workout z ID)

        } catch (error) {
            // Tutaj trafiamy przy błędach (np. 401, 400, 500, brak sieci itd.)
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
}

export default new WorkoutService();