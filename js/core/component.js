/**
 * Component - Base class for UI components
 * Provides common functionality for all components
 */
class Component {
  /**
   * Create a component
   * @param {string|Element} container - Container element or selector
   * @param {Object} props - Component properties
   */
  constructor(container, props = {}) {
    this.container = typeof container === "string" ? document.querySelector(container) : container

    if (!this.container) {
      console.error(`Container not found: ${container}`)
      return
    }

    this.props = props
    this.state = {}
    this.subscriptions = []
    this.childComponents = []
  }

  /**
   * Set component state
   * @param {Object} newState - New state to merge with existing state
   */
  setState(newState) {
    this.state = { ...this.state, ...newState }
    this.render()
  }

  /**
   * Subscribe to events
   * @param {string} topic - Event name
   * @param {Function} callback - Function to call when event is published
   */
  subscribe(topic, callback) {
    const token = PubSub.subscribe(topic, callback)
    this.subscriptions.push(token)
    return token
  }

  /**
   * Create HTML template
   * @returns {string} HTML string
   */
  template() {
    return ""
  }

  /**
   * Bind event handlers
   */
  bindEvents() {
    // Override in child classes
  }

  /**
   * Initialize child components
   */
  initChildren() {
    // Override in child classes
  }

  /**
   * Render component to container
   */
  render() {
    if (!this.container) return

    // Save scroll position
    const scrollTop = window.pageYOffset

    // Render template
    this.container.innerHTML = this.template()

    // Bind events
    this.bindEvents()

    // Initialize child components
    this.initChildren()

    // Restore scroll position
    window.scrollTo(0, scrollTop)
  }

  /**
   * Clean up resources
   */
  destroy() {
    // Unsubscribe from events
    this.subscriptions.forEach((token) => {
      PubSub.unsubscribe(token)
    })

    // Destroy child components
    this.childComponents.forEach((child) => {
      if (child && typeof child.destroy === "function") {
        child.destroy()
      }
    })

    this.childComponents = []
    this.subscriptions = []
  }
}
