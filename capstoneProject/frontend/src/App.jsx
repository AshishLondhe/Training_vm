import { useState } from 'react'
import { Provider, useSelector } from 'react-redux'
import store from './store/store'
import LandingPage from './components/LandingPage'
import Login from './components/Login'
import Signup from './components/Signup'
import SuccessPage from './components/SuccessPage'
import Dashboard from './components/Dashboard'
import './App.css'

function AppContent() {
  const [currentPage, setCurrentPage] = useState('landing')
  const isAuthenticated = useSelector(state => state.isAuthenticated)

  if (isAuthenticated) {
    return <Dashboard />
  }

  switch (currentPage) {
    case 'landing':
      return <LandingPage onNavigate={setCurrentPage} />
    case 'login':
      return <Login onNavigate={setCurrentPage} />
    case 'signup':
      return <Signup onNavigate={setCurrentPage} />
    case 'success':
      return <SuccessPage onNavigate={setCurrentPage} />
    default:
      return <LandingPage onNavigate={setCurrentPage} />
  }
}

function App() {
  return (
    <Provider store={store}>
      <AppContent />
    </Provider>
  )
}

export default App
