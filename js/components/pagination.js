/**
 * Pagination component
 * Displays pagination controls
 */
class Pagination extends Component {
  constructor(container, props) {
    super(container, props)

    // Default props
    this.currentPage = props.currentPage || 1
    this.totalPages = props.totalPages || 1
    this.onPageChange = props.onPageChange || (() => {})
  }

  template() {
    if (this.totalPages <= 1) {
      return ""
    }

    const pages = []
    const maxVisiblePages = 5

    // Calculate range of visible pages
    let startPage = Math.max(1, this.currentPage - Math.floor(maxVisiblePages / 2))
    const endPage = Math.min(this.totalPages, startPage + maxVisiblePages - 1)

    // Adjust if we're near the end
    if (endPage - startPage + 1 < maxVisiblePages) {
      startPage = Math.max(1, endPage - maxVisiblePages + 1)
    }

    // Add first page
    if (startPage > 1) {
      pages.push(`
        <li class="page-item">
          <button class="page-link" data-page="1">1</button>
        </li>
      `)

      // Add ellipsis if needed
      if (startPage > 2) {
        pages.push(`
          <li class="page-item disabled">
            <span class="page-link">...</span>
          </li>
        `)
      }
    }

    // Add visible pages
    for (let i = startPage; i <= endPage; i++) {
      pages.push(`
        <li class="page-item ${i === this.currentPage ? "active" : ""}">
          <button class="page-link" data-page="${i}">${i}</button>
        </li>
      `)
    }

    // Add last page
    if (endPage < this.totalPages) {
      // Add ellipsis if needed
      if (endPage < this.totalPages - 1) {
        pages.push(`
          <li class="page-item disabled">
            <span class="page-link">...</span>
          </li>
        `)
      }

      pages.push(`
        <li class="page-item">
          <button class="page-link" data-page="${this.totalPages}">${this.totalPages}</button>
        </li>
      `)
    }

    return `
      <nav aria-label="Page navigation">
        <ul class="pagination">
          <li class="page-item ${this.currentPage === 1 ? "disabled" : ""}">
            <button class="page-link" data-page="${this.currentPage - 1}" ${this.currentPage === 1 ? "disabled" : ""}>
              <i class="bi bi-chevron-left"></i>
            </button>
          </li>
          
          ${pages.join("")}
          
          <li class="page-item ${this.currentPage === this.totalPages ? "disabled" : ""}">
            <button class="page-link" data-page="${this.currentPage + 1}" ${this.currentPage === this.totalPages ? "disabled" : ""}>
              <i class="bi bi-chevron-right"></i>
            </button>
          </li>
        </ul>
      </nav>
    `
  }

  bindEvents() {
    // Page buttons
    const pageButtons = this.container.querySelectorAll(".page-link:not([disabled])")
    pageButtons.forEach((button) => {
      button.addEventListener("click", () => {
        const page = Number.parseInt(button.dataset.page, 10)
        if (page !== this.currentPage) {
          this.onPageChange(page)
        }
      })
    })
  }

  updateProps(props) {
    this.currentPage = props.currentPage || this.currentPage
    this.totalPages = props.totalPages || this.totalPages
    this.onPageChange = props.onPageChange || this.onPageChange
    this.render()
  }
}
