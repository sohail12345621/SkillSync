import { useState } from 'react'

function SessionCard({ session, onStatusChange, onRate }) {
  const [ratingInput, setRatingInput] = useState(session.rating || 5)

  return (
    <div className="card">
      <h3>Session #{session.id}</h3>
      <p><strong>Date:</strong> {session.date}</p>
      <p><strong>Time:</strong> {session.time}</p>
      <p><strong>Mode:</strong> {session.mode}</p>
      {session.meetingLink && (
        <p><strong>Link:</strong> <a href={session.meetingLink} target="_blank" rel="noreferrer">{session.meetingLink}</a></p>
      )}
      <p>
        <strong>Status:</strong>{' '}
        <span className={`badge badge-${session.status.toLowerCase()}`}>{session.status}</span>
      </p>
      {session.rating && <p><strong>Rating:</strong> {session.rating} / 5</p>}

      <div className="card-actions">
        <select
          value={session.status}
          onChange={(e) => onStatusChange(session.id, e.target.value)}
        >
          <option value="SCHEDULED">SCHEDULED</option>
          <option value="COMPLETED">COMPLETED</option>
          <option value="CANCELLED">CANCELLED</option>
        </select>

        {session.status === 'COMPLETED' && !session.rating && (
          <>
            <select value={ratingInput} onChange={(e) => setRatingInput(Number(e.target.value))}>
              {[1, 2, 3, 4, 5].map((n) => (
                <option key={n} value={n}>{n}</option>
              ))}
            </select>
            <button className="btn btn-primary" onClick={() => onRate(session.id, ratingInput)}>
              Rate
            </button>
          </>
        )}
      </div>
    </div>
  )
}

export default SessionCard
