/**
 * Main application entry point
 */
document.addEventListener("DOMContentLoaded", () => {
  // Import necessary modules (assuming they are in separate files)
  // You might need to adjust the paths based on your project structure
  // For example:
  // import Header from './components/Header';
  // import Footer from './components/Footer';
  // import Router from './router';
  // ... and so on for other components and services

  // Declare variables for components
  const Header = window.Header // Assuming Header is available globally
  const Footer = window.Footer // Assuming Footer is available globally
  const Router = window.Router // Assuming Router is available globally
  const HomePage = window.HomePage // Assuming HomePage is available globally
  const BooksPage = window.BooksPage // Assuming BooksPage is available globally
  const BookDetailsPage = window.BookDetailsPage // Assuming BookDetailsPage is available globally
  const CartPage = window.CartPage
  const CheckoutPage = window.CheckoutPage
  const ProfilePage = window.ProfilePage
  const OrdersPage = window.OrdersPage
  const AdminDashboardPage = window.AdminDashboardPage
  const AdminBooksPage = window.AdminBooksPage
  const AdminOrdersPage = window.AdminOrdersPage
  const AdminUsersPage = window.AdminUsersPage
  const Notification = window.Notification
  const LoginModal = window.LoginModal
  const AuthService = window.AuthService
  const DOM = window.DOM

  // Initialize components
  const header = new Header("#site-header")
  header.render()

  const footer = new Footer("#site-footer")
  footer.render()

  const notification = new Notification("#notification-container")
  notification.render()

  // Initialize router
  Router.add("/", () => {
    const homePage = new HomePage("#main-content")
    homePage.render()
  })
    .add("/books", () => {
      const booksPage = new BooksPage("#main-content")
      booksPage.render()
    })
    .add("/book/:id", (params) => {
      const bookDetailsPage = new BookDetailsPage("#main-content", { bookId: params.params.id })
      bookDetailsPage.render()
    })
    .add("/cart", () => {
      const cartPage = new CartPage("#main-content")
      cartPage.render()
    })
    .add("/checkout", () => {
      // Check if user is logged in
      if (!AuthService.isLoggedIn()) {
        Router.navigate("/")
        const loginModal = new LoginModal()
        loginModal.show()
        return
      }

      const checkoutPage = new CheckoutPage("#main-content")
      checkoutPage.render()
    })
    .add("/profile", () => {
      // Check if user is logged in
      if (!AuthService.isLoggedIn()) {
        Router.navigate("/")
        const loginModal = new LoginModal()
        loginModal.show()
        return
      }

      const profilePage = new ProfilePage("#main-content")
      profilePage.render()
    })
    .add("/profile/orders", () => {
      // Check if user is logged in
      if (!AuthService.isLoggedIn()) {
        Router.navigate("/")
        const loginModal = new LoginModal()
        loginModal.show()
        return
      }

      const ordersPage = new OrdersPage("#main-content")
      ordersPage.render()
    })
    .add("/admin", () => {
      // Check if user is admin
      if (!AuthService.isAdmin()) {
        Router.navigate("/")
        DOM.showToast("You do not have permission to access the admin area", "error")
        return
      }

      const adminDashboardPage = new AdminDashboardPage("#main-content")
      adminDashboardPage.render()
    })
    .add("/admin/books", () => {
      // Check if user is admin
      if (!AuthService.isAdmin()) {
        Router.navigate("/")
        DOM.showToast("You do not have permission to access the admin area", "error")
        return
      }

      const adminBooksPage = new AdminBooksPage("#main-content")
      adminBooksPage.render()
    })
    .add("/admin/orders", () => {
      // Check if user is admin
      if (!AuthService.isAdmin()) {
        Router.navigate("/")
        DOM.showToast("You do not have permission to access the admin area", "error")
        return
      }

      const adminOrdersPage = new AdminOrdersPage("#main-content")
      adminOrdersPage.render()
    })
    .add("/admin/users", () => {
      // Check if user is admin
      if (!AuthService.isAdmin()) {
        Router.navigate("/")
        DOM.showToast("You do not have permission to access the admin area", "error")
        return
      }

      const adminUsersPage = new AdminUsersPage("#main-content")
      adminUsersPage.render()
    })
    .setNotFound(() => {
      document.getElementById("main-content").innerHTML = `
        <div class="container text-center py-5">
          <h1>404 - Page Not Found</h1>
          <p>The page you're looking for doesn't exist.</p>
          <a href="/" class="btn btn-primary">Go Home</a>
        </div>
      `
    })
    .init()
})
