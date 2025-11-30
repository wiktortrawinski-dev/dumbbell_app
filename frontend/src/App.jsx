
import { BrowserRouter as Router, Routes, Route } from 'react-router-dom';

// 2.  komponenty, które będą wyświetlane jako strony
import HomePage from './pages/Auth/HomePage';
import LoginPage from './pages/Auth/LoginPage';
import RegisterPage from './pages/Auth/RegisterPage';
import CreateWorkoutPage from './pages/Workout/CreateWorkoutPage.jsx';
import WorkoutHistoryPage from "./pages/Workout/WorkoutHistoryPage.jsx";
import AddExercisePage from "./pages/Workout/AddExercisePage.jsx";
function App() {
  return (

    <Router>
      <div className="App">

        <Routes>
          
          {/* TRASA 1: Strona główna */}
          {/*  http://localhost:5173/ */}
          <Route 
            path="/" 
            element={<HomePage />} 
          />
          
          {/* TRASA 2: Logowanie */}
          {/*  http://localhost:5173/login */}
          <Route 
            path="/login" 
            element={<LoginPage />} 
          />
          
          {/* TRASA 3: Rejestracja */}
          {/* http://localhost:5173/register */}
          <Route 
            path="/register" 
            element={<RegisterPage />} 
          />
          
          {/* Tu można dodać inne trasy dla zalogowanych użytkowników, np.: */}
          {/* <Route path="/dashboard" element={<DashboardPage />} /> */}
            <Route
                path="/createworkout"
                element={<CreateWorkoutPage />}
            />
            <Route
                path="/workouthistory"
                element={<WorkoutHistoryPage />}
            />
            <Route
                path="/addexercise"
                element={<AddExercisePage />}
            />
        </Routes>
      </div>
    </Router>
  );
}

export default App;