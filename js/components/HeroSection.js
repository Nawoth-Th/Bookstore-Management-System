import { Component } from "../core/Component.js"

export class HeroSection extends Component {
  constructor(container) {
    super(container)
  }

  template() {
    return `
      <section class="relative overflow-hidden bg-gradient-to-b from-primary/20 to-background py-16 md:py-24">
        <div class="container relative z-10">
          <div class="grid gap-8 md:grid-cols-2 md:gap-12 items-center">
            <div class="space-y-6">
              <h1 class="text-4xl font-bold tracking-tighter sm:text-5xl md:text-6xl">
                Discover Your Next <span class="text-primary">Favorite Book</span>
              </h1>
              <p class="text-lg text-gray-600 md:text-xl">
                Explore our curated collection of bestsellers, new releases, and timeless classics.
              </p>
              <div class="flex flex-col sm:flex-row gap-4">
                <a href="/books" class="inline-flex justify-center py-2 px-4 border border-transparent shadow-sm text-sm font-medium rounded-md text-white bg-primary hover:bg-primary-dark focus:outline-none focus:ring-2 focus:ring-offset-2 focus:ring-primary">
                  Browse Collection
                </a>
                <a href="/books/deals" class="inline-flex justify-center py-2 px-4 border border-gray-300 shadow-sm text-sm font-medium rounded-md text-gray-700 bg-white hover:bg-gray-50 focus:outline-none focus:ring-2 focus:ring-offset-2 focus:ring-primary">
                  Today's Deals
                </a>
              </div>
              <div class="pt-4">
                <div class="relative w-full max-w-lg">
                  <div class="relative">
                    <div class="absolute inset-y-0 left-0 pl-3 flex items-center pointer-events-none">
                      <svg xmlns="http://www.w3.org/2000/svg" width="24" height="24" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2" stroke-linecap="round" stroke-linejoin="round" class="h-4 w-4 text-gray-500">
                        <circle cx="11" cy="11" r="8"></circle>
                        <line x1="21" y1="21" x2="16.65" y2="16.65"></line>
                      </svg>
                    </div>
                    <input type="search" id="search-input" class="block w-full pl-10 pr-20 py-2 border border-gray-300 rounded-md shadow-sm focus:outline-none focus:ring-primary focus:border-primary" placeholder="Search for books, authors, or genres...">
                    <button id="search-button" class="absolute right-1 top-1/2 -translate-y-1/2 h-8 px-4 py-1 bg-primary text-white rounded-md hover:bg-primary-dark">
                      Search
                    </button>
                  </div>
                </div>
              </div>
            </div>
            <div class="relative h-[400px] md:h-[500px] flex items-center justify-center">
              <div class="absolute top-1/2 left-1/2 transform -translate-x-1/2 -translate-y-1/2 w-[280px] h-[350px] md:w-[320px] md:h-[400px] rotate-6 shadow-xl rounded-lg overflow-hidden">
                <img src="/placeholder.svg?height=400&width=320" alt="Featured Book" class="w-full h-full object-cover">
              </div>
              <div class="absolute top-1/2 left-1/2 transform -translate-x-1/2 -translate-y-1/2 w-[280px] h-[350px] md:w-[320px] md:h-[400px] -rotate-6 shadow-xl rounded-lg overflow-hidden">
                <img src="/placeholder.svg?height=400&width=320" alt="Featured Book" class="w-full h-full object-cover">
              </div>
            </div>
          </div>
        </div>
        <div class="absolute inset-0 bg-grid-pattern opacity-10"></div>
      </section>
    `
  }

  bindEvents() {
    // Search functionality
    const searchInput = document.getElementById("search-input")
    const searchButton = document.getElementById("search-button")

    if (searchInput && searchButton) {
      const handleSearch = () => {
        const query = searchInput.value.trim()
        if (query) {
          window.location.href = `/search?q=${encodeURIComponent(query)}`
        }
      }

      searchButton.addEventListener("click", handleSearch)

      searchInput.addEventListener("keypress", (e) => {
        if (e.key === "Enter") {
          handleSearch()
        }
      })
    }
  }
}
