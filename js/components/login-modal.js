/**
 * LoginModal component
 * Displays a login modal with form
 */
import Component from "./component.js"
import RegisterModal from "./register-modal.js"
import AuthService from "../services/auth-service.js"
import DOM from "../utils/dom.js"
import Store from "../store/store.js"

class LoginModal extends Component {
  constructor() {
    super(null)

    this.state = {
      email: "",
      password: "",
      isLoading: false,
      error: "",
    }
  }

  show() {
    // Create modal container if it doesn't exist
    if (!this.container) {
      this.container = document.getElementById("modal-container")
      if (!this.container) {
        this.container = document.createElement("div")
        this.container.id = "modal-container"
        document.body.appendChild(this.container)
      }
    }

    // Render modal
    this.render()

    // Add body class to prevent scrolling
    document.body.classList.add("modal-open")
  }

  hide() {
    if (this.container) {
      // Remove modal
      this.container.innerHTML = ""

      // Remove body class
      document.body.classList.remove("modal-open")
    }
  }

  template() {
    // Clone template
    const template = document.getElementById("login-modal-template")
    if (!template) {
      console.error("Login modal template not found")
      return ""
    }

    const clone = template.content.cloneNode(true)
    const modalHtml = document.createElement("div")
    modalHtml.appendChild(clone)

    // Add error message if any
    if (this.state.error) {
      const errorDiv = document.createElement("div")
      errorDiv.className = "error-message"
      errorDiv.textContent = this.state.error

      const form = modalHtml.querySelector("#login-form")
      form.insertBefore(errorDiv, form.firstChild)
    }

    // Update button text if loading
    if (this.state.isLoading) {
      const submitButton = modalHtml.querySelector('button[type="submit"]')
      submitButton.textContent = "Logging in..."
      submitButton.disabled = true
    }

    return modalHtml.innerHTML
  }

  bindEvents() {
    // Close button
    const closeButton = this.container.querySelector(".close-modal-btn")
    if (closeButton) {
      closeButton.addEventListener("click", () => {
        this.hide()
      })
    }

    // Close on background click
    const modalOverlay = this.container.querySelector(".modal-overlay")
    if (modalOverlay) {
      modalOverlay.addEventListener("click", (e) => {
        if (e.target === modalOverlay) {
          this.hide()
        }
      })
    }

    // Form inputs
    const emailInput = this.container.querySelector("#email")
    if (emailInput) {
      emailInput.value = this.state.email
      emailInput.addEventListener("input", (e) => {
        this.state.email = e.target.value
      })
    }

    const passwordInput = this.container.querySelector("#password")
    if (passwordInput) {
      passwordInput.value = this.state.password
      passwordInput.addEventListener("input", (e) => {
        this.state.password = e.target.value
      })
    }

    // Form submission
    const form = this.container.querySelector("#login-form")
    if (form) {
      form.addEventListener("submit", (e) => {
        e.preventDefault()
        this.handleLogin()
      })
    }

    // Register link
    const registerLink = this.container.querySelector("#register-link")
    if (registerLink) {
      registerLink.addEventListener("click", (e) => {
        e.preventDefault()
        this.hide()
        const registerModal = new RegisterModal()
        registerModal.show()
      })
    }
  }

  async handleLogin() {
    this.setState({
      isLoading: true,
      error: "",
    })

    try {
      const { email, password } = this.state

      // Simple validation
      if (!email || !password) {
        throw new Error("Please fill in all fields")
      }

      // Login user
      await AuthService.login(email, password)

      // Hide modal
      this.hide()

      // Show success message
      DOM.showToast(`Welcome back, ${Store.getState().user.fullName}!`, "success")
    } catch (error) {
      this.setState({
        isLoading: false,
        error: error.message,
      })
    }
  }
}
