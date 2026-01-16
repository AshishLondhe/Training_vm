import { useState } from 'react'
import { useDispatch } from 'react-redux'
import { login } from '../store/actions/authActions'

function Signup({ onNavigate }) {
  const [step, setStep] = useState(1)
  const [formData, setFormData] = useState({
    name: '',
    email: '',
    mobile: '',
    password: '',
    agreeTerms: false
  })
  const dispatch = useDispatch()

  const handleChange = (e) => {
    const { name, value, checked, type } = e.target
    setFormData({
      ...formData,
      [name]: type === 'checkbox' ? checked : value
    })
  }

  const handleSubmit = (e) => {
    e.preventDefault()
    if (formData.name && formData.email && formData.mobile && formData.password && formData.agreeTerms) {
      localStorage.setItem('userName', formData.name)
      dispatch(login({ name: formData.name, email: formData.email }))
      onNavigate('success')
    }
  }

  return (
    <div className="auth-page">
      <header className="auth-header">
        <div className="logo-small">🏥 BluWalls Medbudy</div>
      </header>
      <div className="auth-container">
        <div className="auth-form-wrapper">
          <h2>Create Your Account</h2>
          <div className="steps-indicator">
            <div className={`step ${step >= 1 ? 'active' : ''}`}>
              <span>1</span>
              <p>Account</p>
            </div>
            <div className={`step ${step >= 2 ? 'active' : ''}`}>
              <span>2</span>
              <p>Verify</p>
            </div>
            <div className={`step ${step >= 3 ? 'active' : ''}`}>
              <span>3</span>
              <p>Complete</p>
            </div>
          </div>

          <form onSubmit={handleSubmit} className="auth-form">
            <label>Name</label>
            <input
              type="text"
              name="name"
              placeholder="Enter your name"
              value={formData.name}
              onChange={handleChange}
              required
            />

            <label>Email</label>
            <input
              type="email"
              name="email"
              placeholder="Enter your email"
              value={formData.email}
              onChange={handleChange}
              required
            />

            <label>Mobile</label>
            <input
              type="tel"
              name="mobile"
              placeholder="Enter your mobile number"
              value={formData.mobile}
              onChange={handleChange}
              required
            />

            <label>Password</label>
            <input
              type="password"
              name="password"
              placeholder="Enter your password"
              value={formData.password}
              onChange={handleChange}
              required
            />

            <label className="checkbox">
              <input
                type="checkbox"
                name="agreeTerms"
                checked={formData.agreeTerms}
                onChange={handleChange}
              />
              I agree to the Terms and Conditions
            </label>

            <button type="submit" className="submit-btn">Create Account</button>

            <p className="login-link">Already have an account? <a href="#" onClick={(e) => { e.preventDefault(); onNavigate('login') }}>Login</a></p>

            <div className="divider">OR</div>

            <div className="social-login">
              <button type="button" className="social-btn google-btn">
                🔍 Sign up with Google
              </button>
              <button type="button" className="social-btn facebook-btn">
                f Sign up with Facebook
              </button>
            </div>
          </form>
        </div>
      </div>
    </div>
  )
}

export default Signup
