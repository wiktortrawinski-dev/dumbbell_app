import React, { useState, useEffect } from 'react';
import { useNavigate } from 'react-router-dom';
import UserService from '../../services/userService';

const MyProfilePage = () => {

    const [profile, setProfile] = useState({
        username: '',
        email: '',
        bio: '',
        followersCount: 0,
        followingCount: 0
    });

    const [loading, setLoading] = useState(true);
    const [isEditing, setIsEditing] = useState(false);
    const [tempBio, setTempBio] = useState('');

    const [hoverSave, setHoverSave] = useState(false);
    const [hoverCancel, setHoverCancel] = useState(false);
    const [hoverEdit, setHoverEdit] = useState(false);

    const navigate = useNavigate();
    const BIO_LIMIT = 200;

    useEffect(() => {
        const fetchProfile = async () => {
            try {
                const data = await UserService.getMyProfile();
                setProfile(data);
                setTempBio(data.bio || '');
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

    const handleSaveBio = async () => {
        try{
            await UserService.updateBio(tempBio);
            setProfile({...profile, bio: tempBio });
            setIsEditing(false);

            }catch(error){
                alert("error during saving bio");
                console.log(error);
                }
        };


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
            minHeight: '100vh',
            width: '100vh',
            display: 'flex',
            justifyContent: 'center',
            alignItems: 'center',
            backgroundColor: 'transparent',
            padding: '20px',
            boxSizing: 'border-box',
            position: 'absolute',
            top: -10,
            left: -200
        }}>

            {/* 2. KARTA PROFILU */}
            <div style={{
                backgroundColor: '#fff',
                width: '100%',
                maxWidth: '450px',
                minHeight: '700px',
                borderRadius: '20px',
                padding: '40px',
                boxShadow: '0 10px 25px rgba(0,0,0,0.3)',
                textAlign: 'center',
                display: 'flex',
                flexDirection: 'column',
                alignItems: 'center',
                justifyContent: 'center'
            }}>

                {/* circle */}
                <div style={{
                    width: '240px',
                    height: '240px',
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

                {/* firsthelpline*/}
                <div style={{ width: '100%', height: '3px', backgroundColor: '#eee', marginBottom: '25px' }}></div>

                {/* BIO */}
                <div style={{ width: '100%', marginBottom: '30px' }}>
                    {isEditing ? (
                        <>
                           <textarea
                               value={tempBio}
                               onChange={(e) => {
                                   if (e.target.value.length <= BIO_LIMIT) {
                                       setTempBio(e.target.value);
                                   }
                               }}
                               maxLength={BIO_LIMIT}
                               style={{
                                   width: '100%',
                                   height: '120px',
                                   padding: '15px',
                                   borderRadius: '15px',
                                   border: '1px solid #ddd',
                                   resize: 'none',
                                   fontFamily: 'inherit',
                                   boxSizing: 'border-box'
                               }}
                           />
                           {/* Licznik znaków */}
                           <div style={{ textAlign: 'right', fontSize: '0.8rem', color: tempBio.length >= BIO_LIMIT ? 'red' : '#888', marginTop: '5px' }}>
                               {tempBio.length} / {BIO_LIMIT}
                           </div>

                            <div style={{ marginTop: '15px' }}>
                                <button
                                    onClick={handleSaveBio}
                                    onMouseEnter={() => setHoverSave(true)}
                                    onMouseLeave={() => setHoverSave(false)}
                                    style={{
                                        ...buttonBaseStyle,
                                        backgroundColor: hoverSave ? '#357abd' : '#99cccc',
                                        transform: hoverSave ? 'scale(1.05)' : 'scale(1)',
                                        width: 'auto',
                                    }}
                                >
                                    Zapisz
                                </button>
                                <button
                                    onClick={() => setIsEditing(false)}
                                    onMouseEnter={() => setHoverCancel(true)}
                                    onMouseLeave={() => setHoverCancel(false)}
                                    style={{
                                        ...buttonBaseStyle,
                                        backgroundColor: hoverCancel ? '#bbb' : '#ccc',
                                        marginLeft: '15px',
                                        transform: hoverCancel ? 'scale(1.05)' : 'scale(1)',
                                         width: 'auto',
                                    }}
                                >
                                    Anuluj
                                </button>
                            </div>
                        </>
                    ) : (
                        <>
                            <p style={{ color: '#555', fontStyle: 'italic', padding: '0 20px', fontSize: '1.1rem' }}>
                                {profile.bio || "Brak opisu profilu."}
                            </p>
                            <button
                                onClick={() => setIsEditing(true)}
                                onMouseEnter={() => setHoverEdit(true)}
                                onMouseLeave={() => setHoverEdit(false)}
                                style={{
                                    ...buttonBaseStyle,
                                    backgroundColor: hoverEdit ? '#357abd' : '#4a90e2',
                                     width: 'auto',
                                    fontSize: '0.9rem',
                                    padding: '6px 25px',
                                    marginTop: '10px'
                                }}
                            >
                                Edytuj Bio
                            </button>
                        </>
                    )}
                </div>

                {/* helpingline */}
                <div style={{ width: '100%', height: '3px', backgroundColor: '#eee', marginBottom: '25px' }}></div>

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
const buttonBaseStyle = {
    padding: '10px 30px',
    borderRadius: '25px', // Mocno zaokrąglone rogi
    border: 'none',
    color: 'white',
    cursor: 'pointer',
    fontWeight: 'bold',
    transition: 'all 0.3s ease', // Płynne przejście efektów
    boxShadow: '0 4px 6px rgba(0,0,0,0.1)',
    outline: 'none'
};

const textareaStyle = {
    width: '100%',
    height: '120px',
    padding: '15px',
    borderRadius: '15px',
    border: '2px solid #eee',
    fontFamily: 'inherit',
    fontSize: '1rem',
    resize: 'none',
    transition: 'border-color 0.3s',
    boxSizing: 'border-box'
};
export default MyProfilePage;