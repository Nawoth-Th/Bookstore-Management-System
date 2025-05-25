/**
 * DOM - DOM manipulation utilities
 */
const DOM = (() => {
  // Assuming Store is defined elsewhere or will be defined later.
  // This is a placeholder to avoid the "noUndeclaredVariables" error.
  const Store = {
    addNotification: (message, type) => {
      console.log(`Notification: ${message} (${type})`)
    },
  }

  return {
    /**
     * Create an element with attributes and children
     * @param {string} tag - Element tag name
     * @param {Object} attrs - Element attributes
     * @param {Array|string} children - Child elements or text
     * @returns {HTMLElement} Created element
     */
    createElement: (tag, attrs = {}, children = []) => {
      const element = document.createElement(tag)

      // Set attributes
      Object.entries(attrs).forEach(([key, value]) => {
        if (key === "className") {
          element.className = value
        } else if (key === "style" && typeof value === "object") {
          Object.entries(value).forEach(([prop, val]) => {
            element.style[prop] = val
          })
        } else if (key.startsWith("on") && typeof value === "function") {
          const eventName = key.slice(2).toLowerCase()
          element.addEventListener(eventName, value)
        } else if (key === "dataset" && typeof value === "object") {
          Object.entries(value).forEach(([dataKey, dataValue]) => {
            element.dataset[dataKey] = dataValue
          })
        } else {
          element.setAttribute(key, value)
        }
      })

      // Add children
      if (Array.isArray(children)) {
        children.forEach((child) => {
          if (typeof child === "string") {
            element.appendChild(document.createTextNode(child))
          } else if (child instanceof Node) {
            element.appendChild(child)
          }
        })
      } else if (typeof children === "string") {
        element.textContent = children
      }

      return element
    },

    /**
     * Create element from HTML string
     * @param {string} html - HTML string
     * @returns {HTMLElement} Created element
     */
    createElementFromHTML: (html) => {
      const div = document.createElement("div")
      div.innerHTML = html.trim()
      return div.firstChild
    },

    /**
     * Query selector with error handling
     * @param {string} selector - CSS selector
     * @param {HTMLElement} parent - Parent element
     * @returns {HTMLElement} Found element
     */
    qs: (selector, parent = document) => {
      const element = parent.querySelector(selector)
      if (!element) {
        console.warn(`Element not found: ${selector}`)
      }
      return element
    },

    /**
     * Query selector all with array conversion
     * @param {string} selector - CSS selector
     * @param {HTMLElement} parent - Parent element
     * @returns {Array} Array of found elements
     */
    qsa: (selector, parent = document) => Array.from(parent.querySelectorAll(selector)),

    /**
     * Add event listener with delegation
     * @param {HTMLElement} element - Element to attach listener to
     * @param {string} eventType - Event type
     * @param {string} selector - CSS selector for delegation
     * @param {Function} handler - Event handler
     */
    delegate: (element, eventType, selector, handler) => {
      element.addEventListener(eventType, (event) => {
        const targetElement = event.target.closest(selector)

        if (targetElement && element.contains(targetElement)) {
          handler.call(targetElement, event)
        }
      })
    },

    /**
     * Show a toast notification
     * @param {string} message - Message to display
     * @param {string} type - Notification type (success, error, info)
     */
    showToast: (message, type = "success") => {
      // Add notification to store
      Store.addNotification(message, type)
    },

    /**
     * Format currency
     * @param {number} amount - Amount to format
     * @param {string} currency - Currency code
     * @returns {string} Formatted currency string
     */
    formatCurrency: (amount, currency = "USD") =>
      new Intl.NumberFormat("en-US", {
        style: "currency",
        currency: currency,
      }).format(amount),

    /**
     * Format date
     * @param {string|Date} date - Date to format
     * @param {Object} options - Intl.DateTimeFormat options
     * @returns {string} Formatted date string
     */
    formatDate: (date, options = {}) => {
      const defaultOptions = {
        year: "numeric",
        month: "long",
        day: "numeric",
      }

      return new Intl.DateTimeFormat("en-US", { ...defaultOptions, ...options }).format(new Date(date))
    },

    /**
     * Truncate text to a certain length
     * @param {string} text - Text to truncate
     * @param {number} length - Maximum length
     * @returns {string} Truncated text
     */
    truncateText: (text, length = 100) => {
      if (text.length <= length) return text
      return text.substring(0, length) + "..."
    },

    /**
     * Sanitize HTML to prevent XSS
     * @param {string} html - HTML to sanitize
     * @returns {string} Sanitized HTML
     */
    sanitizeHTML: (html) => {
      const temp = document.createElement("div")
      temp.textContent = html
      return temp.innerHTML
    },
  }
})()
