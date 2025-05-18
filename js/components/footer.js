/**
 * Footer component
 */
import Component from "./component.js"

class Footer extends Component {
  constructor(container) {
    super(container)
  }

  template() {
    return `
      <div class="footer-container">
        <div class="footer-content">
          <div class="footer-grid">
            <div class="footer-column">
              <a href="/" class="footer-logo">BOOKverse</a>
              <p class="footer-description">
                Your premier destination for books across all genres. Discover, read, and share the joy of literature.
              </p>
            </div>
            
            <div class="footer-column">
              <h3 class="footer-heading">Quick Links</h3>
              <ul class="footer-links">
                <li><a href="/books">All Books</a></li>
                <li><a href="/books/bestsellers">Bestsellers</a></li>
                <li><a href="/books/new-releases">New Releases</a></li>
                <li><a href="/books/coming-soon">Coming Soon</a></li>
                <li><a href="/books/sale">Books on Sale</a></li>
              </ul>
            </div>
            
            <div class="footer-column">
              <h3 class="footer-heading">Contact Us</h3>
              <ul class="footer-contact">
                <li>
                  <i class="bi bi-geo-alt"></i>
                  <span>123 Book Street, Reading City, RC 12345</span>
                </li>
                <li>
                  <i class="bi bi-telephone"></i>
                  <span>(555) 123-4567</span>
                </li>
                <li>
                  <i class="bi bi-envelope"></i>
                  <span>info@bookverse.com</span>
                </li>
              </ul>
            </div>
          </div>
          
          <div class="footer-bottom">
            <p>&copy; ${new Date().getFullYear()} BOOKverse. All rights reserved.</p>
          </div>
        </div>
      </div>
    `
  }
}
