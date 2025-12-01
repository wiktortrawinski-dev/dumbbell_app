import axios from 'axios';

const API_URL = "http://localhost:8080/api/relationships";

class RelationshipService {

    unfollowUser(userId) {
        return axios.post(`${API_URL}/unfollow/${userId}`);
    }
}

export default new RelationshipService();