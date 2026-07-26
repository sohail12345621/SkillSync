import { Routes, Route } from 'react-router-dom'
import Navbar from './components/Navbar.jsx'
import Home from './pages/Home.jsx'
import Users from './pages/Users.jsx'
import OfferSkill from './pages/OfferSkill.jsx'
import WantSkill from './pages/WantSkill.jsx'
import Matches from './pages/Matches.jsx'
import Sessions from './pages/Sessions.jsx'
import ScheduleSession from './pages/ScheduleSession.jsx'

function App() {
  return (
    <div className="app">
      <Navbar />
      <main className="main-content">
        <Routes>
          <Route path="/" element={<Home />} />
          <Route path="/users" element={<Users />} />
          <Route path="/offer-skill" element={<OfferSkill />} />
          <Route path="/want-skill" element={<WantSkill />} />
          <Route path="/matches" element={<Matches />} />
          <Route path="/sessions" element={<Sessions />} />
          <Route path="/schedule-session" element={<ScheduleSession />} />
        </Routes>
      </main>
    </div>
  )
}

export default App
