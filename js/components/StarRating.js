import { Component } from "../core/Component.js"

export class StarRating extends Component {
  constructor(container, props) {
    super(container, props)

    // Default props
    this.rating = props.rating || 0
    this.max = props.max || 5
  }

  template() {
    // Calculate full stars, half stars, and empty stars
    const fullStars = Math.floor(this.rating)
    const hasHalfStar = this.rating % 1 >= 0.5
    const emptyStars = this.max - fullStars - (hasHalfStar ? 1 : 0)

    let starsHtml = ""

    // Full stars
    for (let i = 0; i < fullStars; i++) {
      starsHtml += `
        <svg xmlns="http://www.w3.org/2000/svg" width="24" height="24" viewBox="0 0 24 24" fill="#ff9947" stroke="#ff9947" stroke-width="2" stroke-linecap="round" stroke-linejoin="round" class="h-4 w-4">
          <polygon points="12 2 15.09 8.26 22 9.27 17 14.14 18.18 21.02 12 17.77 5.82 21.02 7 14.14 2 9.27 8.91 8.26 12 2"></polygon>
        </svg>
      `
    }

    // Half star
    if (hasHalfStar) {
      starsHtml += `
        <svg xmlns="http://www.w3.org/2000/svg" width="24" height="24" viewBox="0 0 24 24" class="h-4 w-4">
          <defs>
            <linearGradient id="half-fill" x1="0%" y1="0%" x2="100%" y2="0%">
              <stop offset="50%" stop-color="#ff9947"></stop>
              <stop offset="50%" stop-color="transparent"></stop>
            </linearGradient>
          </defs>
          <polygon points="12 2 15.09 8.26 22 9.27 17 14.14 18.18 21.02 12 17.77 5.82 21.02 7 14.14 2 9.27 8.91 8.26 12 2" fill="url(#half-fill)" stroke="#ff9947" stroke-width="2" stroke-linecap="round" stroke-linejoin="round"></polygon>
        </svg>
      `
    }

    // Empty stars
    for (let i = 0; i < emptyStars; i++) {
      starsHtml += `
        <svg xmlns="http://www.w3.org/2000/svg" width="24" height="24" viewBox="0 0 24 24" fill="none" stroke="#d1d5db" stroke-width="2" stroke-linecap="round" stroke-linejoin="round" class="h-4 w-4">
          <polygon points="12 2 15.09 8.26 22 9.27 17 14.14 18.18 21.02 12 17.77 5.82 21.02 7 14.14 2 9.27 8.91 8.26 12 2"></polygon>
        </svg>
      `
    }

    return `<div class="flex">${starsHtml}</div>`
  }
}
