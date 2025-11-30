import { create } from 'zustand'
import { persist } from 'zustand/middleware'

export const useWorkoutStore = create(
    persist(
        (set, get) => ({
            // Stan
            exercises: [],
            startTime: null,
            secondsElapsed: 0,

            // Akcje
            addExercise: (exercise) =>
                set((state) => {
                    const exists = state.exercises.some(
                        (ex) => ex.exerciseDefinitionId === exercise.exerciseDefinitionId
                    )
                    if (exists) return state
                    return {
                        exercises: [...state.exercises, { ...exercise, tempId: Date.now() }],
                    }
                }),

            clearWorkout: () =>
                set({
                    exercises: [],
                    startTime: null,
                    secondsElapsed: 0,
                }),

            // Uruchamiamy timer (tylko raz)
            startTimer: () =>
                set((state) => ({
                    startTime: state.startTime || Date.now(),
                })),

            // Aktualizujemy czas co sekundę
            tick: () =>
                set((state) => {
                    if (!state.startTime) return state
                    const elapsed = Math.floor((Date.now() - state.startTime) / 1000)
                    return { secondsElapsed: elapsed }
                }),
        }),
        {
            name: 'workout-storage', // klucz w localStorage
        }
    )
)