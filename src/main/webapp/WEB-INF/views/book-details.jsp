<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>${book.title} - BOOKverse</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0-alpha1/dist/css/bootstrap.min.css" rel="stylesheet">
    <link href="https://cdn.jsdelivr.net/npm/bootstrap-icons@1.10.0/font/bootstrap-icons.css" rel="stylesheet">
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/styles.css">
</head>
<body>
    <jsp:include page="common/header.jsp" />
    
    <div class="container py-5">
        <div class="mb-4">
            <a href="${pageContext.request.contextPath}/books" class="text-decoration-none">
                <i class="bi bi-arrow-left"></i> Back to Books
            </a>
        </div>
        
        <c:if test="${not empty sessionScope.message}">
            <div class="alert alert-success alert-dismissible fade show" role="alert">
                ${sessionScope.message}
                <button type="button" class="btn-close" data-bs-dismiss="alert" aria-label="Close"></button>
            </div>
            <c:remove var="message" scope="session" />
        </c:if>
        
        <div class="book-detail">
            <div class="book-detail-image">
                <img src="${pageContext.request.contextPath}${book.coverImage}" alt="${book.title}" class="img-fluid">
                
                <div class="mt-4">
                    <form action="${pageContext.request.contextPath}/cart" method="get" class="d-flex">
                        <input type="hidden" name="action" value="add">
                        <input type="hidden" name="isbn" value="${book.isbn}">
                        <div class="input-group">
                            <span class="input-group-text">Qty</span>
                            <input type="number" name="quantity" value="1" min="1" max="${book.quantity}" class="form-control" style="width: 70px;">
                            <button type="submit" class="btn btn-primary">
                                <i class="bi bi-cart-plus me-2"></i>Add to Cart
                            </button>
                        </div>
                    </form>
                </div>
                
                <c:if test="${book.quantity <= 0}">
                    <div class="alert alert-danger mt-3">
                        <i class="bi bi-exclamation-triangle me-2"></i>Out of Stock
                    </div>
                </c:if>
                
                <c:if test="${book.quantity > 0 && book.quantity <= 5}">
                    <div class="alert alert-warning mt-3">
                        <i class="bi bi-exclamation-circle me-2"></i>Only ${book.quantity} left in stock
                    </div>
                </c:if>
            </div>
            
            <div class="book-detail-info">
                <h1 class="book-detail-title">${book.title}</h1>
                <p class="book-detail-author">by ${book.author}</p>
                
                <div class="book-detail-rating">
                    <div class="rating-stars">
                        <c:forEach begin="1" end="5" var="i">
                            <i class="bi ${i <= book.rating ? 'bi-star-fill' : 'bi-star'}"></i>
                        </c:forEach>
                    </div>
                    <span class="rating-count">${book.rating} (${reviewCount} reviews)</span>
                </div>
                
                <div class="book-detail-price mt-3 mb-4">
                    <span class="fs-4 fw-bold">$${book.price}</span>
                </div>
                
                <div class="book-detail-section">
                    <h2 class="book-detail-section-title">Description</h2>
                    <p class="book-detail-synopsis">${book.description}</p>
                </div>
                
                <div class="book-info-grid">
                    <div>
                        <h2 class="book-detail-section-title">Book Details</h2>
                        <ul class="book-info-list">
                            <li class="book-info-item">
                                <span class="book-info-label">ISBN</span>
                                <span>${book.isbn}</span>
                            </li>
                            <li class="book-info-item">
                                <span class="book-info-label">Category</span>
                                <span>${book.category}</span>
                            </li>
                            <li class="book-info-item">
                                <span class="book-info-label">Rating</span>
                                <span>${book.rating} / 5</span>
                            </li>
                        </ul>
                    </div>
                </div>
                
                <!-- Review Section -->
                <div class="book-detail-section mt-5">
                    <div class="d-flex justify-content-between align-items-center">
                        <h2 class="book-detail-section-title">Customer Reviews</h2>
                        <a href="${pageContext.request.contextPath}/reviews?isbn=${book.isbn}" class="btn btn-outline-primary btn-sm">
                            View All Reviews
                        </a>
                    </div>
                    
                    <c:if test="${not empty sessionScope.user}">
                        <div class="card mb-4">
                            <div class="card-body">
                                <h3 class="h6 mb-3">Write a Review</h3>
                                <form action="${pageContext.request.contextPath}/reviews" method="post">
                                    <input type="hidden" name="isbn" value="${book.isbn}">
                                    <div class="mb-3">
                                        <label for="rating" class="form-label">Rating</label>
                                        <select class="form-select" id="rating" name="rating" required>
                                            <option value="">Select Rating</option>
                                            <option value="5">5 - Excellent</option>
                                            <option value="4">4 - Very Good</option>
                                            <option value="3">3 - Good</option>
                                            <option value="2">2 - Fair</option>
                                            <option value="1">1 - Poor</option>
                                        </select>
                                    </div>
                                    <div class="mb-3">
                                        <label for="comment" class="form-label">Your Review</label>
                                        <textarea class="form-control" id="comment" name="comment" rows="3" required></textarea>
                                    </div>
                                    <button type="submit" class="btn btn-primary">Submit Review</button>
                                </form>
                            </div>
                        </div>
                    </c:if>
                    
                    <c:choose>
                        <c:when test="${empty recentReviews}">
                            <p class="text-muted">No reviews yet. Be the first to review this book!</p>
                        </c:when>
                        <c:otherwise>
                            <div class="mt-4">
                                <c:forEach var="review" items="${recentReviews}" varStatus="status">
                                    <c:if test="${status.index < 3}">
                                        <div class="card mb-3">
                                            <div class="card-body">
                                                <div class="d-flex justify-content-between mb-2">
                                                    <div>
                                                        <h5 class="card-title h6">${review.username}</h5>
                                                        <div class="rating-stars">
                                                            <c:forEach begin="1" end="5" var="i">
                                                                <i class="bi ${i <= review.rating ? 'bi-star-fill' : 'bi-star'}"></i>
                                                            </c:forEach>
                                                        </div>
                                                    </div>
                                                    <small class="text-muted">${review.reviewDate}</small>
                                                </div>
                                                <p class="card-text">${review.comment}</p>
                                            </div>
                                        </div>
                                    </c:if>
                                </c:forEach>
                            </div>
                        </c:otherwise>
                    </c:choose>
                </div>
            </div>
        </div>
    </div>
    
    <jsp:include page="common/footer.jsp" />
    
    <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0-alpha1/dist/js/bootstrap.bundle.min.js"></script>
</body>
</html>
