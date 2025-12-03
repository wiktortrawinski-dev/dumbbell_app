import React, { useState } from 'react'
import { useNavigate } from 'react-router-dom'
import { useWorkoutStore } from '../../store/workoutStore'

const SaveWorkoutPage = () => {
    const navigate = useNavigate()
    const { setWorkoutDetails, saveWorkout, clearWorkout } = useWorkoutStore()

    const [localName, setLocalName] = useState('')
    const [localDesc, setLocalDesc] = useState('')

    const handleSave = async () => {
        if (!localName.trim()) {
            alert('Type workout name!')
            return
        }

        setWorkoutDetails(localName.trim(), localDesc.trim())

        const success = await saveWorkout()

        if (success) {
            alert('workout saved!')
            clearWorkout()
            navigate('/workouthistory')
        } else {
            alert('error while savinf workout.')
        }
    }

    return (
        <div style={{ maxWidth: '700px', margin: '0 auto', padding: '2rem' }}>
            <h1>Name and notes</h1>

            <input
                type="text"
                value={localName}
                onChange={(e) => setLocalName(e.target.value)}
                placeholder="Workout name"
            />

            <textarea
                value={localDesc}
                onChange={(e) => setLocalDesc(e.target.value)}
                placeholder="description"
            ></textarea>

            <button onClick={handleSave}>Save</button>
        </div>
    )
}

export default SaveWorkoutPage