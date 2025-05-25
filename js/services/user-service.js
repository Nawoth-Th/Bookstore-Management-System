/**
 * UserService - User management service
 */
const UserService = (() => {
  // Demo users for testing (same as in AuthService)
  const demoUsers = [
    {
      id: 1,
      fullName: "Admin User",
      email: "admin@bookverse.com",
      password: "admin123",
      isAdmin: true,
      createdAt: "2023-01-01T00:00:00Z",
    },
    {
      id: 2,
      fullName: "John Doe",
      email: "john@example.com",
      password: "user123",
      isAdmin: false,
      createdAt: "2023-01-15T00:00:00Z",
    },
  ]

  // Import AuthService and Store (assuming they are defined elsewhere)
  // For demonstration purposes, we'll define them here as empty objects.
  // In a real application, you would import them from their respective modules.
  const AuthService = {}
  const Store = {}

  return {
    /**
     * Get user profile
     * @returns {Promise} Promise resolving to user profile data
     */
    getUserProfile: async () => {
      // Simulate API call
      await new Promise((resolve) => setTimeout(resolve, 300))

      // Check if user is logged in
      const user = AuthService.getCurrentUser()
      if (!user) {
        throw new Error("You must be logged in to view your profile")
      }

      // Find user
      const userProfile = demoUsers.find((u) => u.id === user.id)

      if (!userProfile) {
        throw new Error("User not found")
      }

      // Don't return password
      const { password: _, ...profileData } = userProfile

      return profileData
    },

    /**
     * Update user profile
     * @param {Object} profileData - Profile data to update
     * @returns {Promise} Promise resolving to updated profile data
     */
    updateUserProfile: async (profileData) => {
      // Simulate API call
      await new Promise((resolve) => setTimeout(resolve, 500))

      // Check if user is logged in
      const user = AuthService.getCurrentUser()
      if (!user) {
        throw new Error("You must be logged in to update your profile")
      }

      // Find user index
      const userIndex = demoUsers.findIndex((u) => u.id === user.id)

      if (userIndex === -1) {
        throw new Error("User not found")
      }

      // Update user profile
      demoUsers[userIndex] = {
        ...demoUsers[userIndex],
        fullName: profileData.fullName || demoUsers[userIndex].fullName,
        email: profileData.email || demoUsers[userIndex].email,
      }

      // If password is provided, update it
      if (profileData.password) {
        demoUsers[userIndex].password = profileData.password
      }

      // Don't return password
      const { password: _, ...updatedProfile } = demoUsers[userIndex]

      // Update user in state
      Store.setState({ user: updatedProfile })

      return updatedProfile
    },

    /**
     * Get all users (admin only)
     * @param {Object} options - Query options
     * @returns {Promise} Promise resolving to users data
     */
    getAllUsers: async (options = {}) => {
      // Simulate API call
      await new Promise((resolve) => setTimeout(resolve, 500))

      // Check if user is admin
      if (!AuthService.isAdmin()) {
        throw new Error("Unauthorized")
      }

      // Don't return passwords
      const users = demoUsers.map(({ password: _, ...user }) => user)

      // Apply sorting
      if (options.sort) {
        switch (options.sort) {
          case "name-asc":
            users.sort((a, b) => a.fullName.localeCompare(b.fullName))
            break
          case "name-desc":
            users.sort((a, b) => b.fullName.localeCompare(a.fullName))
            break
          case "date-asc":
            users.sort((a, b) => new Date(a.createdAt) - new Date(b.createdAt))
            break
          case "date-desc":
            users.sort((a, b) => new Date(b.createdAt) - new Date(a.createdAt))
            break
          default:
            // No sorting
            break
        }
      }

      // Apply pagination
      const page = options.page || 1
      const limit = options.limit || 10
      const startIndex = (page - 1) * limit
      const endIndex = page * limit
      const paginatedUsers = users.slice(startIndex, endIndex)

      return {
        users: paginatedUsers,
        total: users.length,
        page,
        limit,
        totalPages: Math.ceil(users.length / limit),
      }
    },

    /**
     * Get user by ID (admin only)
     * @param {number} id - User ID
     * @returns {Promise} Promise resolving to user data
     */
    getUserById: async (id) => {
      // Simulate API call
      await new Promise((resolve) => setTimeout(resolve, 300))

      // Check if user is admin
      if (!AuthService.isAdmin()) {
        throw new Error("Unauthorized")
      }

      // Find user
      const user = demoUsers.find((u) => u.id === id)

      if (!user) {
        throw new Error("User not found")
      }

      // Don't return password
      const { password: _, ...userData } = user

      return userData
    },
  }
})()
