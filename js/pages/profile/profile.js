/**
 * User Profile page
 */
import Component from "../../components/Component.js"
import Store from "../../store/Store.js"
import Router from "../../services/Router.js"
import DOM from "../../services/DOM.js"

class ProfilePage extends Component {
  constructor(container) {
    super(container)

    this.state = {
      user: Store.getState().user,
      activeTab: "overview",
      isLoading: false,
    }
  }

  template() {
    const { user, activeTab, isLoading } = this.state

    if (!user) {
      Router.navigate("/")
      return ""
    }

    if (isLoading) {
      return `
        <div class="loading-container">
          <div class="loading-spinner"></div>
          <p>Loading profile...</p>
        </div>
      `
    }

    return `
      <div class="profile-page">
        <div class="profile-header">
          <h1>My Profile</h1>
        </div>
        
        <div class="profile-container">
          <div class="profile-sidebar">
            <div class="profile-user-info">
              <div class="profile-avatar">
                ${user.fullName ? user.fullName.charAt(0) : "U"}
              </div>
              <div class="profile-user-details">
                <h3>${user.fullName || "User"}</h3>
                <p>${user.email}</p>
              </div>
            </div>
            
            <nav class="profile-nav">
              <ul>
                <li class="${activeTab === "overview" ? "active" : ""}">
                  <a href="#overview" data-tab="overview">
                    <i class="bi bi-person"></i> Overview
                  </a>
                </li>
                <li class="${activeTab === "orders" ? "active" : ""}">
                  <a href="#orders" data-tab="orders">
                    <i class="bi bi-box"></i> Orders
                  </a>
                </li>
                <li class="${activeTab === "saved-books" ? "active" : ""}">
                  <a href="#saved-books" data-tab="saved-books">
                    <i class="bi bi-heart"></i> Saved Books
                  </a>
                </li>
                <li class="${activeTab === "reviews" ? "active" : ""}">
                  <a href="#reviews" data-tab="reviews">
                    <i class="bi bi-star"></i> Reviews
                  </a>
                </li>
                <li class="${activeTab === "settings" ? "active" : ""}">
                  <a href="#settings" data-tab="settings">
                    <i class="bi bi-gear"></i> Settings
                  </a>
                </li>
              </ul>
            </nav>
          </div>
          
          <div class="profile-content" id="profile-content">
            <!-- Tab content will be rendered here -->
          </div>
        </div>
      </div>
    `
  }

  bindEvents() {
    // Tab navigation
    const tabLinks = this.container.querySelectorAll(".profile-nav a")
    tabLinks.forEach((link) => {
      link.addEventListener("click", (e) => {
        e.preventDefault()
        const tab = e.currentTarget.dataset.tab
        this.setActiveTab(tab)
      })
    })
  }

  setActiveTab(tab) {
    this.setState({ activeTab: tab })
    this.renderTabContent()
  }

  renderTabContent() {
    const contentContainer = document.getElementById("profile-content")
    if (!contentContainer) return

    const { activeTab, user } = this.state

    switch (activeTab) {
      case "overview":
        this.renderOverviewTab(contentContainer)
        break
      case "orders":
        this.renderOrdersTab(contentContainer)
        break
      case "saved-books":
        this.renderSavedBooksTab(contentContainer)
        break
      case "reviews":
        this.renderReviewsTab(contentContainer)
        break
      case "settings":
        this.renderSettingsTab(contentContainer)
        break
      default:
        this.renderOverviewTab(contentContainer)
    }
  }

  renderOverviewTab(container) {
    const { user } = this.state

    container.innerHTML = `
      <div class="profile-tab-content">
        <h2>Account Overview</h2>
        
        <div class="profile-overview-grid">
          <div class="profile-card">
            <div class="profile-card-header">
              <h3>Personal Information</h3>
              <button class="btn btn-sm btn-outline-primary edit-btn">
                <i class="bi bi-pencil"></i> Edit
              </button>
            </div>
            <div class="profile-card-content">
              <div class="profile-info-item">
                <span class="profile-info-label">Full Name</span>
                <span class="profile-info-value">${user.fullName || "Not provided"}</span>
              </div>
              <div class="profile-info-item">
                <span class="profile-info-label">Email</span>
                <span class="profile-info-value">${user.email}</span>
              </div>
              <div class="profile-info-item">
                <span class="profile-info-label">Phone</span>
                <span class="profile-info-value">${user.phone || "Not provided"}</span>
              </div>
            </div>
          </div>
          
          <div class="profile-card">
            <div class="profile-card-header">
              <h3>Shipping Address</h3>
              <button class="btn btn-sm btn-outline-primary edit-btn">
                <i class="bi bi-pencil"></i> Edit
              </button>
            </div>
            <div class="profile-card-content">
              ${
                user.address
                  ? `
                <p>${user.address.street}<br>
                ${user.address.city}, ${user.address.state} ${user.address.zip}<br>
                ${user.address.country}</p>
              `
                  : `
                <p>No shipping address provided</p>
                <button class="btn btn-sm btn-primary add-address-btn">
                  <i class="bi bi-plus"></i> Add Address
                </button>
              `
              }
            </div>
          </div>
        </div>
        
        <div class="profile-section">
          <h3>Recent Orders</h3>
          <div id="recent-orders-container">
            <p>You haven't placed any orders yet.</p>
            <a href="/books" class="btn btn-primary">Browse Books</a>
          </div>
        </div>
      </div>
    `
  }

  renderOrdersTab(container) {
    container.innerHTML = `
      <div class="profile-tab-content">
        <h2>My Orders</h2>
        
        <div class="orders-container">
          <p>You haven't placed any orders yet.</p>
          <a href="/books" class="btn btn-primary">Browse Books</a>
        </div>
      </div>
    `
  }

  renderSavedBooksTab(container) {
    container.innerHTML = `
      <div class="profile-tab-content">
        <h2>Saved Books</h2>
        
        <div class="saved-books-container">
          <p>You haven't saved any books yet.</p>
          <a href="/books" class="btn btn-primary">Browse Books</a>
        </div>
      </div>
    `
  }

  renderReviewsTab(container) {
    container.innerHTML = `
      <div class="profile-tab-content">
        <h2>My Reviews</h2>
        
        <div class="reviews-container">
          <p>You haven't written any reviews yet.</p>
          <a href="/books" class="btn btn-primary">Browse Books</a>
        </div>
      </div>
    `
  }

  renderSettingsTab(container) {
    container.innerHTML = `
      <div class="profile-tab-content">
        <h2>Account Settings</h2>
        
        <div class="settings-section">
          <h3>Change Password</h3>
          <form id="change-password-form" class="settings-form">
            <div class="form-group">
              <label for="current-password">Current Password</label>
              <input type="password" id="current-password" name="currentPassword" required>
            </div>
            <div class="form-group">
              <label for="new-password">New Password</label>
              <input type="password" id="new-password" name="newPassword" required>
            </div>
            <div class="form-group">
              <label for="confirm-password">Confirm New Password</label>
              <input type="password" id="confirm-password" name="confirmPassword" required>
            </div>
            <button type="submit" class="btn btn-primary">Update Password</button>
          </form>
        </div>
        
        <div class="settings-section">
          <h3>Email Preferences</h3>
          <form id="email-preferences-form" class="settings-form">
            <div class="form-check">
              <input type="checkbox" id="newsletter" name="newsletter" checked>
              <label for="newsletter">Subscribe to newsletter</label>
            </div>
            <div class="form-check">
              <input type="checkbox" id="order-updates" name="orderUpdates" checked>
              <label for="order-updates">Order updates</label>
            </div>
            <div class="form-check">
              <input type="checkbox" id="promotions" name="promotions" checked>
              <label for="promotions">Promotions and deals</label>
            </div>
            <button type="submit" class="btn btn-primary">Save Preferences</button>
          </form>
        </div>
        
        <div class="settings-section danger-zone">
          <h3>Danger Zone</h3>
          <button id="delete-account-btn" class="btn btn-danger">Delete Account</button>
        </div>
      </div>
    `

    // Bind events for settings forms
    const changePasswordForm = document.getElementById("change-password-form")
    if (changePasswordForm) {
      changePasswordForm.addEventListener("submit", (e) => {
        e.preventDefault()
        DOM.showToast("Password updated successfully", "success")
      })
    }

    const emailPreferencesForm = document.getElementById("email-preferences-form")
    if (emailPreferencesForm) {
      emailPreferencesForm.addEventListener("submit", (e) => {
        e.preventDefault()
        DOM.showToast("Email preferences saved", "success")
      })
    }

    const deleteAccountBtn = document.getElementById("delete-account-btn")
    if (deleteAccountBtn) {
      deleteAccountBtn.addEventListener("click", () => {
        if (confirm("Are you sure you want to delete your account? This action cannot be undone.")) {
          // In a real app, this would call an API
          Store.setState({ user: null })
          Router.navigate("/")
          DOM.showToast("Your account has been deleted", "info")
        }
      })
    }
  }

  initChildren() {
    this.renderTabContent()
  }
}
