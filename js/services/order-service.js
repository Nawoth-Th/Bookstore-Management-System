/**
 * OrderService - Order management service
 */
const OrderService = (() => {
  // Demo orders for testing
  const demoOrders = [
    {
      id: "order1",
      userId: 2,
      items: [
        {
          bookId: "book1",
          title: "The Silent Patient",
          quantity: 1,
          price: 16.99,
        },
        {
          bookId: "book3",
          title: "Educated",
          quantity: 1,
          price: 15.99,
        },
      ],
      total: 32.98,
      status: "delivered",
      createdAt: "2023-05-15T10:30:00Z",
      updatedAt: "2023-05-18T14:20:00Z",
      shippingAddress: {
        fullName: "John Doe",
        street: "123 Main St",
        city: "Anytown",
        state: "CA",
        zipCode: "12345",
        country: "USA",
      },
      paymentMethod: "Credit Card",
    },
    {
      id: "order2",
      userId: 2,
      items: [
        {
          bookId: "book5",
          title: "The Midnight Library",
          quantity: 1,
          price: 17.99,
        },
      ],
      total: 17.99,
      status: "shipped",
      createdAt: "2023-06-20T09:15:00Z",
      updatedAt: "2023-06-21T11:45:00Z",
      shippingAddress: {
        fullName: "John Doe",
        street: "123 Main St",
        city: "Anytown",
        state: "CA",
        zipCode: "12345",
        country: "USA",
      },
      paymentMethod: "PayPal",
    },
  ]

  // Mock AuthService and Store for demonstration purposes
  const AuthService = {
    getCurrentUser: () => ({ id: 1, isAdmin: false }), // Example user
    isAdmin: () => false,
  }

  const Store = {
    setState: (newState) => {
      // In a real application, this would update the application state
      console.log("Store.setState called with:", newState)
    },
  }

  return {
    /**
     * Create a new order
     * @param {Object} orderData - Order data
     * @returns {Promise} Promise resolving to new order data
     */
    createOrder: async (orderData) => {
      // Simulate API call
      await new Promise((resolve) => setTimeout(resolve, 800))

      // Check if user is logged in
      const user = AuthService.getCurrentUser()
      if (!user) {
        throw new Error("You must be logged in to place an order")
      }

      // Create new order
      const newOrder = {
        id: `order${Date.now()}`,
        userId: user.id,
        items: orderData.items,
        total: orderData.total,
        status: "pending",
        createdAt: new Date().toISOString(),
        updatedAt: new Date().toISOString(),
        shippingAddress: orderData.shippingAddress,
        paymentMethod: orderData.paymentMethod,
      }

      // Add to demo orders (in a real app, this would be saved to a database)
      demoOrders.push(newOrder)

      // Clear cart after successful order
      Store.setState({ cart: [] })

      return newOrder
    },

    /**
     * Get orders for current user
     * @returns {Promise} Promise resolving to user orders
     */
    getUserOrders: async () => {
      // Simulate API call
      await new Promise((resolve) => setTimeout(resolve, 500))

      // Check if user is logged in
      const user = AuthService.getCurrentUser()
      if (!user) {
        throw new Error("You must be logged in to view orders")
      }

      // Get orders for user
      const userOrders = demoOrders
        .filter((order) => order.userId === user.id)
        .sort((a, b) => new Date(b.createdAt) - new Date(a.createdAt))

      return userOrders
    },

    /**
     * Get order by ID
     * @param {string} id - Order ID
     * @returns {Promise} Promise resolving to order data
     */
    getOrderById: async (id) => {
      // Simulate API call
      await new Promise((resolve) => setTimeout(resolve, 300))

      // Check if user is logged in
      const user = AuthService.getCurrentUser()
      if (!user) {
        throw new Error("You must be logged in to view order details")
      }

      // Find order
      const order = demoOrders.find((order) => order.id === id)

      if (!order) {
        throw new Error("Order not found")
      }

      // Check if order belongs to user or user is admin
      if (order.userId !== user.id && !user.isAdmin) {
        throw new Error("Unauthorized")
      }

      return order
    },

    /**
     * Get all orders (admin only)
     * @param {Object} options - Query options
     * @returns {Promise} Promise resolving to orders data
     */
    getAllOrders: async (options = {}) => {
      // Simulate API call
      await new Promise((resolve) => setTimeout(resolve, 500))

      // Check if user is admin
      if (!AuthService.isAdmin()) {
        throw new Error("Unauthorized")
      }

      let filteredOrders = [...demoOrders]

      // Apply filters
      if (options.status) {
        filteredOrders = filteredOrders.filter((order) => order.status === options.status)
      }

      // Apply sorting
      if (options.sort) {
        switch (options.sort) {
          case "date-desc":
            filteredOrders.sort((a, b) => new Date(b.createdAt) - new Date(a.createdAt))
            break
          case "date-asc":
            filteredOrders.sort((a, b) => new Date(a.createdAt) - new Date(b.createdAt))
            break
          case "total-desc":
            filteredOrders.sort((a, b) => b.total - a.total)
            break
          case "total-asc":
            filteredOrders.sort((a, b) => a.total - b.total)
            break
          default:
            // Default sort by date descending
            filteredOrders.sort((a, b) => new Date(b.createdAt) - new Date(a.createdAt))
            break
        }
      } else {
        // Default sort by date descending
        filteredOrders.sort((a, b) => new Date(b.createdAt) - new Date(a.createdAt))
      }

      // Apply pagination
      const page = options.page || 1
      const limit = options.limit || 10
      const startIndex = (page - 1) * limit
      const endIndex = page * limit
      const paginatedOrders = filteredOrders.slice(startIndex, endIndex)

      return {
        orders: paginatedOrders,
        total: filteredOrders.length,
        page,
        limit,
        totalPages: Math.ceil(filteredOrders.length / limit),
      }
    },

    /**
     * Update order status (admin only)
     * @param {string} id - Order ID
     * @param {string} status - New status
     * @returns {Promise} Promise resolving to updated order data
     */
    updateOrderStatus: async (id, status) => {
      // Simulate API call
      await new Promise((resolve) => setTimeout(resolve, 500))

      // Check if user is admin
      if (!AuthService.isAdmin()) {
        throw new Error("Unauthorized")
      }

      // Find order
      const orderIndex = demoOrders.findIndex((order) => order.id === id)

      if (orderIndex === -1) {
        throw new Error("Order not found")
      }

      // Update order status
      demoOrders[orderIndex].status = status
      demoOrders[orderIndex].updatedAt = new Date().toISOString()

      return demoOrders[orderIndex]
    },
  }
})()
