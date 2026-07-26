import { NavLink } from 'react-router-dom'

function Navbar() {
  const linkClass = ({ isActive }) => (isActive ? 'nav-link active' : 'nav-link')

  return (
    <nav className="navbar">
      <div className="navbar-brand">SkillSync</div>
      <div className="navbar-links">
        <NavLink to="/" className={linkClass} end>Home</NavLink>
        <NavLink to="/users" className={linkClass}>Users</NavLink>
        <NavLink to="/offer-skill" className={linkClass}>Offer Skill</NavLink>
        <NavLink to="/want-skill" className={linkClass}>Want Skill</NavLink>
        <NavLink to="/matches" className={linkClass}>Matches</NavLink>
        <NavLink to="/sessions" className={linkClass}>Sessions</NavLink>
        <NavLink to="/schedule-session" className={linkClass}>Schedule</NavLink>
      </div>
    </nav>
  )
}

export default Navbar
