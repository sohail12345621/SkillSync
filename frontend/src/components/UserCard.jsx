function UserCard({ user, onEdit, onDelete }) {
  return (
    <div className="card">
      <h3>{user.name}</h3>
      <p><strong>Email:</strong> {user.email}</p>
      <p><strong>Phone:</strong> {user.phone}</p>
      <p><strong>Location:</strong> {user.location}</p>
      <div className="card-actions">
        <button className="btn btn-secondary" onClick={() => onEdit(user)}>Edit</button>
        <button className="btn btn-danger" onClick={() => onDelete(user.id)}>Delete</button>
      </div>
    </div>
  )
}

export default UserCard
