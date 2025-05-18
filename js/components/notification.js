/**
 * Notification component
 * Displays toast notifications
 */
import Component from "./component"
import Store from "../store"

class Notification extends Component {
  constructor(container) {
    super(container)

    // Subscribe to notification events
    this.subscribe("notification:added", this.handleNotificationAdded.bind(this))
    this.subscribe("notification:removed", this.handleNotificationRemoved.bind(this))

    // Initialize state
    this.state = {
      notifications: [],
    }
  }

  handleNotificationAdded(notification) {
    this.setState({
      notifications: [...this.state.notifications, notification],
    })
  }

  handleNotificationRemoved(id) {
    this.setState({
      notifications: this.state.notifications.filter((n) => n.id !== id),
    })
  }

  template() {
    const { notifications } = this.state

    if (notifications.length === 0) {
      return ""
    }

    return `
      <div class="notifications-container">
        ${notifications
          .map(
            (notification) => `
          <div class="notification notification-${notification.type}" data-id="${notification.id}">
            <div class="notification-content">
              <p>${notification.message}</p>
            </div>
            <button class="notification-close" aria-label="Close notification">×</button>
          </div>
        `,
          )
          .join("")}
      </div>
    `
  }

  bindEvents() {
    // Close buttons
    const closeButtons = this.container.querySelectorAll(".notification-close")
    closeButtons.forEach((button) => {
      button.addEventListener("click", (e) => {
        const notification = e.target.closest(".notification")
        const id = notification.dataset.id
        Store.removeNotification(id)
      })
    })
  }
}
