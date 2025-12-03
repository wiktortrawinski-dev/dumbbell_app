import { create } from 'zustand'
import { persist } from 'zustand/middleware'
import WorkoutService from "../services/WorkoutService.js";

export const useWorkoutStore = create(
    persist(
        (set, get) => ({
            // Stan
            exercises: [],
            startTime: null,
            secondsElapsed: 0,
            name: "",
            description: "",

            // Akcje
            addExercise: (exercise) =>
                set((state) => ({
                    exercises: [
                        ...state.exercises,
                        {

                            exerciseDefinitionId: exercise.exerciseDefinitionId,
                            name: exercise.name,
                            bodyPart: exercise.bodyPart || 'Full body',
                            tempId: Date.now(),
                            sets: [],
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


            startTimer: () =>
                set((state) => ({
                    startTime: state.startTime || Date.now(),
                })),

            setWorkoutDetails: (name, description) =>
                set({ name, description }),

            saveWorkout: async () => {
                const state = get();
                console.log(state.secondsElapsed)
                const payload = {
                    title: state.name,
                    notes: state.description,
                    workoutDate: state.startTime ? new Date(state.startTime).toISOString() : new Date().toISOString(),
                    durationSeconds: state.secondsElapsed || 0


                };
                console.log("111");
                try {
                    console.log("XD");
                    const res = await WorkoutService.saveWorkout(payload);
                    console.log("JD!");
                    return { ok: true, data: res };
                } catch (err) {

                    const info = {
                        message: err.message,
                        status: err.response?.status,
                        serverMessage: err.response?.data,
                    };
                    return { ok: false, error: info };
                }

            },
            tick: () =>
                set((state) => {
                    if (!state.startTime) return state
                    const elapsed = Math.floor((Date.now() - state.startTime) / 1000)
                    return { secondsElapsed: elapsed }
                }),
        }),
        {
            name: 'workout-storage',
        }
    )
)