// import axios from "axios";
// const API_URL = "http://localhost:8080/api/workouts";
//
// class WorkoutService {
//     async saveWorkout(workoutData) {
//         try {
//             const res = await axios.post(API_URL, workoutData);
//             return res.data;
//         } catch (err) {
//             // pokażemy więcej informacji
//             console.error("Axios error:", {
//                 message: err.message,
//                 status: err.response?.status,
//                 data: err.response?.data,
//                 headers: err.response?.headers,
//             });
//             throw err; // rzuć dalej aby store/komponent mógł to wyświetlić
//         }
//     }
// }

// export default new WorkoutService();


import axios from "axios";

const API_URL = "http://localhost:8080/api/workouts";

class WorkoutService {
    async saveWorkout(workoutData) {
        const token = localStorage.getItem("authToken");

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
            });

            // Jeśli dotarliśmy tutaj – zapytanie się udało (status 2xx)
            console.log("Workout zapisany pomyślnie!", response.data);
            return response.data; // zwracamy dane zwrócone przez serwer (np. zapisany workout z ID)

        } catch (error) {
            // Tutaj trafiamy przy błędach (np. 401, 400, 500, brak sieci itd.)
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
}

export default new WorkoutService();