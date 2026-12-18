export default function EmptyState({ icon='bi-inbox', title='Nothing here yet', text='When you add something, it will appear here.' }) {
 return <div className="empty-state"><div className="empty-icon"><i className={`bi ${icon}`} /></div><h6>{title}</h6><p>{text}</p></div>
}
