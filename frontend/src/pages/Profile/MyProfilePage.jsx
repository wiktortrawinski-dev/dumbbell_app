import React, { useState, useEffect } from 'react';
import { useNavigate } from 'react-router-dom';
import UserService from '../../services/userService';

const MyProfilePage = () => {

    const [profile, setProfile] = useState({
        username: '',
        email: '',
        followersCount: 0,
        followingCount: 0
    });

    const [loading, setLoading] = useState(true);
    const navigate = useNavigate();

    useEffect(() => {
        const fetchProfile = async () => {
            try {
                const data = await UserService.getMyProfile();
                setProfile(data);
            } catch (error) {
                console.error('Error fetching profile', error);
                if (error.response && error.response.status === 401) {
                    navigate('/login');
                }
            } finally {
                setLoading(false);
            }
        };

        fetchProfile();
    }, [navigate]);


    const getInitials = (name) => {
        return name ? name.substring(0, 2).toUpperCase() : '?';
    };

    if (loading) return (
        <div style={{ color: 'white', textAlign: 'center', marginTop: '100px', fontSize: '1.2rem' }}>
            Ładowanie profilu...
        </div>
    );

    return (

        <div style={{
            minHeight: '90vh',
            display: 'flex',
            justifyContent: 'center',
            alignItems: 'center',
            backgroundColor: 'transparent',
            padding: '20px'
        }}>

            {/* 2. KARTA PROFILU */}
            <div style={{
                backgroundColor: '#fff',
                width: '100%',
                maxWidth: '450px',
                borderRadius: '20px',
                padding: '40px',
                boxShadow: '0 10px 25px rgba(0,0,0,0.3)',
                textAlign: 'center',
                display: 'flex',
                flexDirection: 'column',
                alignItems: 'center'
            }}>

                {/* circle */}
                <div style={{
                    width: '100px',
                    height: '100px',
                    backgroundColor: '#4a90e2',
                    color: 'white',
                    borderRadius: '50%',
                    display: 'flex',
                    justifyContent: 'center',
                    alignItems: 'center',
                    fontSize: '2.5rem',
                    fontWeight: 'bold',
                    marginBottom: '20px',
                    boxShadow: '0 4px 10px rgba(74, 144, 226, 0.4)'
                }}>

                </div>

                {/* DATA */}
                <h1 style={{
                    margin: '0 0 5px 0',
                    color: '#333',
                    fontSize: '2rem',
                    fontWeight: '700'
                }}>
                    {profile.username || "User"}
                </h1>

                <p style={{
                    margin: '0 0 30px 0',
                    color: '#888',
                    fontSize: '1rem'
                }}>
                    {profile.email || "brak@email.com"}
                </p>

                {/* helpingline */}
                <div style={{ width: '100%', height: '1px', backgroundColor: '#eee', marginBottom: '25px' }}></div>

                {/* Followers */}
                <div style={{
                    display: 'flex',
                    justifyContent: 'space-around',
                    width: '100%',
                    gap:'40px'
                }}>

                    {/* Followers */}
                    <div style={{ textAlign: 'center' }}>
                        <span style={{ display: 'block', fontSize: '1.8rem', fontWeight: 'bold', color: '#333' }}>
                            {profile.followersCount}
                        </span>
                        <span style={{ fontSize: '0.8rem', color: '#999', textTransform: 'uppercase', letterSpacing: '1px', fontWeight: 'bold' }}>
                            Followers
                        </span>
                    </div>

                    {/* Following */}
                    <div style={{ textAlign: 'center' }}>
                        <span style={{ display: 'block', fontSize: '1.8rem', fontWeight: 'bold', color: '#333' }}>
                            {profile.followingCount}
                        </span>
                        <span style={{ fontSize: '0.8rem', color: '#999', textTransform: 'uppercase', letterSpacing: '1px', fontWeight: 'bold' }}>
                            Following
                        </span>
                    </div>
                </div>

            </div>
        </div>
    );
};

export default MyProfilePage;