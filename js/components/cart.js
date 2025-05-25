/**
 * Cart component
 */
import Component from "./component.js"
import Store from "../store.js"
import DOM from "../dom.js"
import LoginModal from "./login-modal.js"
import Router from "../router.js"

class Cart extends Component {
  constructor(container) {
    super(container)

    // Subscribe to cart updates
    this.subscribe("cart:updated", this.handleCartUpdate.bind(this))

    // Initialize state
    this.state = {
      cart: Store.getState().cart,
      isLoading: false,
    }
  }

  handleCartUpdate(cart) {
    this.setState({ cart })
  }

  template() {
    const { cart, isLoading } = this.state

    if (isLoading) {
      return `
        <div class="cart-container">
          <div class="loading-spinner">Loading...</div>
        </div>
      `
    }

    if (!cart || cart.length === 0) {
      return `
        <div class="cart-container">
          <div class="cart-empty">
            <i class="bi bi-cart-x cart-empty-icon"></i>
            <h2>Your cart is empty</h2>
            <p>Looks like you haven't added any books to your cart yet.</p>
            <a href="/books" class="btn btn-primary">Browse Books</a>
          </div>
        </div>
      `
    }

    // Calculate totals
    const subtotal = cart.reduce((total, item) => total + item.price * item.quantity, 0)
    const tax = subtotal * 0.08 // 8% tax
    const shipping = subtotal > 50 ? 0 : 5.99
    const total = subtotal + tax + shipping

    return `
      <div class="cart-container">
        <h1>Your Cart</h1>
        
        <div class="cart-grid">
          <div class="cart-items">
            ${cart
              .map(
                (item) => `
              <div class="cart-item" data-id="${item.id}">
                <div class="cart-item-image">
                  <img src="${item.coverImage || "/images/book-cover-placeholder.jpg"}" alt="${item.title}">
                </div>
                <div class="cart-item-details">
                  <h3 class="cart-item-title">${item.title}</h3>
                  <p class="cart-item-author">by ${item.author}</p>
                  <p class="cart-item-price">${DOM.formatCurrency(item.price)}</p>
                </div>
                <div class="cart-item-quantity">
                  <button class="quantity-btn decrease-btn" data-id="${item.id}">-</button>
                  <span class="quantity">${item.quantity}</span>
                  <button class="quantity-btn increase-btn" data-id="${item.id}">+</button>
                </div>
                <div class="cart-item-total">
                  ${DOM.formatCurrency(item.price * item.quantity)}
                </div>
                <button class="remove-item-btn" data-id="${item.id}">
                  <i class="bi bi-x-circle"></i>
                </button>
              </div>
            `,
              )
              .join("")}
          </div>
          
          <div class="cart-summary">
            <h2>Order Summary</h2>
            <div class="summary-row">
              <span>Subtotal</span>
              <span>${DOM.formatCurrency(subtotal)}</span>
            </div>
            <div class="summary-row">
              <span>Tax (8%)</span>
              <span>${DOM.formatCurrency(tax)}</span>
            </div>
            <div class="summary-row">
              <span>Shipping</span>
              <span>${shipping === 0 ? "Free" : DOM.formatCurrency(shipping)}</span>
            </div>
            <div class="summary-row total">
              <span>Total</span>
              <span>${DOM.formatCurrency(total)}</span>
            </div>
            
            <button id="checkout-btn" class="btn btn-primary checkout-btn">
              Proceed to Checkout
            </button>
            
            <div class="continue-shopping">
              <a href="/books">Continue Shopping</a>
            </div>
          </div>
        </div>
      </div>
    `
  }

  bindEvents() {
    // Quantity buttons
    DOM.delegate(this.container, "click", ".increase-btn", (e) => {
      const id = e.target.dataset.id
      this.updateQuantity(id, 1)
    })

    DOM.delegate(this.container, "click", ".decrease-btn", (e) => {
      const id = e.target.dataset.id
      this.updateQuantity(id, -1)
    })

    // Remove buttons
    DOM.delegate(this.container, "click", ".remove-item-btn", (e) => {
      const id = e.target.closest(".remove-item-btn").dataset.id
      this.removeItem(id)
    })

    // Checkout button
    const checkoutBtn = this.container.querySelector("#checkout-btn")
    if (checkoutBtn) {
      checkoutBtn.addEventListener("click", () => {
        this.checkout()
      })
    }
  }

  updateQuantity(id, change) {
    const { cart } = this.state

    const updatedCart = cart.map((item) => {
      if (item.id === id) {
        const newQuantity = Math.max(1, item.quantity + change)
        return { ...item, quantity: newQuantity }
      }
      return item
    })

    Store.setState({ cart: updatedCart })
  }

  removeItem(id) {
    const { cart } = this.state

    const updatedCart = cart.filter((item) => item.id !== id)

    Store.setState({ cart: updatedCart })
    DOM.showToast("Item removed from cart", "info")
  }

  checkout() {
    // Check if user is logged in
    const { user } = Store.getState()

    if (!user) {
      // Show login modal
      const loginModal = new LoginModal()
      loginModal.show()
      return
    }

    // In a real app, this would navigate to checkout page
    Router.navigate("/checkout")
  }
}
