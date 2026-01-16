function LandingPage({ onNavigate }) {
  return (
    <div className="landing-page">
      <header className="landing-header">
        <div className="logo">
          🏥 BluWalls
          <span>MEDICINE</span>
        </div>
      </header>
      <div className="landing-content">
        <h1>Connecting healthcare for businesses and consumers</h1>
        <p>Lorem ipsum dolor sit amet, consectetur adipiscing elit. Sed do eiusmod tempor incididunt ulloreo aliqua. Ut enim ad minim veniam, quis nostrus exercitation laboris loborfi ut eillo eem.</p>
        <div className="landing-cards">
          <div className="landing-card">
            <span>🏥</span>
            <h3>Medbudy</h3>
            <p>B2C</p>
          </div>
          <div className="landing-card">
            <span>📊</span>
            <h3>Medbiz</h3>
            <p>B2B</p>
          </div>
        </div>
      </div>
      <div className="landing-footer">
        <button onClick={() => onNavigate('signup')} className="cta-btn">Get Started</button>
      </div>
    </div>
  )
}

export default LandingPage
