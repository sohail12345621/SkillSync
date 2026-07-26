import { useEffect, useState } from 'react'
import axiosClient from '../api/axiosClient.js'
import SessionCard from '../components/SessionCard.jsx'

function Sessions() {
  const [sessions, setSessions] = useState([])
  const [message, setMessage] = useState('')
  const [loading, setLoading] = useState(false)

  const fetchSessions = async () => {
    setLoading(true)
    try {
      const res = await axiosClient.get('/sessions')
      setSessions(res.data)
    } catch (err) {
      setMessage('Failed to load sessions.')
    } finally {
      setLoading(false)
    }
  }

  useEffect(() => {
    fetchSessions()
  }, [])

  const handleStatusChange = async (id, status) => {
    try {
      const session = sessions.find((s) => s.id === id)
      await axiosClient.put(`/sessions/${id}`, { ...session, status })
      fetchSessions()
    } catch (err) {
      setMessage('Failed to update session.')
    }
  }

  const handleRate = async (id, rating) => {
    try {
      await axiosClient.patch(`/sessions/${id}/rate`, { rating })
      fetchSessions()
    } catch (err) {
      const backendMsg = err.response?.data?.message || 'Failed to rate session.'
      setMessage(backendMsg)
    }
  }

  return (
    <div className="page">
      <h1>Sessions</h1>
      {message && <p className="form-message">{message}</p>}

      {loading ? (
        <p>Loading sessions...</p>
      ) : sessions.length === 0 ? (
        <p>No sessions scheduled yet.</p>
      ) : (
        <div className="grid">
          {sessions.map((s) => (
            <SessionCard key={s.id} session={s} onStatusChange={handleStatusChange} onRate={handleRate} />
          ))}
        </div>
      )}
    </div>
  )
}

export default Sessions
