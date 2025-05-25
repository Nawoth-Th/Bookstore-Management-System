/**
 * Admin Dashboard page
 */
import Component from "../../Component.js"
import Store from "../../Store.js"
import Router from "../../Router.js"
import DOM from "../../DOM.js"

class AdminDashboard extends Component {
  constructor(container) {
    super(container)

    this.state = {
      user: Store.getState().user,
      stats: null,
      newOrders: [],
      topBooks: [],
      recentUsers: [],
      isLoading: true,
      error: null,
    }
  }

  async fetchData() {
    this.setState({ isLoading: true, error: null })

    try {
      // In a real app, this would be API calls
      // For now, use mock data
      await new Promise((resolve) => setTimeout(resolve, 500))

      const stats = {
        totalBooks: 156,
        uniqueBooks: 142,
        totalUsers: 87,
        totalOrders: 213,
      }

      const newOrders = [
        {
          orderId: "ORD12345678",
          userId: "John Doe",
          totalAmount: 54.97,
          orderDate: "2023-05-10",
        },
        {
          orderId: "ORD12345679",
          userId: "Jane Smith",
          totalAmount: 32.99,
          orderDate: "2023-05-09",
        },
        {
          orderId: "ORD12345680",
          userId: "Robert Johnson",
          totalAmount: 78.45,
          orderDate: "2023-05-08",
        },
      ]

      const topBooks = [
        {
          title: "The Silent Patient",
          author: "Alex Michaelides",
          price: 16.99,
          quantity: 45,
        },
        {
          title: "Where the Crawdads Sing",
          author: "Delia Owens",
          price: 14.99,
          quantity: 32,
        },
        {
          title: "Educated",
          author: "Tara Westover",
          price: 15.99,
          quantity: 28,
        },
      ]

      const recentUsers = [
        {
          username: "johndoe",
          fullName: "John Doe",
          email: "john@example.com",
          admin: false,
        },
        {
          username: "janesmith",
          fullName: "Jane Smith",
          email: "jane@example.com",
          admin: false,
        },
        {
          username: "robertj",
          fullName: "Robert Johnson",
          email: "robert@example.com",
          admin: false,
        },
      ]

      this.setState({
        stats,
        newOrders,
        topBooks,
        recentUsers,
        isLoading: false,
      })
    } catch (error) {
      console.error("Error fetching admin dashboard data:", error)
      this.setState({
        error: "Failed to load dashboard data. Please try again.",
        isLoading: false,
      })
    }
  }

  template() {
    const { user, stats, newOrders, topBooks, recentUsers, isLoading, error } = this.state

    if (!user || !user.isAdmin) {
      Router.navigate("/")
      return ""
    }

    if (isLoading) {
      return `
        <div class="loading-container">
          <div class="loading-spinner"></div>
          <p>Loading dashboard...</p>
        </div>
      `
    }

    if (error) {
      return `
        <div class="error-container">
          <p class="error-message">${error}</p>
          <button id="retry-btn" class="btn btn-primary">Retry</button>
        </div>
      `
    }

    return `
      <div class="admin-container">
        <div class="admin-sidebar">
          <div class="admin-sidebar-title">BOOKverse Admin</div>
          <ul class="admin-menu">
            <li class="admin-menu-item active">
              <a href="/admin" class="admin-menu-link">
                <i class="bi bi-speedometer2 admin-menu-icon"></i> Dashboard
              </a>
            </li>
            <li class="admin-menu-item">
              <a href="/admin/books" class="admin-menu-link">
                <i class="bi bi-book admin-menu-icon"></i> Books
              </a>
            </li>
            <li class="admin-menu-item">
              <a href="/admin/orders" class="admin-menu-link">
                <i class="bi bi-box admin-menu-icon"></i> Orders
              </a>
            </li>
            <li class="admin-menu-item">
              <a href="/admin/users" class="admin-menu-link">
                <i class="bi bi-people admin-menu-icon"></i> Users
              </a>
            </li>
            <li class="admin-menu-item">
              <a href="/" class="admin-menu-link">
                <i class="bi bi-arrow-left admin-menu-icon"></i> Back to Store
              </a>
            </li>
            <li class="admin-menu-item">
              <a href="#" id="admin-logout" class="admin-menu-link">
                <i class="bi bi-box-arrow-right admin-menu-icon"></i> Logout
              </a>
            </li>
          </ul>
        </div>
        
        <div class="admin-content">
          <div class="admin-header">
            <h1 class="admin-title">Dashboard</h1>
            <div>
              <span class="me-2">Welcome, ${user.fullName}</span>
              <a href="/profile" class="btn btn-sm btn-outline-primary">
                <i class="bi bi-person"></i> Profile
              </a>
            </div>
          </div>
          
          <div class="stats-grid">
            <div class="stat-card">
              <div class="stat-title">Total Books</div>
              <div class="stat-value">${stats.totalBooks}</div>
            </div>
            <div class="stat-card">
              <div class="stat-title">Unique Titles</div>
              <div class="stat-value">${stats.uniqueBooks}</div>
            </div>
            <div class="stat-card">
              <div class="stat-title">Total Users</div>
              <div class="stat-value">${stats.totalUsers}</div>
            </div>
            <div class="stat-card">
              <div class="stat-title">Total Orders</div>
              <div class="stat-value">${stats.totalOrders}</div>
            </div>
          </div>
          
          <div class="admin-row">
            <div class="admin-col">
              <div class="admin-card">
                <div class="admin-card-title">New Orders</div>
                ${
                  newOrders.length === 0
                    ? `
                  <p>No new orders.</p>
                `
                    : `
                  <div class="table-responsive">
                    <table class="admin-table">
                      <thead>
                        <tr>
                          <th>Order ID</th>
                          <th>Customer</th>
                          <th>Total</th>
                          <th>Date</th>
                          <th>Actions</th>
                        </tr>
                      </thead>
                      <tbody>
                        ${newOrders
                          .map(
                            (order) => `
                          <tr>
                            <td>${order.orderId.substring(0, 8)}</td>
                            <td>${order.userId}</td>
                            <td>$${order.totalAmount}</td>
                            <td>${order.orderDate}</td>
                            <td>
                              <a href="/admin/orders/${order.orderId}" class="action-btn btn-primary">View</a>
                            </td>
                          </tr>
                        `,
                          )
                          .join("")}
                      </tbody>
                    </table>
                  </div>
                `
                }
              </div>
            </div>
            
            <div class="admin-col">
              <div class="admin-card">
                <div class="admin-card-title">Top Selling Books</div>
                ${
                  topBooks.length === 0
                    ? `
                  <p>No sales data available.</p>
                `
                    : `
                  <div class="table-responsive">
                    <table class="admin-table">
                      <thead>
                        <tr>
                          <th>Title</th>
                          <th>Author</th>
                          <th>Price</th>
                          <th>Stock</th>
                        </tr>
                      </thead>
                      <tbody>
                        ${topBooks
                          .map(
                            (book) => `
                          <tr>
                            <td>${book.title}</td>
                            <td>${book.author}</td>
                            <td>$${book.price}</td>
                            <td>${book.quantity}</td>
                          </tr>
                        `,
                          )
                          .join("")}
                      </tbody>
                    </table>
                  </div>
                `
                }
              </div>
            </div>
          </div>
          
          <div class="admin-row">
            <div class="admin-col">
              <div class="admin-card">
                <div class="admin-card-title">Recent Users</div>
                ${
                  recentUsers.length === 0
                    ? `
                  <p>No users registered yet.</p>
                `
                    : `
                  <div class="table-responsive">
                    <table class="admin-table">
                      <thead>
                        <tr>
                          <th>Username</th>
                          <th>Full Name</th>
                          <th>Email</th>
                          <th>Role</th>
                        </tr>
                      </thead>
                      <tbody>
                        ${recentUsers
                          .map(
                            (user) => `
                          <tr>
                            <td>${user.username}</td>
                            <td>${user.fullName}</td>
                            <td>${user.email}</td>
                            <td>${user.admin ? "Admin" : "Customer"}</td>
                          </tr>
                        `,
                          )
                          .join("")}
                      </tbody>
                    </table>
                  </div>
                `
                }
              </div>
            </div>
            
            <div class="admin-col">
              <div class="admin-card">
                <div class="admin-card-title">Quick Actions</div>
                <div class="admin-actions">
                  <a href="/admin/books/new" class="btn btn-primary">
                    <i class="bi bi-plus-circle"></i> Add New Book
                  </a>
                  <a href="/admin/orders" class="btn btn-outline-primary">
                    <i class="bi bi-box"></i> Manage Orders
                  </a>
                  <a href="/admin/users" class="btn btn-outline-primary">
                    <i class="bi bi-people"></i> Manage Users
                  </a>
                </div>
              </div>
            </div>
          </div>
        </div>
      </div>
    `
  }

  bindEvents() {
    // Logout button
    const logoutBtn = document.getElementById("admin-logout")
    if (logoutBtn) {
      logoutBtn.addEventListener("click", (e) => {
        e.preventDefault()
        Store.setState({ user: null })
        Router.navigate("/")
        DOM.showToast("You have been logged out successfully", "success")
      })
    }

    // Retry button
    const retryBtn = document.getElementById("retry-btn")
    if (retryBtn) {
      retryBtn.addEventListener("click", () => {
        this.fetchData()
      })
    }
  }

  async render() {
    // Fetch data before rendering
    await this.fetchData()

    // Call parent render method
    super.render()
  }
}
