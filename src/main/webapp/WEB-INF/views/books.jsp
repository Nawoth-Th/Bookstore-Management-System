<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Books - BOOKverse</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0-alpha1/dist/css/bootstrap.min.css" rel="stylesheet">
    <link href="https://cdn.jsdelivr.net/npm/bootstrap-icons@1.10.0/font/bootstrap-icons.css" rel="stylesheet">
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/styles.css">
</head>
<body>
    <jsp:include page="common/header.jsp" />
    
    <div class="container py-5">
        <h1 class="mb-4">Explore Books</h1>
        
        <c:if test="${not empty sessionScope.message}">
            <div class="alert alert-success alert-dismissible fade show" role="alert">
                ${sessionScope.message}
                <button type="button" class="btn-close" data-bs-dismiss="alert" aria-label="Close"></button>
            </div>
            <c:remove var="message" scope="session" />
        </c:if>
        
        <!-- Advanced Search Form -->
        <div class="card mb-4">
            <div class="card-header bg-white">
                <button class="btn btn-link text-decoration-none p-0" type="button" data-bs-toggle="collapse" data-bs-target="#advancedSearch" aria-expanded="false" aria-controls="advancedSearch">
                    <i class="bi bi-search me-2"></i>Advanced Search
                </button>
            </div>
            <div class="collapse ${not empty searchTitle or not empty searchAuthor or not empty searchCategory or not empty minPrice or not empty maxPrice or not empty minRating ? 'show' : ''}" id="advancedSearch">
                <div class="card-body">
                    <form action="${pageContext.request.contextPath}/books" method="get" class="row g-3">
                        <input type="hidden" name="action" value="search">
                        
                        <div class="col-md-4">
                            <label for="title" class="form-label">Title</label>
                            <input type="text" class="form-control" id="title" name="title" value="${searchTitle}">
                        </div>
                        
                        <div class="col-md-4">
                            <label for="author" class="form-label">Author</label>
                            <input type="text" class="form-control" id="author" name="author" value="${searchAuthor}">
                        </div>
                        
                        <div class="col-md-4">
                            <label for="category" class="form-label">Category</label>
                            <select class="form-select" id="category" name="category">
                                <option value="">All Categories</option>
                                <option value="Programming" ${searchCategory eq 'Programming' ? 'selected' : ''}>Programming</option>
                                <option value="Science" ${searchCategory eq 'Science' ? 'selected' : ''}>Science</option>
                                <option value="Fiction" ${searchCategory eq 'Fiction' ? 'selected' : ''}>Fiction</option>
                                <option value="Business" ${searchCategory eq 'Business' ? 'selected' : ''}>Business</option>
                                <option value="Biography" ${searchCategory eq 'Biography' ? 'selected' : ''}>Biography</option>
                                <option value="Philosophy" ${searchCategory eq 'Philosophy' ? 'selected' : ''}>Philosophy</option>
                                <option value="Psychology" ${searchCategory eq 'Psychology' ? 'selected' : ''}>Psychology</option>
                            </select>
                        </div>
                        
                        <div class="col-md-4">
                            <label for="minPrice" class="form-label">Min Price</label>
                            <input type="number" class="form-control" id="minPrice" name="minPrice" min="0" step="0.01" value="${minPrice}">
                        </div>
                        
                        <div class="col-md-4">
                            <label for="maxPrice" class="form-label">Max Price</label>
                            <input type="number" class="form-control" id="maxPrice" name="maxPrice" min="0" step="0.01" value="${maxPrice}">
                        </div>
                        
                        <div class="col-md-4">
                            <label for="minRating" class="form-label">Min Rating</label>
                            <select class="form-select" id="minRating" name="minRating">
                                <option value="">Any Rating</option>
                                <option value="5" ${minRating eq '5' ? 'selected' : ''}>5 Stars</option>
                                <option value="4" ${minRating eq '4' ? 'selected' : ''}>4+ Stars</option>
                                <option value="3" ${minRating eq '3' ? 'selected' : ''}>3+ Stars</option>
                                <option value="2" ${minRating eq '2' ? 'selected' : ''}>2+ Stars</option>
                                <option value="1" ${minRating eq '1' ? 'selected' : ''}>1+ Stars</option>
                            </select>
                        </div>
                        
                        <div class="col-12">
                            <button type="submit" class="btn btn-primary">Search</button>
                            <a href="${pageContext.request.contextPath}/books" class="btn btn-outline-secondary ms-2">Clear</a>
                        </div>
                    </form>
                </div>
            </div>
        </div>
        
        <!-- Sorting and View Options -->
        <div class="sorting-controls mb-4">
            <h5>Sort Books By:</h5>
            <div class="btn-group" role="group" aria-label="Sort controls">
                <a href="books?action=sort&sortBy=price&order=asc" class="btn ${sortedBy == 'price' && sortOrder == 'asc' ? 'btn-primary' : 'btn-outline-primary'}">
                    Price (Low to High)
                </a>
                <a href="books?action=sort&sortBy=price&order=desc" class="btn ${sortedBy == 'price' && sortOrder == 'desc' ? 'btn-primary' : 'btn-outline-primary'}">
                    Price (High to Low)
                </a>
                <a href="books?action=sort&sortBy=rating&order=desc" class="btn ${sortedBy == 'rating' && sortOrder == 'desc' ? 'btn-primary' : 'btn-outline-primary'}">
                    Rating (High to Low)
                </a>
                <a href="books?action=sort&sortBy=rating&order=asc" class="btn ${sortedBy == 'rating' && sortOrder == 'asc' ? 'btn-primary' : 'btn-outline-primary'}">
                    Rating (Low to High)
                </a>
            </div>
        </div>
        <div class="d-flex justify-content-between align-items-center mb-4">
            <div>
                <span class="text-muted">${books.size()} books found</span>
            </div>
            <div class="d-flex gap-2">
                <div class="dropdown">
                    <button class="btn btn-outline-secondary dropdown-toggle" type="button" id="sortDropdown" data-bs-toggle="dropdown" aria-expanded="false">
                        <i class="bi bi-sort-down me-1"></i>Sort By
                    </button>
                    <ul class="dropdown-menu dropdown-menu-end" aria-labelledby="sortDropdown">
                        <li><a class="dropdown-item" href="${pageContext.request.contextPath}/books?action=sort&sortBy=price&order=asc">Price: Low to High</a></li>
                        <li><a class="dropdown-item" href="${pageContext.request.contextPath}/books?action=sort&sortBy=price&order=desc">Price: High to Low</a></li>
                        <li><a class="dropdown-item" href="${pageContext.request.contextPath}/books?action=sort&sortBy=rating&order=desc">Rating: High to Low</a></li>
                        <li><a class="dropdown-item" href="${pageContext.request.contextPath}/books?action=sort&sortBy=rating&order=asc">Rating: Low to High</a></li>
                    </ul>
                </div>
            </div>
        </div>
        
        <!-- Book Grid -->
        <c:choose>
            <c:when test="${empty books}">
                <div class="text-center py-5">
                    <i class="bi bi-book" style="font-size: 4rem; color: var(--light-gray);"></i>
                    <h2 class="mt-3">No books found</h2>
                    <p class="text-muted mb-4">Try adjusting your search criteria.</p>
                </div>
            </c:when>
            <c:otherwise>
                <div class="row row-cols-1 row-cols-sm-2 row-cols-md-3 row-cols-lg-4 g-4">
                    <c:forEach var="book" items="${books}">
                        <div class="col">
                            <div class="book-card h-100">
                                <div class="book-card-image">
                                    <a href="${pageContext.request.contextPath}/books?action=view&isbn=${book.isbn}">
                                        <img src="${pageContext.request.contextPath}${book.coverImage}" alt="${book.title}" class="img-fluid">
                                    </a>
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
                                    <div class="mt-3 d-flex gap-2">
                                        <a href="${pageContext.request.contextPath}/books?action=view&isbn=${book.isbn}" class="btn btn-outline-primary btn-sm flex-grow-1">Details</a>
                                        <a href="${pageContext.request.contextPath}/cart?action=add&isbn=${book.isbn}&quantity=1" class="btn btn-primary btn-sm flex-grow-1">
                                            <i class="bi bi-cart-plus"></i> Add
                                        </a>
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
    
    <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0-alpha1/dist/js/bootstrap.bundle.min.js"></script>
</body>
</html>
