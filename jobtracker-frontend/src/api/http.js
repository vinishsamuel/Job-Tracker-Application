import axios from 'axios'
const http = axios.create({
  baseURL: import.meta.env.VITE_API_BASE_URL || 'http://localhost:8080/api',
  headers: { 'Content-Type': 'application/json' },
  timeout: 15000
})
http.interceptors.response.use(
  response => response,
  error => {
    const message = error.response?.data?.message || error.response?.data?.error ||
      (error.code === 'ERR_NETWORK' ? 'Cannot reach the API. Check that the Spring Boot server is running.' : error.message)
    return Promise.reject(new Error(message))
  }
)
export default http
