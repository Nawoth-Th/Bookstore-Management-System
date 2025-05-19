<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>${categoryName} - BOOKverse</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0-alpha1/dist/css/bootstrap.min.css" rel="stylesheet">
    <link href="https://cdn.jsdelivr.net/npm/bootstrap-icons@1.10.0/font/bootstrap-icons.css" rel="stylesheet">
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/styles.css">
</head>
<body>
    <jsp:include page="common/header.jsp" />
    
    <div class="container py-5">
        <h1 class="mb-4">${categoryName}</h1>
        
        <!-- Category Navigation -->
        <div class="category-list mb-5">
            <a href="${pageContext.request.contextPath}/category/all" class="category-item ${activeCategory eq 'all' ? 'active' : ''}">All Genres</a>
            <a href="${pageContext.request.contextPath}/category/business" class="category-item ${activeCategory eq 'business' ? 'active' : ''}">Business</a>
            <a href="${pageContext.request.contextPath}/category/science" class="category-item ${activeCategory eq 'science' ? 'active' : ''}">Science</a>
            <a href="${pageContext.request.contextPath}/category/fiction" class="category-item ${activeCategory eq 'fiction' ? 'active' : ''}">Fiction</a>
            <a href="${pageContext.request.contextPath}/category/philosophy" class="category-item ${activeCategory eq 'philosophy' ? 'active' : ''}">Philosophy</a>
            <a href="${pageContext.request.contextPath}/category/biography" class="category-item ${activeCategory eq 'biography' ? 'active' : ''}">Biography</a>
        </div>
        
        <c:choose>
            <c:when test="${empty books}">
                <div class="text-center py-5">
                    <p>No books found in this category.</p>
                    <a href="${pageContext.request.contextPath}/books" class="btn btn-primary mt-3">Browse All Books</a>
                </div>
            </c:when>
            <c:otherwise>
                <div class="row row-cols-1 row-cols-sm-2 row-cols-md-3 row-cols-lg-4 g-4">
                    <c:forEach var="book" items="${books}">
                        <div class="col">
                            <div class="book-card h-100">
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
                                        <span class="book-price">$${book.price}</span>
                                    </div>
                                    <div class="mt-3">
                                        <a href="${pageContext.request.contextPath}/cart?action=add&isbn=${book.isbn}&quantity=1" class="btn btn-outline w-100">Add to Cart</a>
                                    </div>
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
