import { Component } from "../core/Component.js"
import { store } from "../app.js"
import { LoginDialog } from "./LoginDialog.js"

export class HeaderComponent extends Component {
  constructor(container) {
    super(container)

    // Initialize state
    this.state = {
      showMobileMenu: false,
      showLoginDialog: false,
    }

    // Subscribe to store changes
    this.unsubscribe = store.subscribe((state) => {
      this.user = state.user
      this.render()
    })

    // Get initial user state
    this.user = store.getState().user
  }

  template() {
    return `
      <div class="sticky top-0 z-50 w-full border-b bg-background/95 backdrop-blur supports-[backdrop-filter]:bg-background/60">
        <div class="container flex h-16 items-center">
          <div class="md:hidden mr-2">
            <button id="mobile-menu-button" class="p-2">
              <svg xmlns="http://www.w3.org/2000/svg" width="24" height="24" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2" stroke-linecap="round" stroke-linejoin="round" class="h-5 w-5">
                <line x1="3" y1="12" x2="21" y2="12"></line>
                <line x1="3" y1="6" x2="21" y2="6"></line>
                <line x1="3" y1="18" x2="21" y2="18"></line>
              </svg>
              <span class="sr-only">Toggle menu</span>
            </button>
            
            ${
              this.state.showMobileMenu
                ? `
              <div id="mobile-menu" class="absolute top-16 left-0 w-full bg-background border-b shadow-lg">
                <nav class="container py-4">
                  <ul class="space-y-4">
                    <li><a href="/" class="text-lg font-semibold">Home</a></li>
                    <li><a href="/books" class="text-lg font-semibold">Books</a></li>
                    <li><a href="/categories" class="text-lg font-semibold">Categories</a></li>
                    ${
                      this.user && this.user.isAdmin
                        ? `
                      <li><a href="/admin" class="text-lg font-semibold text-primary">Admin Dashboard</a></li>
                    `
                        : ""
                    }
                  </ul>
                </nav>
              </div>
            `
                : ""
            }
          </div>
          
          <a href="/" class="mr-6 flex items-center space-x-2">
            <span class="font-bold text-xl">Literati</span>
          </a>
          
          <div class="hidden md:flex">
            <nav>
              <ul class="flex space-x-4">
                <li><a href="/" class="px-3 py-2 hover:text-primary">Home</a></li>
                <li><a href="/books" class="px-3 py-2 hover:text-primary">Books</a></li>
                <li><a href="/categories" class="px-3 py-2 hover:text-primary">Categories</a></li>
              </ul>
            </nav>
          </div>
          
          <div class="ml-auto flex items-center space-x-4">
            <a href="/cart" class="p-2">
              <svg xmlns="http://www.w3.org/2000/svg" width="24" height="24" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2" stroke-linecap="round" stroke-linejoin="round" class="h-5 w-5">
                <circle cx="9" cy="21" r="1"></circle>
                <circle cx="20" cy="21" r="1"></circle>
                <path d="M1 1h4l2.68 13.39a2 2 0 0 0 2 1.61h9.72a2 2 0 0 0 2-1.61L23 6H6"></path>
              </svg>
              <span class="sr-only">Shopping cart</span>
            </a>
            
            ${
              this.user
                ? `
              <div class="relative" id="user-menu-container">
                <button id="user-menu-button" class="relative h-8 w-8 rounded-full bg-primary text-white flex items-center justify-center">
                  ${this.user.name.charAt(0)}
                </button>
                
                <div id="user-dropdown" class="hidden absolute right-0 mt-2 w-56 bg-white border rounded-md shadow-lg">
                  <div class="p-2 border-b">
                    <p class="text-sm font-medium">${this.user.name}</p>
                    <p class="text-xs text-gray-500">${this.user.email}</p>
                  </div>
                  <ul class="py-1">
                    <li><a href="/profile" class="block px-4 py-2 hover:bg-gray-100">Profile</a></li>
                    <li><a href="/profile/orders" class="block px-4 py-2 hover:bg-gray-100">Orders</a></li>
                    <li><a href="/profile/favorites" class="block px-4 py-2 hover:bg-gray-100">Favorites</a></li>
                    ${
                      this.user.isAdmin
                        ? `
                      <li><a href="/admin" class="block px-4 py-2 hover:bg-gray-100">Admin Dashboard</a></li>
                    `
                        : ""
                    }
                    <li><button id="logout-button" class="block w-full text-left px-4 py-2 hover:bg-gray-100">Log out</button></li>
                  </ul>
                </div>
              </div>
            `
                : `
              <button id="login-button" class="flex items-center text-sm font-medium">
                <svg xmlns="http://www.w3.org/2000/svg" width="24" height="24" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2" stroke-linecap="round" stroke-linejoin="round" class="h-5 w-5 mr-2">
                  <path d="M20 21v-2a4 4 0 0 0-4-4H8a4 4 0 0 0-4 4v2"></path>
                  <circle cx="12" cy="7" r="4"></circle>
                </svg>
                Login
              </button>
            `
            }
          </div>
        </div>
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
    const userDropdown = document.getElementById("user-dropdown")
    if (userMenuButton && userDropdown) {
      userMenuButton.addEventListener("click", () => {
        userDropdown.classList.toggle("hidden")
      })

      // Close dropdown when clicking outside
      document.addEventListener("click", (e) => {
        if (!userMenuButton.contains(e.target) && !userDropdown.contains(e.target)) {
          userDropdown.classList.add("hidden")
        }
      })
    }

    // Login button
    const loginButton = document.getElementById("login-button")
    if (loginButton) {
      loginButton.addEventListener("click", () => {
        this.setState({ showLoginDialog: true })
      })
    }

    // Logout button
    const logoutButton = document.getElementById("logout-button")
    if (logoutButton) {
      logoutButton.addEventListener("click", () => {
        // Clear user from store
        store.setState({ user: null })

        // Redirect to home
        window.location.href = "/"
      })
    }
  }

  mountChildren() {
    // Mount login dialog if shown
    if (this.state.showLoginDialog) {
      const loginDialogContainer = document.createElement("div")
      loginDialogContainer.id = "login-dialog-container"
      document.body.appendChild(loginDialogContainer)

      const loginDialog = new LoginDialog("#login-dialog-container", {
        onClose: () => {
          this.setState({ showLoginDialog: false })
          document.body.removeChild(loginDialogContainer)
        },
      })

      loginDialog.render()
      this.children.push(loginDialog)
    }
  }

  destroy() {
    // Unsubscribe from store
    if (this.unsubscribe) {
      this.unsubscribe()
    }

    super.destroy()
  }
}
