import React, { useState, useEffect } from 'react';
import { useNavigate } from 'react-router-dom';
import UserService from '../../services/userService';
import './MyProfilePage.css';
import {validatePassword} from '../../utils/validatepassword';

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
    const [passwordStatus, setPasswordStatus] = useState({ message: '', type: '' });

    const [passwordData, setPasswordData] = useState({
        currentPassword: '',
        newPassword: '',
        confirmPassword: ''
    });

    const navigate = useNavigate();
    const BIO_LIMIT = 200;

    const { score } = validatePassword(passwordData.newPassword);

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
            alert("Error during saving bio");
        }
    };

    const handlePasswordChange = async () => {
        setPasswordStatus({ message: '', type: '' });
        if (passwordData.newPassword !== passwordData.confirmPassword) {
            setPasswordStatus({ message: "Passwords are not identical!", type: 'error' });
            return;
        }
        if (score < 4) {
                    setPasswordStatus({
                        message: "Password too weak! Need 8+ chars, upper case, number & special char.",
                        type: 'error'
                    });
                    return;
                }
        try {

            await UserService.changePassword({
                currentPassword: passwordData.currentPassword,
                newPassword: passwordData.newPassword
            });
            setPasswordStatus({ message: "Password successfully changed!", type: 'success' });

            setTimeout(() => {
                        setIsChangingPassword(false);
                        setPasswordStatus({ message: '', type: '' });
                        setPasswordData({ currentPassword: '', newPassword: '', confirmPassword: '' });
                    }, 2000);
        } catch (error) {
            const errorMsg = error.response?.data?.message || "Error during changing password";
            setPasswordStatus({ message: errorMsg, type: 'error' });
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
           // alert("Photo updated!");
       } catch (error) {
           // alert("Error updating photo");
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
                        Change Photo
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
                    <p className="profile-email">{profile.email || "no@email.com"}</p>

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
                                    <button onClick={handleSaveBio} className="btn-base btn-cyan" style={{ width: '120px' }}>Save</button>
                                    <button onClick={() => setIsEditing(false)} className="btn-base btn-gray" style={{ width: '120px' }}>Anuluj</button>
                                </div>
                            </>
                        ) : (
                            <>
                                <p className="profile-bio-text">{profile.bio || "No profile bio"}</p>
                                <button onClick={() => setIsEditing(true)} className="btn-base btn-blue" style={{ width: '160px', fontSize: '0.9rem' }}>Edit Bio</button>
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

                {/* Right panel password */}
                <div className="password-side-panel">
                    {!isChangingPassword ? (
                        <button
                            onClick={() => setIsChangingPassword(true)}
                            className="btn-base btn-dark-gray"
                            style={{ width: '100%', boxShadow: '0 4px 10px rgba(0,0,0,0.2)' }}
                        >
                            Change password
                        </button>
                    ) : (
                        <div className="password-panel-card">
                            <h3 className="password-panel-title">Change password</h3>
                           {passwordStatus.message && (
                                   <div className={`password-status-msg ${passwordStatus.type}`}>
                                       {passwordStatus.message}
                                   </div>
                               )}
                            <input
                                type="password"
                                placeholder="current password"
                                className="small-input"
                                value={passwordData.currentPassword}
                                onChange={(e) => setPasswordData({ ...passwordData, currentPassword: e.target.value })}
                            />
                            <input
                                type="password"
                                placeholder="new password"
                                className="small-input"
                                value={passwordData.newPassword}
                                onChange={(e) => setPasswordData({ ...passwordData, newPassword: e.target.value })}
                            />
                            <input
                                type="password"
                                placeholder="Repeat new password"
                                className="small-input"
                                value={passwordData.confirmPassword}
                                onChange={(e) => setPasswordData({ ...passwordData, confirmPassword: e.target.value })}
                            />
                            <button onClick={handlePasswordChange} className="btn-base btn-success" style={{ width: '100%', marginTop: '10px' }}>Save</button>
                            <button onClick={() => setIsChangingPassword(false)} className="btn-base btn-gray" style={{ width: '100%', marginTop: '10px' }}>Cancel</button>
                        </div>
                    )}
                </div>

            </div>
        </div>
    );
};

export default MyProfilePage;