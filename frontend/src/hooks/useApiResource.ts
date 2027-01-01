import { useCallback, useEffect, useState } from 'react'

export interface ApiResourceState<T> {
  data: T | null
  loading: boolean
  error: string | null
  retry: () => void
}

export function useApiResource<T>(
  fetcher: (signal: AbortSignal) => Promise<T>,
): ApiResourceState<T> {
  const [data, setData] = useState<T | null>(null)
  const [loading, setLoading] = useState(true)
  const [error, setError] = useState<string | null>(null)
  const [attempt, setAttempt] = useState(0)

  const retry = useCallback(() => {
    setLoading(true)
    setError(null)
    setAttempt((current) => current + 1)
  }, [])

  useEffect(() => {
    const controller = new AbortController()
    let active = true

    fetcher(controller.signal)
      .then((result) => {
        if (!active) return
        setData(result)
        setLoading(false)
      })
      .catch((err: unknown) => {
        if (!active || controller.signal.aborted) return
        const message = err instanceof Error ? err.message : 'Unable to load data'
        setError(message)
        setLoading(false)
      })

    return () => {
      active = false
      controller.abort()
    }
  }, [fetcher, attempt])

  return { data, loading, error, retry }
}
