import axios from 'axios';

const API_URL = "http://localhost:8080/api/community";

class CommunityService {

    getFriendsFeed() {
        return axios.get(API_URL + "/feed");
    }
}

export default new CommunityService();