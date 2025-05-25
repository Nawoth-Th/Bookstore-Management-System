/**
 * AuthService - Authentication service
 */
const AuthService = (() => {
  // Demo users for testing
  const demoUsers = [
    {
      id: 1,
      fullName: "Admin User",
      email: "admin@bookverse.com",
      password: "admin123",
      isAdmin: true,
    },
    {
      id: 2,
      fullName: "John Doe",
      email: "john@example.com",
      password: "user123",
      isAdmin: false,
    },
  ]

  // Assuming Store is defined elsewhere, possibly in a global scope or imported
  // For this example, we'll define a simple Store object
  const Store = {
    state: {},
    setState: function (newState) {
      this.state = { ...this.state, ...newState }
    },
    getState: function () {
      return this.state
    },
  }

  return {
    /**
     * Login user
     * @param {string} email - User email
     * @param {string} password - User password
     * @returns {Promise} Promise resolving to user data
     */
    login: async (email, password) => {
      // Simulate API call
      await new Promise((resolve) => setTimeout(resolve, 500))

      // Find user
      const user = demoUsers.find((u) => u.email === email && u.password === password)

      if (!user) {
        throw new Error("Invalid email or password")
      }

      // Don't return password
      const { password: _, ...userData } = user

      // Store user in state
      Store.setState({ user: userData })

      return userData
    },

    /**
     * Register new user
     * @param {Object} userData - User data
     * @returns {Promise} Promise resolving to user data
     */
    register: async (userData) => {
      // Simulate API call
      await new Promise((resolve) => setTimeout(resolve, 500))

      // Check if email already exists
      if (demoUsers.some((u) => u.email === userData.email)) {
        throw new Error("Email already in use")
      }

      // Create new user
      const newUser = {
        id: Date.now(),
        fullName: userData.fullName,
        email: userData.email,
        password: userData.password,
        isAdmin: false,
      }

      // Add to demo users (in a real app, this would be saved to a database)
      demoUsers.push(newUser)

      // Don't return password
      const { password: _, ...newUserData } = newUser

      // Store user in state
      Store.setState({ user: newUserData })

      return newUserData
    },

    /**
     * Logout user
     */
    logout: () => {
      Store.setState({ user: null })
    },

    /**
     * Check if user is logged in
     * @returns {boolean} True if user is logged in
     */
    isLoggedIn: () => !!Store.getState().user,

    /**
     * Check if user is admin
     * @returns {boolean} True if user is admin
     */
    isAdmin: () => {
      const user = Store.getState().user
      return user && user.isAdmin
    },

    /**
     * Get current user
     * @returns {Object|null} Current user or null if not logged in
     */
    getCurrentUser: () => Store.getState().user,
  }
})()
