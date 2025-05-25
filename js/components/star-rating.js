/**
 * StarRating component
 * Displays a star rating with optional interactivity
 */
import Component from "./component"

class StarRating extends Component {
  constructor(container, props) {
    super(container, props)

    // Default props
    this.rating = props.rating || 0
    this.max = props.max || 5
    this.size = props.size || "small" // small, medium, large
    this.interactive = props.interactive || false
    this.onRatingChange = props.onRatingChange || null
  }

  template() {
    return `<div class="star-rating star-rating-${this.size}" data-rating="${this.rating}"></div>`
  }

  bindEvents() {
    if (this.interactive && this.onRatingChange) {
      const stars = this.container.querySelectorAll(".star")

      stars.forEach((star, index) => {
        // Hover effect
        star.addEventListener("mouseenter", () => {
          this.updateStarsDisplay(index + 1)
        })

        // Click to set rating
        star.addEventListener("click", () => {
          this.rating = index + 1
          this.onRatingChange(this.rating)
        })
      })

      // Reset on mouse leave
      this.container.addEventListener("mouseleave", () => {
        this.updateStarsDisplay(this.rating)
      })
    }
  }

  render() {
    super.render()

    // Render stars
    const starContainer = this.container.querySelector(".star-rating")
    if (starContainer) {
      this.renderStars(starContainer)
    }
  }

  renderStars(container) {
    // Create stars
    for (let i = 1; i <= this.max; i++) {
      const star = document.createElement("span")
      star.className = "star"
      star.dataset.value = i
      star.innerHTML = `<i class="bi bi-star"></i>`

      container.appendChild(star)
    }

    // Update display
    this.updateStarsDisplay(this.rating)
  }

  updateStarsDisplay(rating) {
    const stars = this.container.querySelectorAll(".star")

    stars.forEach((star, index) => {
      const icon = star.querySelector("i")
      if (index < rating) {
        icon.className = "bi bi-star-fill"
        star.classList.add("filled")
        star.classList.remove("empty")
      } else {
        icon.className = "bi bi-star"
        star.classList.add("empty")
        star.classList.remove("filled")
      }
    })
  }
}
