/**
 * Home page
 */
import { Component } from "./component.js"
import { Router } from "./router.js"
import { DOM } from "./dom.js"
import { BookCard } from "./book-card.js"

class HomePage extends Component {
  constructor(container) {
    super(container)

    this.state = {
      featuredBooks: [],
      newReleases: [],
      isLoading: true,
      error: null,
    }
  }

  async fetchData() {
    this.setState({ isLoading: true })

    try {
      // In a real app, this would be API calls
      // For now, use mock data
      await new Promise((resolve) => setTimeout(resolve, 500))

      const featuredBooks = [
        {
          id: "book1",
          title: "The Silent Patient",
          author: "Alex Michaelides",
          coverImage: "/images/book-cover-placeholder.jpg",
          rating: 4.5,
          reviewCount: 120,
          price: 16.99,
        },
        {
          id: "book2",
          title: "Where the Crawdads Sing",
          author: "Delia Owens",
          coverImage: "/images/book-cover-placeholder.jpg",
          rating: 4.8,
          reviewCount: 156,
          price: 14.99,
        },
        {
          id: "book3",
          title: "Educated",
          author: "Tara Westover",
          coverImage: "/images/book-cover-placeholder.jpg",
          rating: 4.7,
          reviewCount: 110,
          price: 15.99,
        },
        {
          id: "book4",
          title: "Becoming",
          author: "Michelle Obama",
          coverImage: "/images/book-cover-placeholder.jpg",
          rating: 4.9,
          reviewCount: 200,
          price: 18.99,
        },
      ]

      const newReleases = [
        {
          id: "book5",
          title: "The Midnight Library",
          author: "Matt Haig",
          coverImage: "/images/book-cover-placeholder.jpg",
          rating: 4.2,
          reviewCount: 85,
          price: 17.99,
        },
        {
          id: "book6",
          title: "The Four Winds",
          author: "Kristin Hannah",
          coverImage: "/images/book-cover-placeholder.jpg",
          rating: 4.6,
          reviewCount: 92,
          price: 19.99,
        },
        {
          id: "book7",
          title: "Project Hail Mary",
          author: "Andy Weir",
          coverImage: "/images/book-cover-placeholder.jpg",
          rating: 4.8,
          reviewCount: 78,
          price: 16.99,
        },
        {
          id: "book8",
          title: "The Last Thing He Told Me",
          author: "Laura Dave",
          coverImage: "/images/book-cover-placeholder.jpg",
          rating: 4.3,
          reviewCount: 65,
          price: 15.99,
        },
      ]

      this.setState({
        featuredBooks,
        newReleases,
        isLoading: false,
      })
    } catch (error) {
      console.error("Error fetching home page data:", error)
      this.setState({
        isLoading: false,
        error: "Failed to load books. Please try again.",
      })
    }
  }

  template() {
    const { isLoading, error } = this.state

    if (isLoading) {
      return `
        <div class="loading-container">
          <div class="loading-spinner"></div>
          <p>Loading books...</p>
        </div>
      `
    }

    if (error) {
      return `
        <div class="error-container">
          <p class="error-message">${error}</p>
          <button id="retry-btn" class="btn btn-primary">Retry</button>
        </div>
      `
    }

    return `
      <div class="home-page">
        <!-- Hero Section -->
        <section class="hero-section">
          <div class="hero-content">
            <div class="hero-text">
              <h1>Discover Your Next <span class="highlight">Favorite Book</span></h1>
              <p>Explore our curated collection of bestsellers, new releases, and timeless classics.</p>
              <div class="hero-buttons">
                <a href="/books" class="btn btn-primary">Browse Collection</a>
                <a href="/books/deals" class="btn btn-secondary">Today's Deals</a>
              </div>
              <div class="search-container">
                <input type="search" id="search-input" placeholder="Search for books, authors, or genres...">
                <button id="search-button" class="btn btn-primary">Search</button>
              </div>
            </div>
            <div class="hero-image">
              <div class="book-stack">
                <img src="/images/book-cover-placeholder.jpg" alt="Featured Book" class="book book-1">
                <img src="/images/book-cover-placeholder.jpg" alt="Featured Book" class="book book-2">
              </div>
            </div>
          </div>
        </section>
        
        <!-- Categories Section -->
        <section class="categories-section">
          <div class="section-header">
            <h2>Browse by Category</h2>
            <a href="/categories" class="view-all">View All</a>
          </div>
          <div class="categories-grid">
            ${this.renderCategories()}
          </div>
        </section>
        
        <!-- Featured Books Section -->
        <section class="featured-books-section">
          <div class="section-header">
            <h2>Featured Books</h2>
            <a href="/books/featured" class="view-all">View All</a>
          </div>
          <div class="books-grid" id="featured-books-container">
            <!-- Book cards will be rendered here -->
          </div>
        </section>
        
        <!-- Promo Section -->
        <section class="promo-section">
          <div class="promo-content">
            <div class="promo-text">
              <h2>Join Our Membership Program</h2>
              <p>Get exclusive benefits including free shipping, member-only discounts, and early access to new releases.</p>
              <a href="/membership" class="btn btn-primary">Learn More</a>
            </div>
            <div class="promo-image">
              <img src="/images/book-cover-placeholder.jpg" alt="Membership Benefits">
            </div>
          </div>
        </section>
        
        <!-- New Releases Section -->
        <section class="new-releases-section">
          <div class="section-header">
            <h2>New Releases</h2>
            <a href="/books/new-releases" class="view-all">View All</a>
          </div>
          <div class="books-grid" id="new-releases-container">
            <!-- Book cards will be rendered here -->
          </div>
        </section>
        
        <!-- Testimonials Section -->
        <section class="testimonials-section">
          <h2>What Our Customers Say</h2>
          <div class="testimonials-grid">
            <div class="testimonial">
              <div class="testimonial-content">
                <p>"BOOKverse has completely transformed my reading experience. Their curated selections are always spot on!"</p>
              </div>
              <div class="testimonial-author">
                <div class="author-avatar">JD</div>
                <div class="author-info">
                  <h4>Jane Doe</h4>
                  <p>Book Lover</p>
                </div>
              </div>
            </div>
            <div class="testimonial">
              <div class="testimonial-content">
                <p>"I've discovered so many amazing authors through BOOKverse that I would have never found otherwise."</p>
              </div>
              <div class="testimonial-author">
                <div class="author-avatar">JS</div>
                <div class="author-info">
                  <h4>John Smith</h4>
                  <p>Avid Reader</p>
                </div>
              </div>
            </div>
            <div class="testimonial">
              <div class="testimonial-content">
                <p>"The customer service is exceptional. They went above and beyond to help me find a rare book."</p>
              </div>
              <div class="testimonial-author">
                <div class="author-avatar">AJ</div>
                <div class="author-info">
                  <h4>Alex Johnson</h4>
                  <p>Book Collector</p>
                </div>
              </div>
            </div>
          </div>
        </section>
        
        <!-- Newsletter Section -->
        <section class="newsletter-section">
          <div class="newsletter-content">
            <h2>Subscribe to Our Newsletter</h2>
            <p>Stay updated with our latest releases, author interviews, and exclusive offers.</p>
            <form id="newsletter-form" class="newsletter-form">
              <input type="email" id="newsletter-email" placeholder="Your email address" required>
              <button type="submit" class="btn btn-primary">Subscribe</button>
            </form>
          </div>
        </section>
      </div>
    `
  }

  renderCategories() {
    const categories = [
      { id: "fiction", name: "Fiction", icon: "book" },
      { id: "non-fiction", name: "Non-Fiction", icon: "journal-richtext" },
      { id: "mystery", name: "Mystery", icon: "search" },
      { id: "sci-fi", name: "Science Fiction", icon: "lightning" },
      { id: "romance", name: "Romance", icon: "heart" },
      { id: "biography", name: "Biography", icon: "person" },
    ]

    return categories
      .map(
        (category) => `
      <a href="/categories/${category.id}" class="category-card">
        <div class="category-icon">
          <i class="bi bi-${category.icon}"></i>
        </div>
        <h3>${category.name}</h3>
      </a>
    `,
      )
      .join("")
  }

  bindEvents() {
    // Search functionality
    const searchInput = document.getElementById("search-input")
    const searchButton = document.getElementById("search-button")

    if (searchInput && searchButton) {
      const handleSearch = () => {
        const query = searchInput.value.trim()
        if (query) {
          Router.navigate(`/search?q=${encodeURIComponent(query)}`)
        }
      }

      searchButton.addEventListener("click", handleSearch)

      searchInput.addEventListener("keypress", (e) => {
        if (e.key === "Enter") {
          handleSearch()
        }
      })
    }

    // Newsletter form
    const newsletterForm = document.getElementById("newsletter-form")
    if (newsletterForm) {
      newsletterForm.addEventListener("submit", (e) => {
        e.preventDefault()

        const email = document.getElementById("newsletter-email").value

        // In a real app, this would be an API call
        // For now, just show a success message
        DOM.showToast(`Thank you for subscribing with ${email}!`, "success")

        // Reset form
        newsletterForm.reset()
      })
    }

    // Retry button
    const retryBtn = document.getElementById("retry-btn")
    if (retryBtn) {
      retryBtn.addEventListener("click", () => {
        this.fetchData()
      })
    }
  }

  initChildren() {
    // Render featured books
    const featuredBooksContainer = document.getElementById("featured-books-container")
    if (featuredBooksContainer && this.state.featuredBooks.length > 0) {
      this.state.featuredBooks.forEach((book) => {
        const bookCardContainer = document.createElement("div")
        bookCardContainer.className = "book-card-wrapper"
        featuredBooksContainer.appendChild(bookCardContainer)

        const bookCard = new BookCard(bookCardContainer, { book })
        bookCard.render()
        this.childComponents.push(bookCard)
      })
    }

    // Render new releases
    const newReleasesContainer = document.getElementById("new-releases-container")
    if (newReleasesContainer && this.state.newReleases.length > 0) {
      this.state.newReleases.forEach((book) => {
        const bookCardContainer = document.createElement("div")
        bookCardContainer.className = "book-card-wrapper"
        newReleasesContainer.appendChild(bookCardContainer)

        const bookCard = new BookCard(bookCardContainer, { book })
        bookCard.render()
        this.childComponents.push(bookCard)
      })
    }
  }

  async render() {
    // Fetch data before rendering
    await this.fetchData()

    // Call parent render method
    super.render()
  }
}
