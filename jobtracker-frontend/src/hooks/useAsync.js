import { useCallback, useEffect, useState } from 'react'
export function useAsync(fn, deps=[]) {
  const [data, setData] = useState(null), [loading, setLoading] = useState(true), [error, setError] = useState('')
  const refresh = useCallback(async () => {
    setLoading(true); setError('')
    try { setData(await fn()) } catch (e) { setError(e.message || 'Something went wrong') }
    finally { setLoading(false) }
  // eslint-disable-next-line react-hooks/exhaustive-deps
  }, deps)
  useEffect(() => { refresh() }, [refresh])
  return { data, setData, loading, error, refresh }
}
