import { createContext, useCallback, useContext, useState } from 'react'
const ToastContext = createContext(null)
export function ToastProvider({ children }) {
  const [toast, setToast] = useState(null)
  const notify = useCallback((message, type='success') => {
    setToast({ message, type, id: Date.now() })
    window.setTimeout(() => setToast(null), 3600)
  }, [])
  return <ToastContext.Provider value={notify}>{children}
    {toast && <div className={`toast-message ${toast.type}`} role="status"><i className={`bi ${toast.type === 'success' ? 'bi-check-circle-fill' : 'bi-exclamation-circle-fill'}`} />{toast.message}<button onClick={() => setToast(null)} aria-label="Dismiss"><i className="bi bi-x" /></button></div>}
  </ToastContext.Provider>
}
export const useToast = () => useContext(ToastContext)
