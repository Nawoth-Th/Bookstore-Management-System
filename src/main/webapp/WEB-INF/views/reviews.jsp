<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Reviews for ${book.title} - BOOKverse</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0-alpha1/dist/css/bootstrap.min.css" rel="stylesheet">
    <link href="https://cdn.jsdelivr.net/npm/bootstrap-icons@1.10.0/font/bootstrap-icons.css" rel="stylesheet">
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/styles.css">
</head>
<body>
    <jsp:include page="common/header.jsp" />
    
    <div class="container py-5">
        <div class="mb-4">
            <a href="${pageContext.request.contextPath}/books?action=view&isbn=${book.isbn}" class="text-decoration-none">
                <i class="bi bi-arrow-left"></i> Back to Book Details
            </a>
        </div>
        
        <div class="d-flex align-items-center mb-4">
            <div class="me-4">
                <img src="${pageContext.request.contextPath}/images/book-cover-placeholder.jpg" alt="${book.title}" 
                     style="width: 100px; height: 150px; object-fit: cover;">
            </div>
            
            <div>
                <h1 class="mb-2">Reviews for ${book.title}</h1>
                <p class="mb-1">by ${book.author}</p>
                <div class="d-flex align-items-center">
                    <div class="rating-stars">
                        <c:forEach begin="1" end="5" var="i">
                            <i class="bi ${i <= book.rating ? 'bi-star-fill' : 'bi-star'}"></i>
                        </c:forEach>
                    </div>
                    <span class="ms-2">${book.rating} (${reviews.size()} reviews)</span>
                </div>
            </div>
        </div>
        
        <c:if test="${not empty sessionScope.user}">
            <div class="card mb-4">
                <div class="card-body">
                    <h3 class="card-title">Write a Review</h3>
                    <form action="${pageContext.request.contextPath}/reviews" method="post">
                        <input type="hidden" name="isbn" value="${book.isbn}">
                        <input type="hidden" name="bookTitle" value="${book.title}">
                        
                        <div class="mb-3">
                            <label for="rating" class="form-label">Rating</label>
                            <select class="form-control" id="rating" name="rating" required>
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
        
        <div>
            <h2 class="mb-4">All Reviews</h2>
            
            <c:forEach var="review" items="${reviews}">
                <div class="card mb-3">
                    <div class="card-body">
                        <div class="d-flex justify-content-between mb-2">
                            <div>
                                <h5 class="card-title">${review.username}</h5>
                                <div class="rating-stars">
                                    <c:forEach begin="1" end="5" var="i">
                                        <i class="bi ${i <= review.rating ? 'bi-star-fill' : 'bi-star'}"></i>
                                    </c:forEach>
                                </div>
                            </div>
                            <small class="text-muted">${review.reviewDate}</small>
                        </div>
                        <p class="card-text">${review.comment}</p>
                        
                        <c:if test="${sessionScope.user.userId eq review.userId || sessionScope.user.admin}">
                            <div class="text-end">
                                <a href="${pageContext.request.contextPath}/reviews?action=delete&id=${review.reviewId}&isbn=${book.isbn}" 
                                   class="text-danger" onclick="return confirm('Are you sure you want to delete this review?')">
                                    Delete
                                </a>
                            </div>
                        </c:if>
                    </div>
                </div>
            </c:forEach>
            
            <c:if test="${empty reviews}">
                <div class="text-center py-4">
                    <p>No reviews yet. Be the first to review this book!</p>
                </div>
            </c:if>
        </div>
    </div>
    
    <jsp:include page="common/footer.jsp" />
</body>
</html>
