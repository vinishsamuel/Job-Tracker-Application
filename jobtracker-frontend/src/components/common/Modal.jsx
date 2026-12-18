import { useEffect } from 'react'
export default function Modal({ title, onClose, children, wide=false }) {
 useEffect(() => { const fn=e=>e.key==='Escape'&&onClose(); window.addEventListener('keydown',fn); document.body.style.overflow='hidden'; return()=>{window.removeEventListener('keydown',fn);document.body.style.overflow=''} },[onClose])
 return <div className="modal-backdrop-custom" onMouseDown={e=>e.target===e.currentTarget&&onClose()}><section className={`modal-panel ${wide?'modal-wide':''}`} role="dialog" aria-modal="true"><header className="modal-header"><h5>{title}</h5><button className="icon-button" onClick={onClose}><i className="bi bi-x-lg" /></button></header><div className="modal-body-custom">{children}</div></section></div>
}
