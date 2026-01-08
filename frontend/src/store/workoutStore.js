import { create } from 'zustand'
import { persist } from 'zustand/middleware'
import WorkoutService from "../services/WorkoutService";

export const useWorkoutStore = create(
    persist(
        (set, get) => ({
            // Stan
            exercises: [],
            startTime: null,
            secondsElapsed: 0,
            name: "",
            description: "",


            addExercise: (exercise) =>
                set((state) => ({
                    exercises: [
                        ...state.exercises,
                        {
                            exerciseDefinitionId: exercise.exerciseDefinitionId,
                            name: exercise.name,
                            bodyPart: exercise.bodyPart || 'Full body',

                            tempId: crypto.randomUUID(),
                            sets: [],
                        },
                    ],
                })),
            removeExercise: (tempId) => set((state) => ({
                exercises: state.exercises.filter(ex => ex.tempId !== tempId)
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
            removeSet: (exerciseId, setIndex) => set((state) => ({
                exercises: state.exercises.map((ex) =>
                    ex.tempId === exerciseId
                        ? { ...ex, sets: ex.sets.filter((_, i) => i !== setIndex) }
                        : ex
                ),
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
                    secondsDuration: state.secondsElapsed || 0,
                    exercises: state.exercises.map(ex => ({
                                exerciseDefinitionId: ex.exerciseDefinitionId,
                                sets: ex.sets.map(s => ({
                                    reps: s.reps,
                                    weight: s.weight
                                }))
                            }))


                };
                console.log("Wysyłany payload:", payload);
                try {
                    const res = await WorkoutService.saveWorkout(payload);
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
            storage: {
                getItem: (name) => sessionStorage.getItem(name),
                setItem: (name, value) => sessionStorage.setItem(name, value),
                removeItem: (name) => sessionStorage.removeItem(name),
            },
        }
    )
)