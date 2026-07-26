import { useEffect, useState } from 'react'
import axiosClient from '../api/axiosClient.js'
import FormInput from '../components/FormInput.jsx'

const emptyForm = { matchId: '', date: '', time: '', mode: '', meetingLink: '' }

function ScheduleSession() {
  const [matches, setMatches] = useState([])
  const [form, setForm] = useState(emptyForm)
  const [errors, setErrors] = useState({})
  const [message, setMessage] = useState('')

  const fetchMatches = async () => {
    try {
      const res = await axiosClient.get('/matches')
      setMatches(res.data.filter((m) => m.status === 'ACCEPTED' || m.status === 'PENDING'))
    } catch (err) {
      setMessage('Failed to load matches.')
    }
  }

  useEffect(() => {
    fetchMatches()
  }, [])

  const validate = () => {
    const newErrors = {}
    if (!form.matchId) newErrors.matchId = 'Please select a match'
    if (!form.date) newErrors.date = 'Date is required'
    if (!form.time) newErrors.time = 'Time is required'
    if (!form.mode) newErrors.mode = 'Mode is required'
    setErrors(newErrors)
    return Object.keys(newErrors).length === 0
  }

  const handleChange = (e) => {
    setForm({ ...form, [e.target.name]: e.target.value })
  }

  const handleSubmit = async (e) => {
    e.preventDefault()
    if (!validate()) return

    try {
      await axiosClient.post('/sessions', { ...form, matchId: Number(form.matchId) })
      setMessage('Session scheduled successfully.')
      setForm(emptyForm)
      setErrors({})
    } catch (err) {
      const backendMsg = err.response?.data?.message || 'Something went wrong.'
      setMessage(backendMsg)
    }
  }

  return (
    <div className="page">
      <h1>Schedule Session</h1>

      <form className="form-card" onSubmit={handleSubmit}>
        <div className="form-group">
          <label htmlFor="matchId">Match</label>
          <select id="matchId" name="matchId" value={form.matchId} onChange={handleChange}>
            <option value="">-- Select Match --</option>
            {matches.map((m) => (
              <option key={m.id} value={m.id}>
                {m.requesterName} ⇄ {m.partnerName} ({m.offeredSkillName})
              </option>
            ))}
          </select>
          {errors.matchId && <span className="error-text">{errors.matchId}</span>}
        </div>

        <FormInput label="Date" name="date" type="date" value={form.date} onChange={handleChange} error={errors.date} />
        <FormInput label="Time" name="time" type="time" value={form.time} onChange={handleChange} error={errors.time} />

        <div className="form-group">
          <label htmlFor="mode">Mode</label>
          <select id="mode" name="mode" value={form.mode} onChange={handleChange}>
            <option value="">-- Select Mode --</option>
            <option value="ONLINE">Online</option>
            <option value="OFFLINE">Offline</option>
          </select>
          {errors.mode && <span className="error-text">{errors.mode}</span>}
        </div>

        <FormInput
          label="Meeting Link (optional)"
          name="meetingLink"
          value={form.meetingLink}
          onChange={handleChange}
          placeholder="https://meet.example.com/..."
        />

        <div className="form-actions">
          <button type="submit" className="btn btn-primary">Schedule</button>
        </div>
        {message && <p className="form-message">{message}</p>}
      </form>
    </div>
  )
}

export default ScheduleSession
