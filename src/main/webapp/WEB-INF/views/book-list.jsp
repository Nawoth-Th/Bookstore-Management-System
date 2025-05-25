<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>${pageTitle} - BOOKverse</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0-alpha1/dist/css/bootstrap.min.css" rel="stylesheet">
    <link href="https://cdn.jsdelivr.net/npm/bootstrap-icons@1.10.0/font/bootstrap-icons.css" rel="stylesheet">
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/modern-styles.css">
</head>
<body>
    <jsp:include page="common/header.jsp" />
    
    <div class="hero-section">
        <div class="container">
            <div class="row">
                <div class="col-md-8 offset-md-2 text-center">
                    <h1 class="hero-title">${pageTitle}</h1>
                    <p class="hero-subtitle">${pageDescription}</p>
                </div>
            </div>
        </div>
    </div>
    
    <div class="container py-5">
        <c:choose>
            <c:when test="${empty books}">
                <div class="text-center py-5">
                    <i class="bi bi-book" style="font-size: 4rem; color: var(--text-lighter);"></i>
                    <h2 class="mt-3">No books found</h2>
                    <p class="text-muted mb-4">We couldn't find any books matching your criteria.</p>
                    <a href="${pageContext.request.contextPath}/books" class="btn btn-primary">Browse All Books</a>
                </div>
            </c:when>
            <c:otherwise>
                <div class="row mb-4">
                    <div class="col-md-6">
                        <h2 class="h4">Found ${books.size()} books</h2>
                    </div>
                    <div class="col-md-6 text-md-end">
                        <div class="btn-group">
                            <button type="button" class="btn btn-outline-primary dropdown-toggle" data-bs-toggle="dropdown" aria-expanded="false">
                                <i class="bi bi-sort-down me-1"></i> Sort By
                            </button>
                            <ul class="dropdown-menu dropdown-menu-end">
                                <li><a class="dropdown-item" href="${pageContext.request.contextPath}/books?action=sort&sortBy=title&order=asc">Title (A-Z)</a></li>
                                <li><a class="dropdown-item" href="${pageContext.request.contextPath}/books?action=sort&sortBy=title&order=desc">Title (Z-A)</a></li>
                                <li><a class="dropdown-item" href="${pageContext.request.contextPath}/books?action=sort&sortBy=price&order=asc">Price (Low to High)</a></li>
                                <li><a class="dropdown-item" href="${pageContext.request.contextPath}/books?action=sort&sortBy=price&order=desc">Price (High to Low)</a></li>
                                <li><a class="dropdown-item" href="${pageContext.request.contextPath}/books?action=sort&sortBy=rating&order=desc">Rating (Highest)</a></li>
                            </ul>
                        </div>
                    </div>
                </div>
                
                <div class="book-grid">
                    <c:forEach var="book" items="${books}">
                        <div class="book-card">
                            <div class="book-card-image">
                                <img src="${pageContext.request.contextPath}/images/book-cover-placeholder.jpg" alt="${book.title}">
                            </div>
                            <div class="book-card-content">
                                <h3 class="book-title">
                                    <a href="${pageContext.request.contextPath}/books?action=view&isbn=${book.isbn}">${book.title}</a>
                                </h3>
                                <p class="book-author">by ${book.author}</p>
                                <div class="d-flex justify-content-between align-items-center mt-2">
                                    <div class="book-rating">
                                        <div class="rating-stars">
                                            <c:forEach begin="1" end="5" var="i">
                                                <i class="bi ${i <= book.rating ? 'bi-star-fill' : 'bi-star'}"></i>
                                            </c:forEach>
                                        </div>
                                        <span class="rating-count">${book.rating}</span>
                                    </div>
                                    <span class="book-price fw-bold">$${book.price}</span>
                                </div>
                                <div class="mt-3">
                                    <a href="${pageContext.request.contextPath}/cart?action=add&isbn=${book.isbn}&quantity=1" class="btn btn-outline-primary w-100">
                                        <i class="bi bi-cart-plus me-1"></i> Add to Cart
                                    </a>
                                </div>
                            </div>
                        </div>
                    </c:forEach>
                </div>
            </c:otherwise>
        </c:choose>
    </div>
    
    <jsp:include page="common/footer.jsp" />
</body>
</html>
