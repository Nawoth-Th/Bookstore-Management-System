/**
 * Header component
 * Main navigation and user menu
 */
import Component from "./component.js"
import Store from "../store.js"
import LoginModal from "./login-modal.js"
import AuthService from "../services/auth-service.js"
import Router from "../router.js"
import DOM from "../dom.js"

class Header extends Component {
  constructor(container) {
    super(container)

    // Subscribe to state changes
    this.subscribe("state:updated", this.handleStateUpdate.bind(this))

    // Initialize state
    this.state = {
      user: Store.getState().user,
      cart: Store.getState().cart,
      showMobileMenu: false,
      showUserDropdown: false,
    }
  }

  handleStateUpdate(state) {
    if (this.state.user !== state.user || JSON.stringify(this.state.cart) !== JSON.stringify(state.cart)) {
      this.setState({
        user: state.user,
        cart: state.cart,
      })
    }
  }

  template() {
    const { user, cart, showMobileMenu } = this.state
    const cartItemCount = cart.reduce((total, item) => total + item.quantity, 0)

    return `
      <div class="header-container">
        <div class="header-content">
          <div class="header-left">
            <button id="mobile-menu-button" class="mobile-menu-button" aria-label="Toggle menu">
              <i class="bi bi-list"></i>
            </button>
            
            <a href="/" class="logo">BOOKverse</a>
          </div>
          
          <nav class="main-nav desktop-only">
            <ul>
              <li><a href="/" class="nav-link">Home</a></li>
              <li><a href="/books" class="nav-link">Books</a></li>
              <li><a href="/categories" class="nav-link">Categories</a></li>
              ${user && user.isAdmin ? `<li><a href="/admin" class="nav-link admin-link">Admin</a></li>` : ""}
            </ul>
          </nav>
          
          <div class="header-right">
            <a href="/cart" class="cart-link" aria-label="Shopping cart">
              <i class="bi bi-cart"></i>
              <span id="cart-count" class="cart-count">${cartItemCount}</span>
            </a>
            
            ${
              user
                ? `
              <div class="user-menu">
                <button id="user-menu-button" class="user-menu-button">
                  <div class="avatar">${user.fullName ? user.fullName.charAt(0) : "U"}</div>
                </button>
                
                <div id="user-dropdown" class="user-dropdown ${this.state.showUserDropdown ? "show" : ""}">
                  <div class="user-info">
                    <p class="user-name">${user.fullName || "User"}</p>
                    <p class="user-email">${user.email}</p>
                  </div>
                  <ul class="user-links">
                    <li><a href="/profile">Profile</a></li>
                    <li><a href="/profile/orders">Orders</a></li>
                    <li><a href="/profile/saved-books">Saved Books</a></li>
                    ${user.isAdmin ? `<li><a href="/admin">Admin Dashboard</a></li>` : ""}
                    <li><button id="logout-button">Log out</button></li>
                  </ul>
                </div>
              </div>
            `
                : `
              <button id="login-button" class="login-button">
                <i class="bi bi-person"></i>
                Login
              </button>
            `
            }
          </div>
        </div>
        
        ${
          showMobileMenu
            ? `
          <nav class="mobile-menu">
            <ul>
              <li><a href="/" class="nav-link">Home</a></li>
              <li><a href="/books" class="nav-link">Books</a></li>
              <li><a href="/categories" class="nav-link">Categories</a></li>
              ${user && user.isAdmin ? `<li><a href="/admin" class="nav-link admin-link">Admin</a></li>` : ""}
            </ul>
          </nav>
        `
            : ""
        }
      </div>
    `
  }

  bindEvents() {
    // Mobile menu toggle
    const mobileMenuButton = document.getElementById("mobile-menu-button")
    if (mobileMenuButton) {
      mobileMenuButton.addEventListener("click", () => {
        this.setState({ showMobileMenu: !this.state.showMobileMenu })
      })
    }

    // User dropdown toggle
    const userMenuButton = document.getElementById("user-menu-button")
    if (userMenuButton) {
      userMenuButton.addEventListener("click", () => {
        this.setState({ showUserDropdown: !this.state.showUserDropdown })
      })

      // Close dropdown when clicking outside
      document.addEventListener("click", (e) => {
        if (
          userMenuButton &&
          !userMenuButton.contains(e.target) &&
          !document.getElementById("user-dropdown")?.contains(e.target)
        ) {
          this.setState({ showUserDropdown: false })
        }
      })
    }

    // Login button
    const loginButton = document.getElementById("login-button")
    if (loginButton) {
      loginButton.addEventListener("click", () => {
        this.showLoginModal()
      })
    }

    // Logout button
    const logoutButton = document.getElementById("logout-button")
    if (logoutButton) {
      logoutButton.addEventListener("click", () => {
        this.logout()
      })
    }
  }

  showLoginModal() {
    // Create login modal
    const loginModal = new LoginModal()
    loginModal.show()
  }

  logout() {
    // Clear user from store
    AuthService.logout()

    // Redirect to home
    Router.navigate("/")

    // Show toast
    DOM.showToast("You have been logged out successfully", "success")
  }
}
