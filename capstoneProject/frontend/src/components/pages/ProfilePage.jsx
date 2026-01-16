import { useSelector } from 'react-redux'

function ProfilePage() {
  const user = useSelector(state => state.user)

  return (
    <div className="profile-page">
      <h2>User Profile</h2>
      <div className="profile-card">
        <div className="profile-avatar">
          <div className="avatar-placeholder">{user?.name?.charAt(0) || 'U'}</div>
        </div>
        <div className="profile-details">
          <h3>{user?.name}</h3>
          <p>{user?.email}</p>
          <p>Role: Admin</p>
          <p>Joined: January 2023</p>
        </div>
      </div>
      <div className="profile-settings">
        <h3>Account Settings</h3>
        <form>
          <label>
            Name:
            <input type="text" defaultValue={user?.name} />
          </label>
          <label>
            Email:
            <input type="email" defaultValue={user?.email} />
          </label>
          <button type="submit">Update Profile</button>
        </form>
      </div>
    </div>
  )
}

export default ProfilePage
