/**
 * Main application initialization
 */
;(() => {
  // Initialize notification system
  const notificationContainer = document.createElement("div")
  notificationContainer.id = "notification-container"
  document.body.appendChild(notificationContainer)

  const notificationComponent = new Notification(notificationContainer)
  notificationComponent.render()

  // Initialize components
  function initComponents() {
    // Initialize header
    const header = new Header(document.getElementById("site-header"))
    header.render()

    // Initialize footer
    const footer = new Footer(document.getElementById("site-footer"))
    footer.render()
  }

  // Initialize router
  function initRouter() {
    // Home page
    Router.add("/", ({ params, query }) => {
      const homePage = new HomePage(document.getElementById("main-content"))
      homePage.render()
    })

    // Book details page
    Router.add("/book/:id", ({ params, query }) => {
      const bookDetailsPage = new BookDetailsPage(document.getElementById("main-content"), { params })
      bookDetailsPage.render()
    })

    // Cart page
    Router.add("/cart", ({ params, query }) => {
      const cartPage = new Cart(document.getElementById("main-content"))
      cartPage.render()
    })

    // Profile pages
    Router.add("/profile", ({ params, query }) => {
      // Check if user is logged in
      const { user } = Store.getState()

      if (!user) {
        Router.navigate("/")
        DOM.showToast("Please log in to view your profile", "error")
        return
      }

      const profilePage = new ProfilePage(document.getElementById("main-content"))
      profilePage.render()
    })

    // Admin pages
    Router.add("/admin", ({ params, query }) => {
      // Check if user is admin
      const { user } = Store.getState()

      if (!user || !user.isAdmin) {
        Router.navigate("/")
        DOM.showToast("Access denied. Admin privileges required.", "error")
        return
      }

      const adminDashboard = new AdminDashboard(document.getElementById("main-content"))
      adminDashboard.render()
    })

    Router.add("/admin/books", ({ params, query }) => {
      // Check if user is admin
      const { user } = Store.getState()

      if (!user || !user.isAdmin) {
        Router.navigate("/")
        DOM.showToast("Access denied. Admin privileges required.", "error")
        return
      }

      const adminBooks = new AdminBooks(document.getElementById("main-content"))
      adminBooks.render()
    })

    Router.add("/admin/books/new", ({ params, query }) => {
      // Check if user is admin
      const { user } = Store.getState()

      if (!user || !user.isAdmin) {
        Router.navigate("/")
        DOM.showToast("Access denied. Admin privileges required.", "error")
        return
      }

      const adminBookForm = new AdminBookForm(document.getElementById("main-content"), { isNew: true })
      adminBookForm.render()
    })

    Router.add("/admin/books/edit/:id", ({ params, query }) => {
      // Check if user is admin
      const { user } = Store.getState()

      if (!user || !user.isAdmin) {
        Router.navigate("/")
        DOM.showToast("Access denied. Admin privileges required.", "error")
        return
      }

      const adminBookForm = new AdminBookForm(document.getElementById("main-content"), {
        isNew: false,
        bookId: params.id,
      })
      adminBookForm.render()
    })

    Router.add("/admin/orders", ({ params, query }) => {
      // Check if user is admin
      const { user } = Store.getState()

      if (!user || !user.isAdmin) {
        Router.navigate("/")
        DOM.showToast("Access denied. Admin privileges required.", "error")
        return
      }

      const adminOrders = new AdminOrders(document.getElementById("main-content"))
      adminOrders.render()
    })

    Router.add("/admin/orders/:id", ({ params, query }) => {
      // Check if user is admin
      const { user } = Store.getState()

      if (!user || !user.isAdmin) {
        Router.navigate("/")
        DOM.showToast("Access denied. Admin privileges required.", "error")
        return
      }

      const adminOrderDetails = new AdminOrderDetails(document.getElementById("main-content"))
      adminOrderDetails.render()
    })
  }

  // Initialize the application
  function init() {
    initComponents()
    initRouter()
    Router.listen()
  }

  // Wait for the DOM to be ready
  document.addEventListener("DOMContentLoaded", () => {
    init()
  })
})()
