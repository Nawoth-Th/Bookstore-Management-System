/**
 * Store - Application state management
 * Centralized state container for the application
 */
const Store = (() => {
  // Initial state
  let state = {
    user: null,
    cart: [],
    books: [],
    categories: [],
    orders: [],
    notifications: [],
  }

  // Load state from localStorage if available
  const savedState = localStorage.getItem("bookstore_state")
  if (savedState) {
    try {
      const parsedState = JSON.parse(savedState)
      state = { ...state, ...parsedState }
    } catch (e) {
      console.error("Failed to parse saved state:", e)
    }
  }

  // Mock PubSub for now, replace with actual implementation
  const PubSub = {
    publish: (event, data) => {
      //console.log(`Event: ${event}, Data:`, data);
    },
    subscribe: (event, callback) => {
      //console.log(`Subscribed to: ${event}`);
    },
  }

  return {
    /**
     * Get current state
     * @returns {Object} Current application state
     */
    getState: () => ({ ...state }),

    /**
     * Update state
     * @param {Object} newState - State to merge with current state
     */
    setState: (newState) => {
      state = { ...state, ...newState }

      // Save to localStorage
      try {
        localStorage.setItem(
          "bookstore_state",
          JSON.stringify({
            user: state.user,
            cart: state.cart,
          }),
        )
      } catch (e) {
        console.error("Failed to save state:", e)
      }

      // Publish state change event
      PubSub.publish("state:updated", state)
    },

    /**
     * Add a notification to the state
     * @param {string} message - Notification message
     * @param {string} type - Notification type (success, error, info)
     */
    addNotification: (message, type = "info") => {
      const id = Date.now().toString()
      const notification = {
        id,
        message,
        type,
        timestamp: new Date(),
      }

      state.notifications.push(notification)
      PubSub.publish("notification:added", notification)

      // Auto-remove notification after 5 seconds
      setTimeout(() => {
        Store.removeNotification(id)
      }, 5000)
    },

    /**
     * Remove a notification from the state
     * @param {string} id - Notification ID
     */
    removeNotification: (id) => {
      state.notifications = state.notifications.filter((n) => n.id !== id)
      PubSub.publish("notification:removed", id)
    },

    /**
     * Reset state to initial values
     */
    resetState: () => {
      state = {
        user: null,
        cart: [],
        books: [],
        categories: [],
        orders: [],
        notifications: [],
      }

      localStorage.removeItem("bookstore_state")
      PubSub.publish("state:updated", state)
    },
  }
})()
