import { Component } from "../core/Component.js"
import { StarRating } from "./StarRating.js"
import { store } from "../store/store.js"

export class BookCard extends Component {
  constructor(container, props) {
    super(container, props)

    // Ensure book prop exists
    if (!props.book) {
      console.error("BookCard requires a book prop")
    }
  }

  template() {
    const { book } = this.props

    if (!book) return "<div>Book data not available</div>"

    return `
      <div class="group relative bg-background rounded-lg border shadow-sm overflow-hidden transition-all hover:shadow-md hover:border-primary/50">
        <div class="aspect-[2/3] relative overflow-hidden">
          <img 
            src="${book.coverImage || "/placeholder.svg"}" 
            alt="${book.title}" 
            class="w-full h-full object-cover transition-transform group-hover:scale-105"
          >
          <div class="absolute inset-0 bg-gradient-to-t from-background/80 to-transparent opacity-0 group-hover:opacity-100 transition-opacity flex items-end justify-center p-4">
            <div class="flex gap-2 w-full">
              <button data-book-id="${book.id}" class="add-to-cart-btn w-full py-1 px-3 bg-primary text-white text-sm rounded-md hover:bg-primary-dark">
                <svg xmlns="http://www.w3.org/2000/svg" width="24" height="24" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2" stroke-linecap="round" stroke-linejoin="round" class="h-4 w-4 inline-block mr-1">
                  <circle cx="9" cy="21" r="1"></circle>
                  <circle cx="20" cy="21" r="1"></circle>
                  <path d="M1 1h4l2.68 13.39a2 2 0 0 0 2 1.61h9.72a2 2 0 0 0 2-1.61L23 6H6"></path>
                </svg>
                Add to Cart
              </button>
            </div>
          </div>
        </div>
        <div class="p-4">
          <div class="flex justify-between items-start mb-2">
            <div>
              <h3 class="font-medium line-clamp-1">
                <a href="/book/${book.id}" class="hover:text-primary">${book.title}</a>
              </h3>
              <p class="text-sm text-gray-600">${book.author}</p>
            </div>
            <span class="font-medium text-sm">$${book.price.toFixed(2)}</span>
          </div>
          <div class="flex items-center gap-2">
            <div id="star-rating-${book.id}"></div>
            <span class="text-xs text-gray-600">(${book.reviewCount})</span>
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

  mountChildren() {
    const { book } = this.props

    if (!book) return

    // Mount star rating component
    const starRatingContainer = document.getElementById(`star-rating-${book.id}`)
    if (starRatingContainer) {
      const starRating = new StarRating(starRatingContainer, { rating: book.rating })
      starRating.render()
      this.children.push(starRating)
    }
  }

  addToCart(bookId) {
    // Get current cart from store
    const { cart } = store.getState()

    // Check if book is already in cart
    const existingItem = cart.find((item) => item.id === bookId)

    if (existingItem) {
      // Increment quantity
      const updatedCart = cart.map((item) => (item.id === bookId ? { ...item, quantity: item.quantity + 1 } : item))

      store.setState({ cart: updatedCart })
    } else {
      // Add new item
      const book = this.props.book
      store.setState({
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
    this.showToast(`${this.props.book.title} added to cart`)
  }

  showToast(message) {
    // Create toast element
    const toast = document.createElement("div")
    toast.className = "fixed bottom-4 right-4 bg-primary text-white px-4 py-2 rounded-md shadow-lg z-50 animate-fade-in"
    toast.textContent = message

    // Add to document
    document.body.appendChild(toast)

    // Remove after 3 seconds
    setTimeout(() => {
      toast.classList.add("animate-fade-out")
      setTimeout(() => {
        document.body.removeChild(toast)
      }, 300)
    }, 3000)
  }
}
