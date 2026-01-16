function AddressesPage() {
  const addresses = [
    { id: 1, name: 'John Doe', street: '221B Baker Street', city: 'Pune, Maharashtra - 411001', phone: '9876543210', type: 'Home', isDefault: true },
    { id: 2, name: 'John Doe', street: '221B Baker Street', city: 'Pune, Maharashtra - 411001', phone: '9876543210', type: 'Home', isDefault: false },
    { id: 3, name: 'John Doe', street: '221B Baker Street', city: 'Pune, Maharashtra - 411001', phone: '9876543210', type: 'Home', isDefault: false },
    { id: 4, name: 'John Doe', street: '221B Baker Street', city: 'Pune, Maharashtra - 411001', phone: '9876543210', type: 'Home', isDefault: false }
  ]

  return (
    <div className="addresses-page">
      <div className="addresses-header">
        <h2>Manage addresses</h2>
        <button className="add-address-btn">+ Add new address</button>
      </div>

      <div className="addresses-grid">
        {addresses.map(address => (
          <div key={address.id} className="address-card">
            <div className="address-header">
              <h3>{address.name}</h3>
              {address.isDefault && <span className="default-badge">Default</span>}
            </div>
            <p>{address.street}</p>
            <p>{address.city}</p>
            <p>Phone: {address.phone}</p>
            <p>Type: {address.type}</p>
            <div className="address-actions">
              {!address.isDefault && <button className="set-default-btn">Set as default</button>}
              <button className="edit-btn">Edit</button>
              <button className="delete-btn">Delete</button>
            </div>
          </div>
        ))}
      </div>
    </div>
  )
}

export default AddressesPage
