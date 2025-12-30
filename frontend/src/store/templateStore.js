import { create } from 'zustand';
import TemplateService from '../services/TemplateService';

export const useTemplateStore = create((set, get) => ({
    templateExercises: [],
    loading: false,
    error: null,

    addExerciseToTemplate: (exercise) => set((state) => ({
        templateExercises: [
            ...state.templateExercises,
            { ...exercise, tempId: Date.now() + Math.random() }
        ]
    })),

    removeExerciseFromTemplate: (tempId) => set((state) => ({
        templateExercises: state.templateExercises.filter(ex => ex.tempId !== tempId)
    })),

    clearTemplate: () => set({ templateExercises: [], error: null }),


    saveTemplate: async (title) => {
        const { templateExercises, clearTemplate } = get();

        set({ loading: true, error: null });

        const templateData = {
            title: title,
            exerciseIds: templateExercises.map(ex => ex.exerciseDefinitionId)
        };
        console.log(templateData);
        try {
            await TemplateService.saveTemplate(templateData);

            clearTemplate();
            set({ loading: false });
            return true;
        } catch (err) {
            set({ error: err.message, loading: false });
            return false;
        }
    }
}));