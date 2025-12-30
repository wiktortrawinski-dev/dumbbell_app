import axios from 'axios';

const API_URL = 'http://localhost:8080/api/templates';

const TemplateService = {
    getAuthHeader: () => {
        const token = localStorage.getItem('authToken');
        return token ? { 'Authorization': `Bearer ${token}` } : {};
    },

    handleError: (error) => {
        console.error("Błąd API:", error);
        if (error.response) {
            throw new Error(error.response.data.message || `Błąd serwera: ${error.response.status}`);
        } else if (error.request) {
            throw new Error("Brak odpowiedzi od serwera. Sprawdź czy backend działa.");
        } else {
            throw new Error(error.message);
        }
    },

    getAllTemplates: async function() {
        try {
            console.log("Próba pobrania szablonów...");
            const response = await axios.get(API_URL, {
                headers: this.getAuthHeader()
            });
            console.log("Pobrano szablony:", response.data);
            return response.data;
        } catch (error) {
            return this.handleError(error);
        }
    },

    saveTemplate: async function(templateData) {
        try {
            const response = await axios.post(API_URL, templateData, {
                headers: {
                    ...this.getAuthHeader(),
                    'Content-Type': 'application/json'
                }
            });
            console.log("Template saved:", response.data);
            return response.data;
        } catch (error) {
            return this.handleError(error);
        }
    },

    deleteTemplate: async function(id) {
        try {
            await axios.delete(`${API_URL}/${id}`, {
                headers: this.getAuthHeader()
            });
        } catch (error) {
            return this.handleError(error);
        }
    }
};

export default TemplateService;