import { useDispatch } from 'react-redux'
import { login } from '../store/actions/authActions'

function SuccessPage({ onNavigate }) {
  const dispatch = useDispatch()

  const handleGoToLogin = () => {
    onNavigate('login')
  }

  const handleGoDashboard = () => {
    const userName = localStorage.getItem('userName')
    dispatch(login({ name: userName, email: userName }))
  }

  return (
    <div className="auth-page">
      <header className="auth-header">
        <div className="logo-small">🏥 BluWalls Medbudy</div>
      </header>
      <div className="auth-container">
        <div className="success-wrapper">
          <div className="success-icon">✓</div>
          <h2>Account Created!</h2>
          <p>You have successfully created your account, Please verify your email address to proceed to the next stage.</p>
          <button onClick={handleGoDashboard} className="submit-btn">Go to Dashboard</button>
          <button onClick={handleGoToLogin} className="secondary-btn">Back to Login</button>
        </div>
      </div>
    </div>
  )
}

export default SuccessPage
