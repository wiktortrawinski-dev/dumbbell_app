import { BrowserRouter as Router, Routes, Route, useLocation } from 'react-router-dom';
import axios from 'axios';
import EntryPage from './pages/Auth/EntryPage';
import LoginPage from './pages/Auth/LoginPage';
import RegisterPage from './pages/Auth/RegisterPage';
import CreateWorkoutPage from './pages/Workout/CreateWorkoutPage.jsx';
import WorkoutHistoryPage from "./pages/Workout/WorkoutHistoryPage.jsx";
import AddExercisePage from "./pages/Workout/AddExercisePage.jsx";
import Navbar from './Navbar';
import HomePage from "./pages/HomePage.jsx"
import CommunityPage from "./pages/Community/CommunityPage.jsx"
import StatsPage from "./pages/Statistics/StatsPage.jsx";
import MyProfilePage from "./pages/Profile/MyProfilePage.jsx"
import FriendProfilePage from "./pages/Profile/FriendProfilePage.jsx";
import PrivateRoute from './components/PrivateRoute.jsx';
import SaveWorkoutPage from './pages/Workout/SaveWorkoutPage.jsx'
import WorkoutDetailsPage from "./pages/Workout/WorkoutDetailsPage";
import TemplatesPage from "./pages/Workout/TemplatesPage";
import CreateTemplatePage from "./pages/Workout/CreateTemplatePage";

axios.interceptors.request.use(
    config => {

        const token = localStorage.getItem('authToken');


        if (token) {
            // dodaj do nagłówka Authorization w formacie Bearer
            config.headers.Authorization = `Bearer ${token}`;
        }

        return config;
    },
    error => {

        return Promise.reject(error);
    }
);
function AppWrapper() {
    const location = useLocation();

    const noNavbarPaths = ['/', '/register', '/login'];

    const showNavbar = !noNavbarPaths.includes(location.pathname);

    return (
        <div className="App">
            {showNavbar && <Navbar />}
            <div style={{ paddingTop: showNavbar ? '70px' : '0px' }}>
                <Routes>
                    {/*trasy publiczne*/}
                    <Route path="/" element={<EntryPage />} />
                    <Route path="/login" element={<LoginPage />}/>
                    <Route path="/register" element={<RegisterPage />} />

                    {/*trasy protected*/}
                    <Route element={<PrivateRoute />}>
                        <Route path="/createworkout" element={<CreateWorkoutPage />} />
                        <Route path="/workouthistory" element={<WorkoutHistoryPage />} />
                        <Route path="/addexercise" element={<AddExercisePage />} />
                        <Route path="/home" element={<HomePage />} />
                        <Route path="/feed" element={<CommunityPage />} />
                        <Route path="/profile" element={<MyProfilePage />} />
                        <Route path="/profile/:userId" element={<FriendProfilePage />} />
                        <Route path="/stats" element={<StatsPage />} />
                        <Route path="/saveworkout" element={<SaveWorkoutPage />} />
                        <Route path="/workout/:id" element={<WorkoutDetailsPage />} />
                        <Route path="/templates" element={<TemplatesPage />} />
                        <Route path="/templates/create" element={<CreateTemplatePage />} />
                    </Route>
                </Routes>
            </div>
        </div>
    );
}

function App() {
    return (
        <Router>
            <AppWrapper />
        </Router>
    );
}

export default App;