import { titleCase } from '../../utils/format'
export default function StatusBadge({ status }) {
  const key = (status || 'unknown').toLowerCase()
  return <span className={`status-badge status-${key}`}>{titleCase(status || 'Unknown')}</span>
}
