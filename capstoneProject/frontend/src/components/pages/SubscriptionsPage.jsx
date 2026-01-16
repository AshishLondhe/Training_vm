function SubscriptionsPage() {
  return (
    <div className="subscriptions-page">
      <h2>Subscriptions</h2>
      <p className="breadcrumb">Home &gt; Subscriptions</p>

      <div className="subscription-tabs">
        <button className="tab-btn active">Diabetes</button>
        <button className="tab-btn">Wellness</button>
        <button className="tab-btn">Heart Care</button>
        <button className="tab-btn">Skin Care</button>
        <button className="tab-btn">Immunity</button>
        <button className="tab-btn">+</button>
      </div>

      <div className="subscriptions-wrapper">
        <div className="create-subscription">
          <h3>Create subscription</h3>
          <p>
            Add to Subscription{" "}
            <span className="price">$18</span>
          </p>
          <label>Frequency</label>
          <select className="frequency-select">
            <option>Monthly</option>
          </select>
          <p>
            Product name{" "}
            <span className="price">Price</span>{" "}
            <span className="quantity">Quantity</span>
          </p>
          <div className="product-row">
            <span>Aspirin</span>
            <span>$18</span>
            <span>1</span>
          </div>
          <button className="save-subscription-btn">Save Subscription</button>
          <button className="cancel-btn">Cancel</button>
        </div>

        <div className="active-subscriptions">
          <h3>Active subscriptions</h3>
          <div className="subscription-item">
            <p>BP-Care</p>
            <p className="next-date">Next 12 Dec</p>
            <button className="pause-btn">Pause</button>
            <button className="skip-btn">Skip Next</button>
            <button className="cancel-subscription-btn">Cancel</button>
          </div>
          <div className="subscription-item">
            <p>Wellness</p>
            <p className="next-date">Next 12 Dec</p>
            <button className="pause-btn">Pause</button>
            <button className="skip-btn">Skip Next</button>
            <button className="cancel-subscription-btn">Cancel</button>
          </div>
        </div>
      </div>
    </div>
  )
}

export default SubscriptionsPage
