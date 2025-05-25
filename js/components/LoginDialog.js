import { Component } from "../core/Component.js"
import { store } from "../app.js"

export class LoginDialog extends Component {
  constructor(container, props) {
    super(container, props)

    this.state = {
      email: "",
      password: "",
      isLoading: false,
      error: "",
    }
  }

  template() {
    return `
      <div class="fixed inset-0 bg-black bg-opacity-50 flex items-center justify-center z-50">
        <div class="bg-white rounded-lg shadow-xl max-w-md w-full mx-4">
          <div class="p-6">
            <div class="flex justify-between items-center mb-4">
              <h2 class="text-xl font-bold">Login to your account</h2>
              <button id="close-dialog" class="text-gray-500 hover:text-gray-700">
                <svg xmlns="http://www.w3.org/2000/svg" width="24" height="24" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2" stroke-linecap="round" stroke-linejoin="round" class="h-6 w-6">
                  <line x1="18" y1="6" x2="6" y2="18"></line>
                  <line x1="6" y1="6" x2="18" y2="18"></line>
                </svg>
              </button>
            </div>
            
            <p class="text-gray-600 mb-6">Enter your email and password to access your account.</p>
            
            ${
              this.state.error
                ? `
              <div class="bg-red-50 border-l-4 border-red-500 p-4 mb-6">
                <p class="text-red-700">${this.state.error}</p>
              </div>
            `
                : ""
            }
            
            <form id="login-form" class="space-y-4">
              <div>
                <label for="email" class="block text-sm font-medium text-gray-700 mb-1">Email</label>
                <input 
                  type="email" 
                  id="email" 
                  name="email" 
                  value="${this.state.email}" 
                  class="w-full px-3 py-2 border border-gray-300 rounded-md shadow-sm focus:outline-none focus:ring-primary focus:border-primary" 
                  placeholder="your@email.com" 
                  required
                />
              </div>
              
              <div>
                <label for="password" class="block text-sm font-medium text-gray-700 mb-1">Password</label>
                <input 
                  type="password" 
                  id="password" 
                  name="password" 
                  value="${this.state.password}" 
                  class="w-full px-3 py-2 border border-gray-300 rounded-md shadow-sm focus:outline-none focus:ring-primary focus:border-primary" 
                  required
                />
              </div>
              
              <button 
                type="submit" 
                class="w-full py-2 px-4 border border-transparent rounded-md shadow-sm text-white bg-primary hover:bg-primary-dark focus:outline-none focus:ring-2 focus:ring-offset-2 focus:ring-primary ${this.state.isLoading ? "opacity-75 cursor-not-allowed" : ""}"
                ${this.state.isLoading ? "disabled" : ""}
              >
                ${this.state.isLoading ? "Logging in..." : "Login"}
              </button>
            </form>
            
            <div class="mt-4 text-center text-sm text-gray-600">
              <p>Demo accounts:</p>
              <p>Admin: admin@literati.com / admin123</p>
              <p>User: john@example.com / user123</p>
            </div>
          </div>
        </div>
      </div>
    `
  }

  bindEvents() {
    // Close dialog
    const closeButton = document.getElementById("close-dialog")
    if (closeButton) {
      closeButton.addEventListener("click", () => {
        if (this.props.onClose) {
          this.props.onClose()
        }
      })
    }

    // Close on background click
    this.container.addEventListener("click", (e) => {
      if (e.target === this.container) {
        if (this.props.onClose) {
          this.props.onClose()
        }
      }
    })

    // Form inputs
    const emailInput = document.getElementById("email")
    if (emailInput) {
      emailInput.addEventListener("input", (e) => {
        this.setState({ email: e.target.value })
      })
    }

    const passwordInput = document.getElementById("password")
    if (passwordInput) {
      passwordInput.addEventListener("input", (e) => {
        this.setState({ password: e.target.value })
      })
    }

    // Form submission
    const form = document.getElementById("login-form")
    if (form) {
      form.addEventListener("submit", (e) => {
        e.preventDefault()
        this.handleLogin()
      })
    }
  }

  async handleLogin() {
    this.setState({ isLoading: true, error: "" })

    // Simulate API call
    await new Promise((resolve) => setTimeout(resolve, 1000))

    const { email, password } = this.state

    // Simple validation
    if (!email || !password) {
      this.setState({
        isLoading: false,
        error: "Please fill in all fields",
      })
      return
    }

    // Check credentials (in a real app, this would be an API call)
    if (email === "admin@literati.com" && password === "admin123") {
      // Admin login
      store.setState({
        user: {
          id: 1,
          name: "Admin User",
          email: "admin@literati.com",
          isAdmin: true,
        },
      })

      if (this.props.onClose) {
        this.props.onClose()
      }
    } else if (email === "john@example.com" && password === "user123") {
      // Regular user login
      store.setState({
        user: {
          id: 2,
          name: "John Doe",
          email: "john@example.com",
          isAdmin: false,
        },
      })

      if (this.props.onClose) {
        this.props.onClose()
      }
    } else {
      // Invalid credentials
      this.setState({
        isLoading: false,
        error: "Invalid email or password",
      })
    }
  }
}
