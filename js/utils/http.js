/**
 * HTTP - HTTP request utilities
 */
const HTTP = (() => {
  // Default options for fetch
  const defaultOptions = {
    headers: {
      "Content-Type": "application/json",
    },
  }

  // Base API URL
  const API_BASE_URL = "/api"

  // Handle response
  async function handleResponse(response) {
    if (!response.ok) {
      const error = await response.json().catch(() => ({
        message: response.statusText,
      }))

      throw new Error(error.message || "Network response was not ok")
    }

    // Check if response is JSON
    const contentType = response.headers.get("content-type")
    if (contentType && contentType.includes("application/json")) {
      return response.json()
    }

    return response.text()
  }

  return {
    /**
     * Make a GET request
     * @param {string} url - URL to fetch
     * @param {Object} options - Fetch options
     * @returns {Promise} Promise resolving to response data
     */
    get: async (url, options = {}) => {
      try {
        const fullUrl = url.startsWith("http") ? url : `${API_BASE_URL}${url}`
        const response = await fetch(fullUrl, {
          ...defaultOptions,
          ...options,
          method: "GET",
        })

        return handleResponse(response)
      } catch (error) {
        console.error("GET request failed:", error)
        throw error
      }
    },

    /**
     * Make a POST request
     * @param {string} url - URL to fetch
     * @param {Object} data - Data to send
     * @param {Object} options - Fetch options
     * @returns {Promise} Promise resolving to response data
     */
    post: async (url, data, options = {}) => {
      try {
        const fullUrl = url.startsWith("http") ? url : `${API_BASE_URL}${url}`
        const response = await fetch(fullUrl, {
          ...defaultOptions,
          ...options,
          method: "POST",
          body: JSON.stringify(data),
        })

        return handleResponse(response)
      } catch (error) {
        console.error("POST request failed:", error)
        throw error
      }
    },

    /**
     * Make a PUT request
     * @param {string} url - URL to fetch
     * @param {Object} data - Data to send
     * @param {Object} options - Fetch options
     * @returns {Promise} Promise resolving to response data
     */
    put: async (url, data, options = {}) => {
      try {
        const fullUrl = url.startsWith("http") ? url : `${API_BASE_URL}${url}`
        const response = await fetch(fullUrl, {
          ...defaultOptions,
          ...options,
          method: "PUT",
          body: JSON.stringify(data),
        })

        return handleResponse(response)
      } catch (error) {
        console.error("PUT request failed:", error)
        throw error
      }
    },

    /**
     * Make a DELETE request
     * @param {string} url - URL to fetch
     * @param {Object} options - Fetch options
     * @returns {Promise} Promise resolving to response data
     */
    delete: async (url, options = {}) => {
      try {
        const fullUrl = url.startsWith("http") ? url : `${API_BASE_URL}${url}`
        const response = await fetch(fullUrl, {
          ...defaultOptions,
          ...options,
          method: "DELETE",
        })

        return handleResponse(response)
      } catch (error) {
        console.error("DELETE request failed:", error)
        throw error
      }
    },
  }
})()
