import { useEffect, useState } from 'react'
import axiosClient from '../api/axiosClient.js'
import FormInput from '../components/FormInput.jsx'

const emptyForm = { userId: '', skillName: '', proficiencyLevel: '', description: '' }

function OfferSkill() {
  const [users, setUsers] = useState([])
  const [skills, setSkills] = useState([])
  const [form, setForm] = useState(emptyForm)
  const [errors, setErrors] = useState({})
  const [message, setMessage] = useState('')

  const fetchUsers = async () => {
    try {
      const res = await axiosClient.get('/users')
      setUsers(res.data)
    } catch (err) {
      setMessage('Failed to load users.')
    }
  }

  const fetchSkills = async () => {
    try {
      const res = await axiosClient.get('/skills-offered')
      setSkills(res.data)
    } catch (err) {
      setMessage('Failed to load offered skills.')
    }
  }

  useEffect(() => {
    fetchUsers()
    fetchSkills()
  }, [])

  const validate = () => {
    const newErrors = {}
    if (!form.userId) newErrors.userId = 'Please select a user'
    if (!form.skillName.trim()) newErrors.skillName = 'Skill name is required'
    if (!form.proficiencyLevel) newErrors.proficiencyLevel = 'Proficiency level is required'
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
      await axiosClient.post('/skills-offered', { ...form, userId: Number(form.userId) })
      setMessage('Skill offered successfully.')
      setForm(emptyForm)
      setErrors({})
      fetchSkills()
    } catch (err) {
      const backendMsg = err.response?.data?.message || 'Something went wrong.'
      setMessage(backendMsg)
    }
  }

  return (
    <div className="page">
      <h1>Offer a Skill</h1>

      <form className="form-card" onSubmit={handleSubmit}>
        <div className="form-group">
          <label htmlFor="userId">User</label>
          <select id="userId" name="userId" value={form.userId} onChange={handleChange}>
            <option value="">-- Select User --</option>
            {users.map((u) => (
              <option key={u.id} value={u.id}>{u.name}</option>
            ))}
          </select>
          {errors.userId && <span className="error-text">{errors.userId}</span>}
        </div>

        <FormInput label="Skill Name" name="skillName" value={form.skillName} onChange={handleChange} error={errors.skillName} />

        <div className="form-group">
          <label htmlFor="proficiencyLevel">Proficiency Level</label>
          <select id="proficiencyLevel" name="proficiencyLevel" value={form.proficiencyLevel} onChange={handleChange}>
            <option value="">-- Select Level --</option>
            <option value="BEGINNER">Beginner</option>
            <option value="INTERMEDIATE">Intermediate</option>
            <option value="ADVANCED">Advanced</option>
            <option value="EXPERT">Expert</option>
          </select>
          {errors.proficiencyLevel && <span className="error-text">{errors.proficiencyLevel}</span>}
        </div>

        <div className="form-group">
          <label htmlFor="description">Description</label>
          <textarea id="description" name="description" value={form.description} onChange={handleChange} rows={3} />
        </div>

        <div className="form-actions">
          <button type="submit" className="btn btn-primary">Offer Skill</button>
        </div>
        {message && <p className="form-message">{message}</p>}
      </form>

      <h2>Offered Skills</h2>
      <div className="grid">
        {skills.map((s) => (
          <div className="card" key={s.id}>
            <h3>{s.skillName}</h3>
            <p><strong>Level:</strong> {s.proficiencyLevel}</p>
            {s.description && <p>{s.description}</p>}
          </div>
        ))}
      </div>
    </div>
  )
}

export default OfferSkill
