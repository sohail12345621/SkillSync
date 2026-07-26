import { useEffect, useState } from 'react'
import axiosClient from '../api/axiosClient.js'
import UserCard from '../components/UserCard.jsx'
import FormInput from '../components/FormInput.jsx'

const emptyForm = { name: '', email: '', phone: '', location: '' }

function Users() {
  const [users, setUsers] = useState([])
  const [form, setForm] = useState(emptyForm)
  const [errors, setErrors] = useState({})
  const [editingId, setEditingId] = useState(null)
  const [loading, setLoading] = useState(false)
  const [message, setMessage] = useState('')

  const fetchUsers = async () => {
    setLoading(true)
    try {
      const res = await axiosClient.get('/users')
      setUsers(res.data)
    } catch (err) {
      setMessage('Failed to load users.')
    } finally {
      setLoading(false)
    }
  }

  useEffect(() => {
    fetchUsers()
  }, [])

  const validate = () => {
    const newErrors = {}
    if (!form.name.trim()) newErrors.name = 'Name is required'
    if (!form.email.trim()) newErrors.email = 'Email is required'
    else if (!/^\S+@\S+\.\S+$/.test(form.email)) newErrors.email = 'Email is invalid'
    if (!form.phone.trim()) newErrors.phone = 'Phone is required'
    if (!form.location.trim()) newErrors.location = 'Location is required'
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
      if (editingId) {
        await axiosClient.put(`/users/${editingId}`, form)
        setMessage('User updated successfully.')
      } else {
        await axiosClient.post('/users', form)
        setMessage('User created successfully.')
      }
      setForm(emptyForm)
      setEditingId(null)
      setErrors({})
      fetchUsers()
    } catch (err) {
      const backendMsg = err.response?.data?.message || 'Something went wrong.'
      setMessage(backendMsg)
    }
  }

  const handleEdit = (user) => {
    setForm({ name: user.name, email: user.email, phone: user.phone, location: user.location })
    setEditingId(user.id)
    setErrors({})
  }

  const handleDelete = async (id) => {
    if (!window.confirm('Delete this user?')) return
    try {
      await axiosClient.delete(`/users/${id}`)
      fetchUsers()
    } catch (err) {
      setMessage('Failed to delete user.')
    }
  }

  const handleCancel = () => {
    setForm(emptyForm)
    setEditingId(null)
    setErrors({})
  }

  return (
    <div className="page">
      <h1>Users</h1>

      <form className="form-card" onSubmit={handleSubmit}>
        <h2>{editingId ? 'Edit User' : 'Add User'}</h2>
        <FormInput label="Name" name="name" value={form.name} onChange={handleChange} error={errors.name} />
        <FormInput label="Email" name="email" type="email" value={form.email} onChange={handleChange} error={errors.email} />
        <FormInput label="Phone" name="phone" value={form.phone} onChange={handleChange} error={errors.phone} />
        <FormInput label="Location" name="location" value={form.location} onChange={handleChange} error={errors.location} />

        <div className="form-actions">
          <button type="submit" className="btn btn-primary">{editingId ? 'Update' : 'Create'}</button>
          {editingId && <button type="button" className="btn btn-secondary" onClick={handleCancel}>Cancel</button>}
        </div>
        {message && <p className="form-message">{message}</p>}
      </form>

      {loading ? (
        <p>Loading users...</p>
      ) : (
        <div className="grid">
          {users.map((user) => (
            <UserCard key={user.id} user={user} onEdit={handleEdit} onDelete={handleDelete} />
          ))}
        </div>
      )}
    </div>
  )
}

export default Users
