import React,{useState,useEffect} from 'react';
import { useNavigate } from 'react-router-dom';
import { jwtDecode } from "jwt-decode";

const MyProfilePage = () => {



    const[username,setUsername] = useState('');

        useEffect(()=> {
            const token = localStorage.getItem('authToken');

            if(token){
                try {
                    const decoded = jwtDecode(token);
                    setUsername(decoded.sub);
                    }catch(error){
                        console.error('Failed to decode token',error);
                        }
                }
            },[]) //wykonaj tylko raz po wejsciu

    return (
       <div style={{
         maxWidth: '600px',
         margin: '2rem auto',
         position: 'relative'
       }}>
         <div style={{
           position: 'fixed',
           top: '80px',
           left: '20px'
         }}>
           <h1 style={{ margin: '0 0 5px 0' }}>My profile</h1>
           <h2 style={{ margin: 0, color: '#666' }}>Username: {username}</h2>
         </div>
       </div>
    );
};

export default MyProfilePage;