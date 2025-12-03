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

//const updateBio = async(newBioText) => {
//    const token = localStorage.getItem('authToken');
//
//    const payload = {
//    bio: newBioText
//    };
//    const response = await axios.put(`${API_URL}/me/bio`, payload, {
//            headers: {
//                'Authorization': `Bearer ${token}`,
//                'Content-Type': 'application/json'
//            }
//        });
//
//    return response.data;
//    }; error
export default {
        getMyProfile
        //updateBio
        }