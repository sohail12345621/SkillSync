function MatchCard({ match, onStatusChange }) {
  return (
    <div className="card">
      <h3>{match.requesterName} ⇄ {match.partnerName}</h3>
      <p><strong>Offers:</strong> {match.offeredSkillName}</p>
      <p><strong>Wants:</strong> {match.wantedSkillName}</p>
      <p>
        <strong>Status:</strong>{' '}
        <span className={`badge badge-${match.status.toLowerCase()}`}>{match.status}</span>
      </p>
      <div className="card-actions">
        <select
          value={match.status}
          onChange={(e) => onStatusChange(match.id, e.target.value)}
        >
          <option value="PENDING">PENDING</option>
          <option value="ACCEPTED">ACCEPTED</option>
          <option value="REJECTED">REJECTED</option>
          <option value="COMPLETED">COMPLETED</option>
        </select>
      </div>
    </div>
  )
}

export default MatchCard
