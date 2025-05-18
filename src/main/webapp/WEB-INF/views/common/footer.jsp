<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>

<footer>
  <div class="container">
    <div class="footer-content">
      <div>
        <div class="footer-brand">BOOK<span>verse</span></div>
        <p>Your one-stop shop for all your reading needs. Find your favorite books and discover new ones.</p>
      </div>
      
      <div>
        <h5 class="mb-3">Explore</h5>
        <ul class="footer-links">
          <li class="footer-link"><a href="${pageContext.request.contextPath}/books">All Books</a></li>
          <li class="footer-link"><a href="${pageContext.request.contextPath}/books?action=sort&sortBy=rating&order=desc">Top Rated</a></li>
          <li class="footer-link"><a href="${pageContext.request.contextPath}/books?action=sort&sortBy=price&order=asc">Affordable</a></li>
        </ul>
      </div>
      
      <div>
        <h5 class="mb-3">Company</h5>
        <ul class="footer-links">
          <li class="footer-link"><a href="#">About Us</a></li>
          <li class="footer-link"><a href="#">Contact</a></li>
          <li class="footer-link"><a href="#">Terms & Conditions</a></li>
        </ul>
      </div>
      
      <div class="footer-newsletter">
        <h5 class="mb-3">Stay Updated</h5>
        <p>Subscribe to our newsletter for the latest book releases and promotions.</p>
        <form class="mt-3">
          <div class="input-group">
            <input type="email" class="form-control" placeholder="Your email" aria-label="Your email">
            <button class="btn" type="button">Subscribe</button>
          </div>
        </form>
      </div>
    </div>
    
    <div class="footer-bottom">
      <p>© 2023 BOOKverse. All rights reserved.</p>
    </div>
  </div>
</footer>

<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0-alpha1/dist/js/bootstrap.bundle.min.js" integrity="sha384-w76AqPfDkMBDXo30jS1Sgez6pr3x5MlQ1ZAGC+nuZB+EYdgRZgiwxhTBTkF7CXvN" crossorigin="anonymous"></script>
<script>
  // Initialize all dropdowns
  document.addEventListener('DOMContentLoaded', function() {
    // This ensures dropdowns work even if Bootstrap isn't fully initializing them
    var dropdownElementList = [].slice.call(document.querySelectorAll('.dropdown-toggle'));
    dropdownElementList.map(function(dropdownToggleEl) {
      return new bootstrap.Dropdown(dropdownToggleEl);
    });
  });
</script>
