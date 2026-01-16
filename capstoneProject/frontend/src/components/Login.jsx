import { useState } from 'react'
import { useDispatch } from 'react-redux'
import { login } from '../store/actions/authActions'

function Login({ onNavigate }) {
  const [email, setEmail] = useState('')
  const [password, setPassword] = useState('')
  const [rememberMe, setRememberMe] = useState(false)
  const dispatch = useDispatch()

  const handleSubmit = (e) => {
    e.preventDefault()
    if (email && password) {
      localStorage.setItem('userName', email)
      dispatch(login({ email }))
    }
  }

  return (
    <div className="auth-page">
      <header className="auth-header">
        <div className="logo-small">🏥 BluWalls Medbudy</div>
      </header>
      <div className="auth-container">
        <div className="auth-form-wrapper">
          <h2>User Login</h2>
          <form onSubmit={handleSubmit} className="auth-form">
            <label>Email/Mobile</label>
            <input
              type="text"
              placeholder="Enter your email or mobile"
              value={email}
              onChange={(e) => setEmail(e.target.value)}
              required
            />

            <label>Password</label>
            <div className="password-input-wrapper">
              <input
                type="password"
                placeholder="Enter your password"
                value={password}
                onChange={(e) => setPassword(e.target.value)}
                required
              />
              <span className="eye-icon">👁️</span>
            </div>

            <div className="form-actions">
              <label className="checkbox">
                <input type="checkbox" checked={rememberMe} onChange={(e) => setRememberMe(e.target.checked)} />
                Remember Me
              </label>
              <a href="#" onClick={(e) => { e.preventDefault(); onNavigate('forgot') }} className="forgot-link">Forgot Password?</a>
            </div>

            <button type="submit" className="submit-btn">Login</button>
            
            <p className="otp-note">Space for OTP/2FA prompt</p>
          </form>
        </div>
      </div>
    </div>
  )
}

export default Login
