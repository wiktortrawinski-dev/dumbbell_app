import React, { useState, useEffect } from 'react';
import { useNavigate } from 'react-router-dom';
import UserService from '../../services/userService';
import './MyProfilePage.css';

const MyProfilePage = () => {
    const [profile, setProfile] = useState({
        username: '',
        email: '',
        bio: '',
        followersCount: 0,
        followingCount: 0,
        profilePictureUrl: ''
    });
    const [loading, setLoading] = useState(true);
    const [isEditing, setIsEditing] = useState(false);
    const [tempBio, setTempBio] = useState('');
    const [isChangingPassword, setIsChangingPassword] = useState(false);
    const [isUploading, setIsUploading] = useState(false);

    const [passwordData, setPasswordData] = useState({
        currentPassword: '',
        newPassword: '',
        confirmPassword: ''
    });

    const navigate = useNavigate();
    const BIO_LIMIT = 200;

    useEffect(() => {
        const fetchProfile = async () => {
            try {
                const data = await UserService.getMyProfile();
                setProfile(data);
                setTempBio(data.bio || '');
            } catch (error) {
                if (error.response?.status === 401) navigate('/login');
            } finally {
                setLoading(false);
            }
        };
        fetchProfile();
    }, [navigate]);

    const handleSaveBio = async () => {
        try {
            await UserService.updateBio(tempBio);
            setProfile({ ...profile, bio: tempBio });
            setIsEditing(false);
        } catch (error) {
            alert("Błąd podczas zapisywania bio");
        }
    };

    const handlePasswordChange = async () => {
        if (passwordData.newPassword !== passwordData.confirmPassword) {
            alert("Hasła nie są identyczne!");
            return;
        }
        try {

            await UserService.changePassword({
                currentPassword: passwordData.currentPassword,
                newPassword: passwordData.newPassword
            });
            alert("Hasło zmienione pomyślnie!");
            setIsChangingPassword(false);
            setPasswordData({ currentPassword: '', newPassword: '', confirmPassword: '' });
        } catch (error) {
            alert(error.response?.data || "Błąd podczas zmiany hasła");
        }
    };

   const handlePhotoUpload = async (event) => {
       const file = event.target.files[0];
       if (!file) return;

        setIsUploading(true);
       const formData = new FormData();
       formData.append('file', file);

       try {

           const data = await UserService.uploadPhoto(formData);


           setProfile({ ...profile, profilePictureUrl: data.photoUrl });
           alert("Zdjęcie zaktualizowane!");
       } catch (error) {
           alert("Błąd przesyłania zdjęcia");
           console.error(error);
       }finally{
           setIsUploading(false);
           }
   };

    const getInitials = (name) => name ? name.substring(0, 2).toUpperCase() : '?';

    if (loading) return <div className="loading-text">Ładowanie profilu...</div>;

    return (
        <div className="profile-container">
            <div className="profile-flex-wrapper">

                {/*  KARTA PROFILU */}
                <div className="profile-card">
                    {/* AWATAR  */}
                   <div className="profile-avatar">
                       {isUploading ? (
                           /* loader */
                           <span className="loader"></span>
                       ) : profile.profilePictureUrl ? (
                           <img
                               src={profile.profilePictureUrl}
                               alt="Avatar"
                               className="avatar-img"
                           />
                       ) : (
                           getInitials(profile.username)
                       )}
                   </div>


                    <button

                        className="btn-base btn-blue"
                        disabled={isUploading}
                        onClick={() => document.getElementById('photoInput').click()}

                        style={{
                            fontSize: '0.8rem',
                            padding: '5px 15px',
                            marginTop: '10px',
                            marginBottom: '15px',
                            width: 'auto'
                        }}
                    >
                        Zmień zdjęcie
                    </button>

                    {/* Ukryty input */}
                    <input
                        type="file"
                        id="photoInput"
                        style={{ display: 'none' }}
                        accept="image/*"
                        onChange={handlePhotoUpload}
                    />

                    <h1 className="profile-username">{profile.username || "User"}</h1>
                    <p className="profile-email">{profile.email || "brak@email.com"}</p>

                    <div className="profile-divider"></div>

                    {/* SEKCJA BIO */}
                    <div style={{ width: '100%', marginBottom: '30px' }}>
                        {isEditing ? (
                            <>
                                <textarea
                                    className="profile-textarea"
                                    value={tempBio}
                                    onChange={(e) => e.target.value.length <= BIO_LIMIT && setTempBio(e.target.value)}
                                    maxLength={BIO_LIMIT}
                                />
                                <div className="char-counter" style={{ color: tempBio.length >= BIO_LIMIT ? 'red' : '#888' }}>
                                    {tempBio.length} / {BIO_LIMIT}
                                </div>
                                <div className="profile-button-group">
                                    <button onClick={handleSaveBio} className="btn-base btn-cyan" style={{ width: '120px' }}>Zapisz</button>
                                    <button onClick={() => setIsEditing(false)} className="btn-base btn-gray" style={{ width: '120px' }}>Anuluj</button>
                                </div>
                            </>
                        ) : (
                            <>
                                <p className="profile-bio-text">{profile.bio || "Brak opisu profilu."}</p>
                                <button onClick={() => setIsEditing(true)} className="btn-base btn-blue" style={{ width: '160px', fontSize: '0.9rem' }}>Edytuj Bio</button>
                            </>
                        )}
                    </div>

                    <div className="profile-divider"></div>

                    {/* STATYSTYKI */}
                    <div className="stats-container">
                        <div className="stat-item">
                            <span className="stat-value">{profile.followersCount}</span>
                            <span className="stat-label">Followers</span>
                        </div>
                        <div className="stat-item">
                            <span className="stat-value">{profile.followingCount}</span>
                            <span className="stat-label">Following</span>
                        </div>
                    </div>
                </div>

                {/* PRAWA STRONA: PANEL ZMIANY HASŁA */}
                <div className="password-side-panel">
                    {!isChangingPassword ? (
                        <button
                            onClick={() => setIsChangingPassword(true)}
                            className="btn-base btn-dark-gray"
                            style={{ width: '100%', boxShadow: '0 4px 10px rgba(0,0,0,0.2)' }}
                        >
                            Zmień hasło
                        </button>
                    ) : (
                        <div className="password-panel-card">
                            <h3 className="password-panel-title">Zmień hasło</h3>
                            <input
                                type="password"
                                placeholder="Obecne hasło"
                                className="small-input"
                                value={passwordData.currentPassword}
                                onChange={(e) => setPasswordData({ ...passwordData, currentPassword: e.target.value })}
                            />
                            <input
                                type="password"
                                placeholder="Nowe hasło"
                                className="small-input"
                                value={passwordData.newPassword}
                                onChange={(e) => setPasswordData({ ...passwordData, newPassword: e.target.value })}
                            />
                            <input
                                type="password"
                                placeholder="Powtórz nowe hasło"
                                className="small-input"
                                value={passwordData.confirmPassword}
                                onChange={(e) => setPasswordData({ ...passwordData, confirmPassword: e.target.value })}
                            />
                            <button onClick={handlePasswordChange} className="btn-base btn-success" style={{ width: '100%', marginTop: '10px' }}>Zapisz</button>
                            <button onClick={() => setIsChangingPassword(false)} className="btn-base btn-gray" style={{ width: '100%', marginTop: '10px' }}>Anuluj</button>
                        </div>
                    )}
                </div>

            </div>
        </div>
    );
};

export default MyProfilePage;