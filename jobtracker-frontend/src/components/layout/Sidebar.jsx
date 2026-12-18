import { NavLink } from 'react-router-dom'
const links = [
 ['/', 'bi-grid-1x2', 'Overview'],
 ['/applications', 'bi-briefcase', 'Applications'],
 ['/interviews', 'bi-calendar2-week', 'Interviews'],
 ['/reminders', 'bi-bell', 'Reminders']
]
export default function Sidebar() {
 return <aside className="sidebar"><div className="brand"><div className="brand-mark"><i className="bi bi-layers-half" /></div><span>trackly<span className="brand-dot">.</span></span></div>
 <div className="nav-caption">WORKSPACE</div><nav>{links.map(([to,icon,label])=><NavLink key={to} to={to} end={to==='/'} className={({isActive})=>`side-link ${isActive?'active':''}`}><i className={`bi ${icon}`} /><span>{label}</span>{label==='Applications'&&<span className="nav-arrow">↗</span>}</NavLink>)}</nav>
 <div className="sidebar-bottom"><div className="tip-card"><div className="tip-spark"><i className="bi bi-stars" /></div><strong>Stay on track</strong><p>Small steps every day lead to your next big opportunity.</p></div><div className="profile"><div className="profile-avatar">JD</div><div><strong>Job Seeker</strong><small>Your workspace</small></div><i className="bi bi-three-dots" /></div></div>
 </aside>
}
