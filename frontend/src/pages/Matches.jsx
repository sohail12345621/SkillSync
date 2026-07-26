import { useEffect, useState } from 'react'
import axiosClient from '../api/axiosClient.js'
import MatchCard from '../components/MatchCard.jsx'

function Matches() {
  const [users, setUsers] = useState([])
  const [selectedUserId, setSelectedUserId] = useState('')
  const [matches, setMatches] = useState([])
  const [message, setMessage] = useState('')
  const [loading, setLoading] = useState(false)

  const fetchUsers = async () => {
    try {
      const res = await axiosClient.get('/users')
      setUsers(res.data)
    } catch (err) {
      setMessage('Failed to load users.')
    }
  }

  const fetchAllMatches = async () => {
    setLoading(true)
    try {
      const res = await axiosClient.get('/matches')
      setMatches(res.data)
    } catch (err) {
      setMessage('Failed to load matches.')
    } finally {
      setLoading(false)
    }
  }

  useEffect(() => {
    fetchUsers()
    fetchAllMatches()
  }, [])

  const handleFindMatches = async () => {
    if (!selectedUserId) {
      setMessage('Please select a user first.')
      return
    }
    setLoading(true)
    try {
      await axiosClient.post(`/matches/find/${selectedUserId}`)
      setMessage('Match search complete.')
      fetchAllMatches()
    } catch (err) {
      const backendMsg = err.response?.data?.message || 'Failed to find matches.'
      setMessage(backendMsg)
    } finally {
      setLoading(false)
    }
  }

  const handleStatusChange = async (matchId, status) => {
    try {
      await axiosClient.patch(`/matches/${matchId}/status`, { status })
      fetchAllMatches()
    } catch (err) {
      setMessage('Failed to update match status.')
    }
  }

  return (
    <div className="page">
      <h1>Matches</h1>

      <div className="form-card">
        <div className="form-group">
          <label htmlFor="selectedUserId">Find Matches For</label>
          <select
            id="selectedUserId"
            value={selectedUserId}
            onChange={(e) => setSelectedUserId(e.target.value)}
          >
            <option value="">-- Select User --</option>
            {users.map((u) => (
              <option key={u.id} value={u.id}>{u.name}</option>
            ))}
          </select>
        </div>
        <div className="form-actions">
          <button className="btn btn-primary" onClick={handleFindMatches}>Find Matches</button>
        </div>
        {message && <p className="form-message">{message}</p>}
      </div>

      {loading ? (
        <p>Loading matches...</p>
      ) : (
        <div className="grid">
          {matches.map((m) => (
            <MatchCard key={m.id} match={m} onStatusChange={handleStatusChange} />
          ))}
        </div>
      )}
    </div>
  )
}

export default Matches
