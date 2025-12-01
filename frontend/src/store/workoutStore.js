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
                set((state) => ({
                    exercises: [
                        ...state.exercises,
                        {
                            // Bezpieczne kopiowanie – tylko to, co potrzebne
                            exerciseDefinitionId: exercise.exerciseDefinitionId,
                            name: exercise.name,
                            bodyPart: exercise.bodyPart || 'Całe ciało',
                            tempId: Date.now(),
                            sets: [], // pusta tablica serii
                        },
                    ],
                })),
            addSet: (tempId, reps, weight) =>
                set((state) => ({
                    exercises: state.exercises.map((ex) => {
                        if (ex.tempId !== tempId) return ex

                        const safeReps = parseInt(reps) || 10
                        const safeWeight = parseFloat(weight) || 0

                        return {
                            ...ex,
                            sets: [...ex.sets, { reps: safeReps, weight: safeWeight }],
                        }
                    }),
                })),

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