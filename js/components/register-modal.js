/**
 * RegisterModal component
 * Displays a registration modal with form
 */
import Component from "./component.js"
import LoginModal from "./login-modal.js"
import Validation from "./validation.js"
import AuthService from "./auth-service.js"
import DOM from "./dom.js"

class RegisterModal extends Component {
  constructor() {
    super(null)

    this.state = {
      fullName: "",
      email: "",
      password: "",
      confirmPassword: "",
      isLoading: false,
      errors: {},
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
    const template = document.getElementById("register-modal-template")
    if (!template) {
      console.error("Register modal template not found")
      return ""
    }

    const clone = template.content.cloneNode(true)
    const modalHtml = document.createElement("div")
    modalHtml.appendChild(clone)

    // Add error messages if any
    if (Object.keys(this.state.errors).length > 0) {
      const form = modalHtml.querySelector("#register-form")

      // Add general error message
      if (this.state.errors.general) {
        const errorDiv = document.createElement("div")
        errorDiv.className = "error-message"
        errorDiv.textContent = this.state.errors.general
        form.insertBefore(errorDiv, form.firstChild)
      }

      // Add field-specific error messages
      Object.entries(this.state.errors).forEach(([field, message]) => {
        if (field !== "general") {
          const inputGroup = form.querySelector(`#${field}`).closest(".form-group")
          const errorSpan = document.createElement("span")
          errorSpan.className = "field-error"
          errorSpan.textContent = message
          inputGroup.appendChild(errorSpan)
        }
      })
    }

    // Update button text if loading
    if (this.state.isLoading) {
      const submitButton = modalHtml.querySelector('button[type="submit"]')
      submitButton.textContent = "Registering..."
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
    const fullNameInput = this.container.querySelector("#fullName")
    if (fullNameInput) {
      fullNameInput.value = this.state.fullName
      fullNameInput.addEventListener("input", (e) => {
        this.state.fullName = e.target.value
      })
    }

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

    const confirmPasswordInput = this.container.querySelector("#confirmPassword")
    if (confirmPasswordInput) {
      confirmPasswordInput.value = this.state.confirmPassword
      confirmPasswordInput.addEventListener("input", (e) => {
        this.state.confirmPassword = e.target.value
      })
    }

    // Form submission
    const form = this.container.querySelector("#register-form")
    if (form) {
      form.addEventListener("submit", (e) => {
        e.preventDefault()
        this.handleRegister()
      })
    }

    // Login link
    const loginLink = this.container.querySelector("#login-link")
    if (loginLink) {
      loginLink.addEventListener("click", (e) => {
        e.preventDefault()
        this.hide()
        const loginModal = new LoginModal()
        loginModal.show()
      })
    }
  }

  validateForm() {
    const { fullName, email, password, confirmPassword } = this.state
    const errors = {}

    // Validate full name
    if (!fullName.trim()) {
      errors.fullName = "Full name is required"
    }

    // Validate email
    if (!email.trim()) {
      errors.email = "Email is required"
    } else if (!Validation.isValidEmail(email)) {
      errors.email = "Please enter a valid email address"
    }

    // Validate password
    if (!password) {
      errors.password = "Password is required"
    } else if (password.length < 6) {
      errors.password = "Password must be at least 6 characters"
    }

    // Validate confirm password
    if (password !== confirmPassword) {
      errors.confirmPassword = "Passwords do not match"
    }

    return {
      isValid: Object.keys(errors).length === 0,
      errors,
    }
  }

  async handleRegister() {
    // Validate form
    const validation = this.validateForm()

    if (!validation.isValid) {
      this.setState({
        errors: validation.errors,
      })
      return
    }

    this.setState({
      isLoading: true,
      errors: {},
    })

    try {
      const { fullName, email, password } = this.state

      // Register user
      await AuthService.register({ fullName, email, password })

      // Hide modal
      this.hide()

      // Show success message
      DOM.showToast("Registration successful! Welcome to BOOKverse.", "success")
    } catch (error) {
      this.setState({
        isLoading: false,
        errors: { general: error.message },
      })
    }
  }
}
