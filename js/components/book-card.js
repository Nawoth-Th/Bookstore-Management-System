import Component from "./component.js"
import DOM from "./dom.js"
import Store from "./store.js"
import PubSub from "./pubsub.js"

/**
 * BookCard component
 * Displays a book card with image, title, author, rating, and price
 */
class BookCard extends Component {
  constructor(container, props) {
    super(container, props)

    // Ensure book prop exists
    if (!props.book) {
      console.error("BookCard requires a book prop")
    }
  }

  template() {
    const { book } = this.props

    if (!book) return '<div class="book-card">Book data not available</div>'

    return `
      <div class="book-card">
        <div class="book-cover">
          <img 
            src="${book.coverImage || "/images/book-cover-placeholder.jpg"}" 
            alt="${book.title}" 
            class="book-image"
          >
          <div class="book-actions">
            <button class="btn btn-primary add-to-cart-btn" data-book-id="${book.id}">
              <i class="bi bi-cart-plus"></i>
              Add to Cart
            </button>
          </div>
        </div>
        <div class="book-info">
          <div class="book-header">
            <h3 class="book-title">
              <a href="/book/${book.id}" class="book-link">${book.title}</a>
            </h3>
            <p class="book-author">${book.author}</p>
          </div>
          <div class="book-footer">
            <div class="book-rating" data-rating="${book.rating || 0}"></div>
            <span class="book-price">${DOM.formatCurrency(book.price)}</span>
          </div>
        </div>
      </div>
    `
  }

  bindEvents() {
    // Add to cart button
    const addToCartBtn = this.container.querySelector(".add-to-cart-btn")
    if (addToCartBtn) {
      addToCartBtn.addEventListener("click", (e) => {
        e.preventDefault()
        const bookId = addToCartBtn.dataset.bookId
        this.addToCart(bookId)
      })
    }
  }

  initChildren() {
    // Initialize star rating
    const ratingContainer = this.container.querySelector(".book-rating")
    if (ratingContainer) {
      const rating = Number.parseFloat(ratingContainer.dataset.rating) || 0
      this.renderStarRating(ratingContainer, rating)
    }
  }

  renderStarRating(container, rating) {
    // Calculate full stars, half stars, and empty stars
    const fullStars = Math.floor(rating)
    const hasHalfStar = rating % 1 >= 0.5
    const emptyStars = 5 - fullStars - (hasHalfStar ? 1 : 0)

    let html = ""

    // Full stars
    for (let i = 0; i < fullStars; i++) {
      html += `<i class="bi bi-star-fill star-filled"></i>`
    }

    // Half star
    if (hasHalfStar) {
      html += `<i class="bi bi-star-half star-half"></i>`
    }

    // Empty stars
    for (let i = 0; i < emptyStars; i++) {
      html += `<i class="bi bi-star star-empty"></i>`
    }

    container.innerHTML = html
  }

  addToCart(bookId) {
    // Get current cart from store
    const { cart } = Store.getState()

    // Check if book is already in cart
    const existingItem = cart.find((item) => item.id === bookId)

    if (existingItem) {
      // Increment quantity
      const updatedCart = cart.map((item) => (item.id === bookId ? { ...item, quantity: item.quantity + 1 } : item))

      Store.setState({ cart: updatedCart })
    } else {
      // Add new item
      const book = this.props.book
      Store.setState({
        cart: [
          ...cart,
          {
            id: book.id,
            title: book.title,
            author: book.author,
            coverImage: book.coverImage,
            price: book.price,
            quantity: 1,
          },
        ],
      })
    }

    // Show toast notification
    DOM.showToast(`${this.props.book.title} added to cart`, "success")

    // Publish cart updated event
    PubSub.publish("cart:updated", Store.getState().cart)
  }
}
