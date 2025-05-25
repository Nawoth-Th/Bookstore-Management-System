/**
 * CartSummary component
 * Displays a summary of the cart with total, tax, and shipping
 */
import Component from "./component.js"
import Store from "../store.js"
import DOM from "../dom.js"
import AuthService from "../auth.js"
import LoginModal from "./login-modal.js"
import Router from "../router.js"

class CartSummary extends Component {
  constructor(container, props) {
    super(container, props)

    // Subscribe to cart updates
    this.subscribe("cart:updated", this.handleCartUpdate.bind(this))

    // Initialize state
    this.state = {
      cart: Store.getState().cart,
    }
  }

  handleCartUpdate(cart) {
    this.setState({ cart })
  }

  template() {
    const { cart } = this.state

    // Calculate totals
    const subtotal = cart.reduce((total, item) => total + item.price * item.quantity, 0)
    const tax = subtotal * 0.08 // 8% tax
    const shipping = subtotal > 50 ? 0 : 5.99
    const total = subtotal + tax + shipping

    return `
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
    `
  }

  bindEvents() {
    // Checkout button
    const checkoutBtn = this.container.querySelector("#checkout-btn")
    if (checkoutBtn) {
      checkoutBtn.addEventListener("click", () => {
        this.checkout()
      })
    }
  }

  checkout() {
    // Check if user is logged in
    if (!AuthService.isLoggedIn()) {
      // Show login modal
      const loginModal = new LoginModal()
      loginModal.show()
      return
    }

    // Navigate to checkout page
    Router.navigate("/checkout")
  }
}
