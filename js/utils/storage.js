/**
 * Storage - Local storage utilities
 */
const Storage = (() => ({
  /**
   * Get item from localStorage
   * @param {string} key - Storage key
   * @param {*} defaultValue - Default value if key doesn't exist
   * @returns {*} Stored value or default value
   */
  get: (key, defaultValue = null) => {
    try {
      const item = localStorage.getItem(key)
      if (item === null) return defaultValue
      return JSON.parse(item)
    } catch (e) {
      console.error(`Error getting item ${key} from localStorage:`, e)
      return defaultValue
    }
  },

  /**
   * Set item in localStorage
   * @param {string} key - Storage key
   * @param {*} value - Value to store
   * @returns {boolean} True if successful
   */
  set: (key, value) => {
    try {
      localStorage.setItem(key, JSON.stringify(value))
      return true
    } catch (e) {
      console.error(`Error setting item ${key} in localStorage:`, e)
      return false
    }
  },

  /**
   * Remove item from localStorage
   * @param {string} key - Storage key
   * @returns {boolean} True if successful
   */
  remove: (key) => {
    try {
      localStorage.removeItem(key)
      return true
    } catch (e) {
      console.error(`Error removing item ${key} from localStorage:`, e)
      return false
    }
  },

  /**
   * Clear all items from localStorage
   * @returns {boolean} True if successful
   */
  clear: () => {
    try {
      localStorage.clear()
      return true
    } catch (e) {
      console.error("Error clearing localStorage:", e)
      return false
    }
  },
}))()
