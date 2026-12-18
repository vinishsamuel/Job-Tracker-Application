import { Outlet, useLocation } from 'react-router-dom'
import Sidebar from './Sidebar'
const titles = {'/':'Overview','/applications':'Applications','/interviews':'Interviews','/reminders':'Reminders'}
export default function AppLayout() {
 const location=useLocation()
 return <div className="app-shell"><Sidebar/><main className="main-area"><header className="topbar"><div className="mobile-brand"><i className="bi bi-layers-half"/> trackly.</div><div className="breadcrumb-line">Workspace <i className="bi bi-chevron-right"/> <strong>{titles[location.pathname] || 'Overview'}</strong></div><div className="topbar-right"><span className="today-label"><i className="bi bi-calendar3"/> {new Date().toLocaleDateString(undefined,{weekday:'short',month:'short',day:'numeric'})}</span><div className="top-avatar">JD</div></div></header><div className="page-content"><Outlet/></div><footer className="footer-line">Made for your next opportunity <span>✦</span></footer></main></div>
}
