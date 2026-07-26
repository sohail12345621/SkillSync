import { Link } from 'react-router-dom'

function Home() {
  return (
    <div className="page home-page">
      <h1>Welcome to SkillSync</h1>
      <p className="subtitle">Exchange skills, not money. Teach what you know, learn what you want.</p>

      <div className="home-grid">
        <Link to="/users" className="home-card">
          <h3>Users</h3>
          <p>Manage registered users</p>
        </Link>
        <Link to="/offer-skill" className="home-card">
          <h3>Offer a Skill</h3>
          <p>Share what you can teach</p>
        </Link>
        <Link to="/want-skill" className="home-card">
          <h3>Want a Skill</h3>
          <p>Tell us what you want to learn</p>
        </Link>
        <Link to="/matches" className="home-card">
          <h3>Matches</h3>
          <p>Find and view mutual matches</p>
        </Link>
        <Link to="/sessions" className="home-card">
          <h3>Sessions</h3>
          <p>Track scheduled exchange sessions</p>
        </Link>
        <Link to="/schedule-session" className="home-card">
          <h3>Schedule Session</h3>
          <p>Book a new session with a match</p>
        </Link>
      </div>
    </div>
  )
}

export default Home
