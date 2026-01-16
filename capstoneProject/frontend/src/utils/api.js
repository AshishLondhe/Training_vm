const API_BASE_URL = 'http://localhost:8080/api'

export const apiRequest = async (endpoint, options = {}) => {
  const token = localStorage.getItem('token')
  const config = {
    headers: {
      'Content-Type': 'application/json',
      ...(token && { Authorization: `Bearer ${token}` }),
    },
    ...options,
  }
  const response = await fetch(`${API_BASE_URL}${endpoint}`, config)
  if (!response.ok) {
    throw new Error(`HTTP error! status: ${response.status}`)
  }
  return response.json()
}
