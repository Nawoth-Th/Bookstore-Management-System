import { Component } from "../core/Component.js"
import { StarRating } from "../components/StarRating.js"
import { store } from "../app.js"
import { BookCard } from "../components/BookCard.js"

export class BookDetailsPage extends Component {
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
      // For now, we'll use mock data
      await new Promise((resolve) => setTimeout(resolve, 500))

      const bookId = this.props.bookId

      // Mock book data
      const book = {
        id: bookId,
        title: "Garis Waktu",
        author: "Fiersa Besari",
        coverImage: "/placeholder.svg?height=400&width=300",
        rating: 4.4,
        reviewCount: 92,
        pageCount: 248,
        language: "Indonesian",
        publisher: "Media Kita",
        publishDate: "2018-02-20",
        isbn: "9786021803453",
        synopsis: `"Garis Waktu" adalah kumpulan puisi dan prosa yang menceritakan perjalanan waktu, perasaan, dan kenangan. Buku ini mengajak pembaca untuk merenungkan makna waktu dalam kehidupan, cinta, dan hubungan antarmanusia. Dengan gaya bahasa yang sederhana namun mendalam, Fiersa Besari menggambarkan berbagai emosi dan pengalaman yang mungkin pernah dirasakan oleh pembaca.

        Setiap tulisan dalam buku ini seperti potongan-potongan kenangan yang tersimpan dalam garis waktu kehidupan. Ada yang bercerita tentang pertemuan, perpisahan, kerinduan, harapan, dan juga penerimaan. Melalui buku ini, pembaca diajak untuk menghargai setiap momen dalam hidup, baik yang menyenangkan maupun yang menyakitkan.`,
        categories: ["Poetry", "Romance", "Indonesian Literature"],
      }

      // Mock related books
      const relatedBooks = [
        {
          id: "rich-people-problems",
          title: "Rich People Problems",
          author: "Kevin Kwan",
          coverImage: "/placeholder.svg?height=200&width=150",
          rating: 4.1,
          reviewCount: 76,
          price: 16.99,
        },
        {
          id: "crazy-rich-asians",
          title: "Crazy Rich Asians",
          author: "Kevin Kwan",
          coverImage: "/placeholder.svg?height=200&width=150",
          rating: 4.2,
          reviewCount: 89,
          price: 14.99,
        },
        {
          id: "light-we-cannot-see",
          title: "All The Light We Cannot See",
          author: "Anthony Doerr",
          coverImage: "/placeholder.svg?height=200&width=150",
          rating: 4.5,
          reviewCount: 120,
          price: 18.99,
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
        <div class="container mx-auto px-4 py-8 text-center">
          <p>Loading book details...</p>
        </div>
      `
    }

    if (error) {
      return `
        <div class="container mx-auto px-4 py-8">
          <div class="bg-red-50 border-l-4 border-red-500 p-4">
            <p class="text-red-700">${error}</p>
          </div>
          <div class="mt-4">
            <a href="/" class="text-primary hover:text-primary-dark">Return to Home</a>
          </div>
        </div>
      `
    }

    if (!book) {
      return `
        <div class="container mx-auto px-4 py-8">
          <p>Book not found.</p>
          <div class="mt-4">
            <a href="/" class="text-primary hover:text-primary-dark">Return to Home</a>
          </div>
        </div>
      `
    }

    return `
      <div class="container mx-auto px-4 py-8">
        <div class="mb-8">
          <a href="/" class="flex items-center text-gray-600 hover:text-primary">
            <svg xmlns="http://www.w3.org/2000/svg" width="24" height="24" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2" stroke-linecap="round" stroke-linejoin="round" class="w-4 h-4 mr-2">
              <path d="m15 18-6-6 6-6" />
            </svg>
            Back to Home
          </a>
        </div>

        <div class="grid grid-cols-1 md:grid-cols-3 gap-8 mb-12">
          <div class="md:col-span-1">
            <div class="relative w-full h-[400px] md:h-[500px]">
              <img
                src="${book.coverImage || "/placeholder.svg"}"
                alt="${book.title}"
                class="w-full h-full object-contain"
              />
            </div>

            <div class="flex justify-center space-x-4 mt-6">
              <button id="add-to-cart-btn" class="py-2 px-4 bg-primary text-white rounded-md hover:bg-primary-dark">
                <svg xmlns="http://www.w3.org/2000/svg" width="24" height="24" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2" stroke-linecap="round" stroke-linejoin="round" class="h-5 w-5 inline-block mr-1">
                  <circle cx="9" cy="21" r="1"></circle>
                  <circle cx="20" cy="21" r="1"></circle>
                  <path d="M1 1h4l2.68 13.39a2 2 0 0 0 2 1.61h9.72a2 2 0 0 0 2-1.61L23 6H6"></path>
                </svg>
                Add to Cart
              </button>
              <button id="add-to-wishlist-btn" class="py-2 px-4 border border-gray-300 text-gray-700 rounded-md hover:bg-gray-50">
                <svg xmlns="http://www.w3.org/2000/svg" width="24" height="24" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2" stroke-linecap="round" stroke-linejoin="round" class="h-5 w-5 inline-block mr-1">
                  <path d="M20.84 4.61a5.5 5.5 0 0 0-7.78 0L12 5.67l-1.06-1.06a5.5 5.5 0 0 0-7.78 7.78l1.06 1.06L12 21.23l7.78-7.78 1.06-1.06a5.5 5.5 0 0 0 0-7.78z"></path>
                </svg>
                Wishlist
              </button>
            </div>
          </div>

          <div class="md:col-span-2">
            <h1 class="text-3xl font-bold mb-2">${book.title}</h1>
            <p class="text-gray-600 mb-4">by ${book.author}</p>

            <div class="flex items-center mb-6">
              <div id="book-rating"></div>
              <span class="ml-2 text-gray-600">
                ${book.rating} (${book.reviewCount} reviews)
              </span>
            </div>

            <div class="mb-8">
              <h2 class="text-xl font-semibold mb-2">Synopsis</h2>
              <p class="text-gray-700 whitespace-pre-line">${book.synopsis}</p>
            </div>

            <div class="grid grid-cols-2 gap-4 mb-8">
              <div>
                <h3 class="font-semibold text-gray-900">Additional Information</h3>
                <ul class="mt-2 space-y-2">
                  <li class="flex justify-between">
                    <span class="text-gray-600">Pages</span>
                    <span>${book.pageCount}</span>
                  </li>
                  <li class="flex justify-between">
                    <span class="text-gray-600">Language</span>
                    <span>${book.language}</span>
                  </li>
                  <li class="flex justify-between">
                    <span class="text-gray-600">Publisher</span>
                    <span>${book.publisher}</span>
                  </li>
                </ul>
              </div>
              <div>
                <h3 class="font-semibold text-gray-900">Details</h3>
                <ul class="mt-2 space-y-2">
                  <li class="flex justify-between">
                    <span class="text-gray-600">Published</span>
                    <span>${book.publishDate}</span>
                  </li>
                  <li class="flex justify-between">
                    <span class="text-gray-600">ISBN</span>
                    <span>${book.isbn}</span>
                  </li>
                  <li class="flex justify-between">
                    <span class="text-gray-600">Categories</span>
                    <span>${book.categories.join(", ")}</span>
                  </li>
                </ul>
              </div>
            </div>
          </div>
        </div>

        <div class="mb-12">
          <div class="flex justify-between items-center mb-6">
            <h2 class="text-2xl font-bold">You may also like</h2>
            <a href="/recommended" class="text-primary hover:text-primary-dark">View All</a>
          </div>
          
          <div class="grid grid-cols-1 md:grid-cols-3 gap-6" id="related-books-container">
            <!-- Related books will be mounted here -->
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
  }

  mountChildren() {
    // Mount star rating component
    if (this.state.book) {
      const bookRatingContainer = document.getElementById("book-rating")
      if (bookRatingContainer) {
        const starRating = new StarRating(bookRatingContainer, { rating: this.state.book.rating })
        starRating.render()
        this.children.push(starRating)
      }
    }

    // Mount related books
    const relatedBooksContainer = document.getElementById("related-books-container")
    if (relatedBooksContainer && this.state.relatedBooks.length > 0) {
      this.state.relatedBooks.forEach((book) => {
        const bookCardContainer = document.createElement("div")
        relatedBooksContainer.appendChild(bookCardContainer)

        const bookCard = new BookCard(bookCardContainer, { book })
        bookCard.render()
        this.children.push(bookCard)
      })
    }
  }

  addToCart(book) {
    // Get current cart from store
    const { cart } = store.getState()

    // Check if book is already in cart
    const existingItem = cart.find((item) => item.id === book.id)

    if (existingItem) {
      // Increment quantity
      const updatedCart = cart.map((item) => (item.id === book.id ? { ...item, quantity: item.quantity + 1 } : item))

      store.setState({ cart: updatedCart })
    } else {
      // Add new item
      store.setState({
        cart: [
          ...cart,
          {
            id: book.id,
            title: book.title,
            author: book.author,
            coverImage: book.coverImage,
            price: 19.99, // Assuming a price if not provided
            quantity: 1,
          },
        ],
      })
    }

    // Show toast notification
    this.showToast(`${book.title} added to cart`)
  }

  addToWishlist(book) {
    // In a real app, this would update a wishlist in the store
    this.showToast(`${book.title} added to wishlist`)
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

  async render() {
    // Fetch book details before rendering
    await this.fetchBookDetails()

    // Call parent render method
    super.render()
  }
}
