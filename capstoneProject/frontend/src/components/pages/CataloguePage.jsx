import { useState } from 'react'

function CataloguePage() {
  const products = [
    { id: 1, name: 'Product name', price: '$24.99', stock: 'In stock' },
    { id: 2, name: 'Product name', price: '$24.99', stock: 'In stock' },
    { id: 3, name: 'Product name', price: '$24.99', stock: 'In stock' },
    { id: 4, name: 'Product name', price: '$24.99', stock: 'In stock' },
    { id: 5, name: 'Product name', price: '$24.99', stock: 'In stock' },
    { id: 6, name: 'Product name', price: '$24.99', stock: 'In stock' }
  ]

  return (
    <div className="catalogue-page">
      <h2>Catalogue</h2>
      <div className="catalogue-controls">
        <div className="filters">
          <span>🔍 Filters</span>
        </div>
        <div className="sort">
          <label>Sort: <select><option>Popularity</option></select></label>
        </div>
      </div>

      <div className="catalogue-wrapper">
        <aside className="catalogue-filters">
          <h3>Category</h3>
          <div className="filter-item">
            <input type="checkbox" /> Vitamins
          </div>
          <div className="filter-item">
            <input type="checkbox" /> Pain Relief
          </div>
          <div className="filter-item">
            <input type="checkbox" /> Diabetes
          </div>

          <h3>Brand</h3>
          <div className="filter-item">
            <input type="checkbox" /> Brans A
          </div>
          <div className="filter-item">
            <input type="checkbox" /> Brand B
          </div>

          <h3>Price</h3>
          <div className="filter-item">
            <input type="checkbox" /> USD +10
          </div>
          <div className="filter-item">
            <input type="checkbox" /> USD 10-49
          </div>
        </aside>

        <div className="products-grid">
          {products.map(product => (
            <div key={product.id} className="product-card-large">
              <div className="product-image-large"></div>
              <h3>{product.name}</h3>
              <p className="product-price">{product.price}</p>
              <p className="product-stock">{product.stock}</p>
              <button className="add-to-cart-btn">Add to cart</button>
              <button className="details-btn">Details</button>
            </div>
          ))}
        </div>
      </div>
    </div>
  )
}

export default CataloguePage
