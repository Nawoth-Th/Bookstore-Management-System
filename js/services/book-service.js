/**
 * BookService - Book data service
 */
const BookService = (() => {
  // Demo books for testing
  const demoBooks = [
    {
      id: "book1",
      title: "The Silent Patient",
      author: "Alex Michaelides",
      coverImage: "/images/book-cover-placeholder.jpg",
      rating: 4.5,
      reviewCount: 120,
      price: 16.99,
      stock: 25,
      pageCount: 325,
      language: "English",
      publisher: "Celadon Books",
      publishDate: "2019-02-05",
      isbn: "9781250301697",
      synopsis:
        "Alicia Berenson's life is seemingly perfect. A famous painter married to an in-demand fashion photographer, she lives in a grand house with big windows overlooking a park in one of London's most desirable areas. One evening her husband Gabriel returns home late from a fashion shoot, and Alicia shoots him five times in the face, and then never speaks another word.",
      categories: ["Thriller", "Mystery", "Psychological Fiction"],
    },
    {
      id: "book2",
      title: "Where the Crawdads Sing",
      author: "Delia Owens",
      coverImage: "/images/book-cover-placeholder.jpg",
      rating: 4.8,
      reviewCount: 156,
      price: 14.99,
      stock: 18,
      pageCount: 368,
      language: "English",
      publisher: "G.P. Putnam's Sons",
      publishDate: "2018-08-14",
      isbn: "9780735219090",
      synopsis:
        "For years, rumors of the 'Marsh Girl' have haunted Barkley Cove, a quiet town on the North Carolina coast. So in late 1969, when handsome Chase Andrews is found dead, the locals immediately suspect Kya Clark, the so-called Marsh Girl.",
      categories: ["Fiction", "Mystery", "Literary Fiction"],
    },
    {
      id: "book3",
      title: "Educated",
      author: "Tara Westover",
      coverImage: "/images/book-cover-placeholder.jpg",
      rating: 4.7,
      reviewCount: 110,
      price: 15.99,
      stock: 12,
      pageCount: 334,
      language: "English",
      publisher: "Random House",
      publishDate: "2018-02-20",
      isbn: "9780399590504",
      synopsis:
        "Born to survivalists in the mountains of Idaho, Tara Westover was seventeen the first time she set foot in a classroom. Her family was so isolated from mainstream society that there was no one to ensure the children received an education, and no one to intervene when one of Tara's older brothers became violent.",
      categories: ["Memoir", "Biography", "Autobiography"],
    },
    {
      id: "book4",
      title: "Becoming",
      author: "Michelle Obama",
      author: "Michelle Obama",
      coverImage: "/images/book-cover-placeholder.jpg",
      rating: 4.9,
      reviewCount: 200,
      price: 18.99,
      stock: 30,
      pageCount: 448,
      language: "English",
      publisher: "Crown",
      publishDate: "2018-11-13",
      isbn: "9781524763138",
      synopsis:
        "In a life filled with meaning and accomplishment, Michelle Obama has emerged as one of the most iconic and compelling women of our era. As First Lady of the United States of America—the first African American to serve in that role—she helped create the most welcoming and inclusive White House in history.",
      categories: ["Memoir", "Biography", "Autobiography"],
    },
    {
      id: "book5",
      title: "The Midnight Library",
      author: "Matt Haig",
      coverImage: "/images/book-cover-placeholder.jpg",
      rating: 4.2,
      reviewCount: 85,
      price: 17.99,
      stock: 22,
      pageCount: 304,
      language: "English",
      publisher: "Viking",
      publishDate: "2020-09-29",
      isbn: "9780525559474",
      synopsis:
        "Between life and death there is a library, and within that library, the shelves go on forever. Every book provides a chance to try another life you could have lived. To see how things would be if you had made other choices.",
      categories: ["Fiction", "Fantasy", "Science Fiction"],
    },
    {
      id: "book6",
      title: "The Four Winds",
      author: "Kristin Hannah",
      coverImage: "/images/book-cover-placeholder.jpg",
      rating: 4.6,
      reviewCount: 92,
      price: 19.99,
      stock: 15,
      pageCount: 464,
      language: "English",
      publisher: "St. Martin's Press",
      publishDate: "2021-02-02",
      isbn: "9781250178602",
      synopsis:
        "Texas, 1934. Millions are out of work and a drought has broken the Great Plains. Farmers are fighting to keep their land and their livelihoods as the crops are failing, the water is drying up, and dust threatens to bury them all.",
      categories: ["Historical Fiction", "Fiction", "Historical"],
    },
  ]

  // Categories
  const categories = [
    { id: "fiction", name: "Fiction" },
    { id: "non-fiction", name: "Non-Fiction" },
    { id: "mystery", name: "Mystery" },
    { id: "sci-fi", name: "Science Fiction" },
    { id: "romance", name: "Romance" },
    { id: "biography", name: "Biography" },
  ]

  // Mock AuthService (replace with actual implementation)
  const AuthService = {
    isAdmin: () => true, // Always return true for demo purposes
  }

  return {
    /**
     * Get all books
     * @param {Object} options - Query options
     * @returns {Promise} Promise resolving to books data
     */
    getBooks: async (options = {}) => {
      // Simulate API call
      await new Promise((resolve) => setTimeout(resolve, 500))

      let filteredBooks = [...demoBooks]

      // Apply filters
      if (options.category) {
        filteredBooks = filteredBooks.filter((book) =>
          book.categories.some((cat) => cat.toLowerCase() === options.category.toLowerCase()),
        )
      }

      if (options.search) {
        const searchLower = options.search.toLowerCase()
        filteredBooks = filteredBooks.filter(
          (book) => book.title.toLowerCase().includes(searchLower) || book.author.toLowerCase().includes(searchLower),
        )
      }

      // Apply sorting
      if (options.sort) {
        switch (options.sort) {
          case "price-asc":
            filteredBooks.sort((a, b) => a.price - b.price)
            break
          case "price-desc":
            filteredBooks.sort((a, b) => b.price - a.price)
            break
          case "rating-desc":
            filteredBooks.sort((a, b) => b.rating - a.rating)
            break
          case "title-asc":
            filteredBooks.sort((a, b) => a.title.localeCompare(b.title))
            break
          default:
            // No sorting
            break
        }
      }

      // Apply pagination
      const page = options.page || 1
      const limit = options.limit || 10
      const startIndex = (page - 1) * limit
      const endIndex = page * limit
      const paginatedBooks = filteredBooks.slice(startIndex, endIndex)

      return {
        books: paginatedBooks,
        total: filteredBooks.length,
        page,
        limit,
        totalPages: Math.ceil(filteredBooks.length / limit),
      }
    },

    /**
     * Get book by ID
     * @param {string} id - Book ID
     * @returns {Promise} Promise resolving to book data
     */
    getBookById: async (id) => {
      // Simulate API call
      await new Promise((resolve) => setTimeout(resolve, 300))

      const book = demoBooks.find((book) => book.id === id)

      if (!book) {
        throw new Error("Book not found")
      }

      return book
    },

    /**
     * Get related books
     * @param {string} id - Book ID
     * @param {number} limit - Number of related books to return
     * @returns {Promise} Promise resolving to related books data
     */
    getRelatedBooks: async (id, limit = 4) => {
      // Simulate API call
      await new Promise((resolve) => setTimeout(resolve, 300))

      const book = demoBooks.find((book) => book.id === id)

      if (!book) {
        throw new Error("Book not found")
      }

      // Get books in the same category
      const relatedBooks = demoBooks
        .filter((b) => b.id !== id && b.categories.some((cat) => book.categories.includes(cat)))
        .slice(0, limit)

      return relatedBooks
    },

    /**
     * Get featured books
     * @param {number} limit - Number of featured books to return
     * @returns {Promise} Promise resolving to featured books data
     */
    getFeaturedBooks: async (limit = 4) => {
      // Simulate API call
      await new Promise((resolve) => setTimeout(resolve, 300))

      // Get books with highest rating
      const featuredBooks = [...demoBooks].sort((a, b) => b.rating - a.rating).slice(0, limit)

      return featuredBooks
    },

    /**
     * Get new releases
     * @param {number} limit - Number of new releases to return
     * @returns {Promise} Promise resolving to new releases data
     */
    getNewReleases: async (limit = 4) => {
      // Simulate API call
      await new Promise((resolve) => setTimeout(resolve, 300))

      // Get books with most recent publish date
      const newReleases = [...demoBooks]
        .sort((a, b) => new Date(b.publishDate) - new Date(a.publishDate))
        .slice(0, limit)

      return newReleases
    },

    /**
     * Get all categories
     * @returns {Promise} Promise resolving to categories data
     */
    getCategories: async () => {
      // Simulate API call
      await new Promise((resolve) => setTimeout(resolve, 200))

      return categories
    },

    /**
     * Add a new book (admin only)
     * @param {Object} bookData - Book data
     * @returns {Promise} Promise resolving to new book data
     */
    addBook: async (bookData) => {
      // Simulate API call
      await new Promise((resolve) => setTimeout(resolve, 500))

      // Check if user is admin
      if (!AuthService.isAdmin()) {
        throw new Error("Unauthorized")
      }

      // Create new book
      const newBook = {
        id: `book${Date.now()}`,
        ...bookData,
      }

      // Add to demo books (in a real app, this would be saved to a database)
      demoBooks.push(newBook)

      return newBook
    },

    /**
     * Update a book (admin only)
     * @param {string} id - Book ID
     * @param {Object} bookData - Book data
     * @returns {Promise} Promise resolving to updated book data
     */
    updateBook: async (id, bookData) => {
      // Simulate API call
      await new Promise((resolve) => setTimeout(resolve, 500))

      // Check if user is admin
      if (!AuthService.isAdmin()) {
        throw new Error("Unauthorized")
      }

      // Find book index
      const bookIndex = demoBooks.findIndex((book) => book.id === id)

      if (bookIndex === -1) {
        throw new Error("Book not found")
      }

      // Update book
      const updatedBook = {
        ...demoBooks[bookIndex],
        ...bookData,
      }

      demoBooks[bookIndex] = updatedBook

      return updatedBook
    },

    /**
     * Delete a book (admin only)
     * @param {string} id - Book ID
     * @returns {Promise} Promise resolving to success message
     */
    deleteBook: async (id) => {
      // Simulate API call
      await new Promise((resolve) => setTimeout(resolve, 500))

      // Check if user is admin
      if (!AuthService.isAdmin()) {
        throw new Error("Unauthorized")
      }

      // Find book index
      const bookIndex = demoBooks.findIndex((book) => book.id === id)

      if (bookIndex === -1) {
        throw new Error("Book not found")
      }

      // Remove book
      demoBooks.splice(bookIndex, 1)

      return { success: true, message: "Book deleted successfully" }
    },
  }
})()
