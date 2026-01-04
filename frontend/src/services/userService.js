import axios from 'axios';

const API_URL = "http://localhost:8080/api/users";

const getMyProfile = async() => {
    const token = localStorage.getItem("authToken");

    const response = await axios.get(`${API_URL}/me`, {
    headers: {
        'Authorization': `Bearer ${token}`
        }
    });
    return response.data;
}

const updateBio = async(newBioText) => {
    const token = localStorage.getItem('authToken');

    const response = await axios.put(`${API_URL}/me/bio`, {bio: newBioText}, {
            headers: {
                'Authorization': `Bearer ${token}`,
                'Content-Type': 'application/json'
            }
        });

    return response.data;
    };

const changePassword = async (passwordData) => {
    const token = localStorage.getItem('authToken');
    return await axios.put(`${API_URL}/me/password`, passwordData, {
        headers: {
            'Authorization': `Bearer ${token}`,
            'Content-Type': 'application/json'
        }
    });
};

export default {
        getMyProfile,
        updateBio,
        changePassword
        }