<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>BOOKverse - Your Online Bookstore</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0-alpha1/dist/css/bootstrap.min.css" rel="stylesheet">
    <link href="https://cdn.jsdelivr.net/npm/bootstrap-icons@1.10.0/font/bootstrap-icons.css" rel="stylesheet">
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/modern-styles.css">
</head>
<body>
    <jsp:include page="/WEB-INF/views/common/header.jsp" />
    
    <main>
        <!-- Hero Section -->
        <section class="hero-section">
            <div class="container">
                <div class="row align-items-center">
                    <div class="col-lg-6">
                        <h1 class="hero-title">Discover Your Next Favorite Book</h1>
                        <p class="hero-subtitle">Explore our vast collection of books across all genres. From bestsellers to rare finds, we have something for every reader.</p>
                        <div class="d-flex gap-3">
                            <a href="${pageContext.request.contextPath}/books" class="btn btn-light btn-lg">
                                <i class="bi bi-book me-2"></i>Browse Books
                            </a>
                            <a href="${pageContext.request.contextPath}/category/new" class="btn btn-outline-light btn-lg">
                                <i class="bi bi-star me-2"></i>New Releases
                            </a>
                        </div>
                    </div>
                    <div class="col-lg-6 d-none d-lg-block">
                        <div class="text-center">
                            <img src="${pageContext.request.contextPath}/images/hero-books.png" alt="Books collection" class="img-fluid" style="max-height: 400px;">
                        </div>
                    </div>
                </div>
            </div>
        </section>
        
        <!-- Featured Categories -->
        <section class="container py-5">
            <h2 class="section-title">Browse by Category</h2>
            <div class="row g-4">
                <div class="col-6 col-md-4 col-lg-2">
                    <a href="${pageContext.request.contextPath}/category/fiction" class="text-decoration-none">
                        <div class="card text-center h-100">
                            <div class="card-body">
                                <i class="bi bi-book text-primary" style="font-size: 2.5rem;"></i>
                                <h3 class="h6 mt-3">Fiction</h3>
                            </div>
                        </div>
                    </a>
                </div>
                <div class="col-6 col-md-4 col-lg-2">
                    <a href="${pageContext.request.contextPath}/category/business" class="text-decoration-none">
                        <div class="card text-center h-100">
                            <div class="card-body">
                                <i class="bi bi-briefcase text-primary" style="font-size: 2.5rem;"></i>
                                <h3 class="h6 mt-3">Business</h3>
                            </div>
                        </div>
                    </a>
                </div>
                <div class="col-6 col-md-4 col-lg-2">
                    <a href="${pageContext.request.contextPath}/category/science" class="text-decoration-none">
                        <div class="card text-center h-100">
                            <div class="card-body">
                                <i class="bi bi-lightbulb text-primary" style="font-size: 2.5rem;"></i>
                                <h3 class="h6 mt-3">Science</h3>
                            </div>
                        </div>
                    </a>
                </div>
                <div class="col-6 col-md-4 col-lg-2">
                    <a href="${pageContext.request.contextPath}/category/biography" class="text-decoration-none">
                        <div class="card text-center h-100">
                            <div class="card-body">
                                <i class="bi bi-person text-primary" style="font-size: 2.5rem;"></i>
                                <h3 class="h6 mt-3">Biography</h3>
                            </div>
                        </div>
                    </a>
                </div>
                <div class="col-6 col-md-4 col-lg-2">
                    <a href="${pageContext.request.contextPath}/category/philosophy" class="text-decoration-none">
                        <div class="card text-center h-100">
                            <div class="card-body">
                                <i class="bi bi-chat-quote text-primary" style="font-size: 2.5rem;"></i>
                                <h3 class="h6 mt-3">Philosophy</h3>
                            </div>
                        </div>
                    </a>
                </div>
                <div class="col-6 col-md-4 col-lg-2">
                    <a href="${pageContext.request.contextPath}/category/all" class="text-decoration-none">
                        <div class="card text-center h-100">
                            <div class="card-body">
                                <i class="bi bi-grid text-primary" style="font-size: 2.5rem;"></i>
                                <h3 class="h6 mt-3">All Genres</h3>
                            </div>
                        </div>
                    </a>
                </div>
            </div>
        </section>
        
        <c:if test="${not empty newBooks}">
            <section class="container py-5">
                <div class="d-flex justify-content-between align-items-center mb-4">
                    <h2 class="section-title mb-0">New Releases</h2>
                    <a href="${pageContext.request.contextPath}/category/new" class="view-all">View All <i class="bi bi-arrow-right"></i></a>
                </div>
                <div class="book-grid">
                    <c:forEach var="book" items="${newBooks}" varStatus="status">
                        <c:if test="${status.index < 6}">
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
                        </c:if>
                    </c:forEach>
                </div>
            </section>
        </c:if>
        
        <c:if test="${not empty topBooks}">
            <section class="container py-5">
                <div class="d-flex justify-content-between align-items-center mb-4">
                    <h2 class="section-title mb-0">Top Rated Books</h2>
                    <a href="${pageContext.request.contextPath}/category/top" class="view-all">View All <i class="bi bi-arrow-right"></i></a>
                </div>
                <div class="book-grid">
                    <c:forEach var="book" items="${topBooks}" varStatus="status">
                        <c:if test="${status.index < 6}">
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
                        </c:if>
                    </c:forEach>
                </div>
            </section>
        </c:if>
    </main>
    
    <jsp:include page="/WEB-INF/views/common/footer.jsp" />
</body>
</html>
