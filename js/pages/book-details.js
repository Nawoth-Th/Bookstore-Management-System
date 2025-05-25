/**
 * Book Details page
 */
import Component from "../components/Component.js"
import DOM from "../utils/DOM.js"
import StarRating from "../components/StarRating.js"
import BookCard from "../components/BookCard.js"
import Store from "../store/store.js"
import PubSub from "../utils/PubSub.js"

class BookDetailsPage extends Component {
  constructor(container, props) {
    super(container, props)

    this.state = {
      book: null,
      relatedBooks: [],
      isLoading: true,
      error: null,
    }
  }

  async fetchBookDetails() {
    this.setState({ isLoading: true, error: null })

    try {
      // In a real app, this would be an API call
      // For now, use mock data
      await new Promise((resolve) => setTimeout(resolve, 500))

      const bookId = this.props.params.id

      // Mock book data
      const book = {
        id: bookId,
        title: "The Silent Patient",
        author: "Alex Michaelides",
        coverImage: "/images/book-cover-placeholder.jpg",
        rating: 4.5,
        reviewCount: 120,
        pageCount: 325,
        language: "English",
        publisher: "Celadon Books",
        publishDate: "2019-02-05",
        isbn: "9781250301697",
        price: 16.99,
        synopsis: `Alicia Berenson's life is seemingly perfect. A famous painter married to an in-demand fashion photographer, she lives in a grand house with big windows overlooking a park in one of London's most desirable areas. One evening her husband Gabriel returns home late from a fashion shoot, and Alicia shoots him five times in the face, and then never speaks another word.
        
        Alicia's refusal to talk, or give any kind of explanation, turns a domestic tragedy into something far grander, a mystery that captures the public imagination and casts Alicia into notoriety. The price of her art skyrockets, and she, the silent patient, is hidden away from the tabloids and spotlight at the Grove, a secure forensic unit in North London.
        
        Theo Faber is a criminal psychotherapist who has waited a long time for the opportunity to work with Alicia. His determination to get her to talk and unravel the mystery of why she shot her husband takes him down a twisting path into his own motivations—a search for the truth that threatens to consume him....`,
        categories: ["Thriller", "Mystery", "Psychological Fiction"],
      }

      // Mock related books
      const relatedBooks = [
        {
          id: "book2",
          title: "The Woman in the Window",
          author: "A.J. Finn",
          coverImage: "/images/book-cover-placeholder.jpg",
          rating: 4.1,
          reviewCount: 95,
          price: 15.99,
        },
        {
          id: "book3",
          title: "Gone Girl",
          author: "Gillian Flynn",
          coverImage: "/images/book-cover-placeholder.jpg",
          rating: 4.2,
          reviewCount: 150,
          price: 14.99,
        },
        {
          id: "book4",
          title: "The Girl on the Train",
          author: "Paula Hawkins",
          coverImage: "/images/book-cover-placeholder.jpg",
          rating: 4.0,
          reviewCount: 130,
          price: 13.99,
        },
      ]

      this.setState({
        book,
        relatedBooks,
        isLoading: false,
      })
    } catch (error) {
      console.error("Error fetching book details:", error)
      this.setState({
        error: "Failed to load book details. Please try again.",
        isLoading: false,
      })
    }
  }

  template() {
    const { book, relatedBooks, isLoading, error } = this.state

    if (isLoading) {
      return `
        <div class="loading-container">
          <div class="loading-spinner"></div>
          <p>Loading book details...</p>
        </div>
      `
    }

    if (error) {
      return `
        <div class="error-container">
          <p class="error-message">${error}</p>
          <button id="retry-btn" class="btn btn-primary">Retry</button>
          <a href="/" class="btn btn-secondary">Return to Home</a>
        </div>
      `
    }

    if (!book) {
      return `
        <div class="not-found-container">
          <h1>Book Not Found</h1>
          <p>The book you're looking for doesn't exist or has been removed.</p>
          <a href="/" class="btn btn-primary">Return to Home</a>
        </div>
      `
    }

    return `
      <div class="book-details-page">
        <div class="breadcrumb">
          <a href="/" class="breadcrumb-link">Home</a>
          <span class="breadcrumb-separator">/</span>
          <a href="/books" class="breadcrumb-link">Books</a>
          <span class="breadcrumb-separator">/</span>
          <span class="breadcrumb-current">${book.title}</span>
        </div>
        
        <div class="book-details-container">
          <div class="book-cover-container">
            <img src="${book.coverImage}" alt="${book.title}" class="book-cover">
            
            <div class="book-actions">
              <button id="add-to-cart-btn" class="btn btn-primary btn-block">
                <i class="bi bi-cart-plus"></i>
                Add to Cart
              </button>
              <button id="add-to-wishlist-btn" class="btn btn-secondary btn-block">
                <i class="bi bi-heart"></i>
                Add to Wishlist
              </button>
            </div>
          </div>
          
          <div class="book-info-container">
            <h1 class="book-title">${book.title}</h1>
            <p class="book-author">by ${book.author}</p>
            
            <div class="book-rating-container">
              <div class="book-rating" data-rating="${book.rating}"></div>
              <span class="book-reviews">${book.rating} (${book.reviewCount} reviews)</span>
            </div>
            
            <div class="book-price">${DOM.formatCurrency(book.price)}</div>
            
            <div class="book-synopsis">
              <h2>Synopsis</h2>
              <p>${book.synopsis.replace(/\n/g, "<br>")}</p>
            </div>
            
            <div class="book-details-grid">
              <div class="book-details-column">
                <h3>Book Details</h3>
                <ul class="book-details-list">
                  <li><span>Pages:</span> <span>${book.pageCount}</span></li>
                  <li><span>Language:</span> <span>${book.language}</span></li>
                  <li><span>Publisher:</span> <span>${book.publisher}</span></li>
                </ul>
              </div>
              <div class="book-details-column">
                <h3>Additional Information</h3>
                <ul class="book-details-list">
                  <li><span>Publication Date:</span> <span>${DOM.formatDate(book.publishDate)}</span></li>
                  <li><span>ISBN:</span> <span>${book.isbn}</span></li>
                  <li><span>Categories:</span> <span>${book.categories.join(", ")}</span></li>
                </ul>
              </div>
            </div>
          </div>
        </div>
        
        <div class="related-books-section">
          <h2>You May Also Like</h2>
          <div class="books-grid" id="related-books-container">
            <!-- Related books will be rendered here -->
          </div>
        </div>
      </div>
    `
  }

  bindEvents() {
    // Add to cart button
    const addToCartBtn = document.getElementById("add-to-cart-btn")
    if (addToCartBtn && this.state.book) {
      addToCartBtn.addEventListener("click", () => {
        this.addToCart(this.state.book)
      })
    }

    // Add to wishlist button
    const addToWishlistBtn = document.getElementById("add-to-wishlist-btn")
    if (addToWishlistBtn && this.state.book) {
      addToWishlistBtn.addEventListener("click", () => {
        this.addToWishlist(this.state.book)
      })
    }

    // Retry button
    const retryBtn = document.getElementById("retry-btn")
    if (retryBtn) {
      retryBtn.addEventListener("click", () => {
        this.fetchBookDetails()
      })
    }
  }

  initChildren() {
    // Initialize star rating
    const ratingContainer = this.container.querySelector(".book-rating")
    if (ratingContainer && this.state.book) {
      const starRating = new StarRating(ratingContainer, {
        rating: this.state.book.rating,
        size: "medium",
      })
      starRating.render()
      this.childComponents.push(starRating)
    }

    // Render related books
    const relatedBooksContainer = document.getElementById("related-books-container")
    if (relatedBooksContainer && this.state.relatedBooks.length > 0) {
      this.state.relatedBooks.forEach((book) => {
        const bookCardContainer = document.createElement("div")
        bookCardContainer.className = "book-card-wrapper"
        relatedBooksContainer.appendChild(bookCardContainer)

        const bookCard = new BookCard(bookCardContainer, { book })
        bookCard.render()
        this.childComponents.push(bookCard)
      })
    }
  }

  addToCart(book) {
    // Get current cart from store
    const { cart } = Store.getState()

    // Check if book is already in cart
    const existingItem = cart.find((item) => item.id === book.id)

    if (existingItem) {
      // Increment quantity
      const updatedCart = cart.map((item) => (item.id === book.id ? { ...item, quantity: item.quantity + 1 } : item))

      Store.setState({ cart: updatedCart })
    } else {
      // Add new item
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
    DOM.showToast(`${book.title} added to cart`, "success")

    // Publish cart updated event
    PubSub.publish("cart:updated", Store.getState().cart)
  }

  addToWishlist(book) {
    // In a real app, this would update a wishlist in the store
    DOM.showToast(`${book.title} added to wishlist`, "success")
  }

  async render() {
    // Fetch book details before rendering
    await this.fetchBookDetails()

    // Call parent render method
    super.render()
  }
}
