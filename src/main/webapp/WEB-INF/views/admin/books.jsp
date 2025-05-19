<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Manage Books - Admin Dashboard - BOOKverse</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0-alpha1/dist/css/bootstrap.min.css" rel="stylesheet">
    <link href="https://cdn.jsdelivr.net/npm/bootstrap-icons@1.10.0/font/bootstrap-icons.css" rel="stylesheet">
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/styles.css">
</head>
<body>
    <div class="admin-container">
        <jsp:include page="admin-sidebar.jsp" />
        
        <div class="admin-content">
            <div class="admin-header">
                <h1 class="admin-title">Manage Books</h1>
                <div>
                    <span class="me-2">Welcome, ${sessionScope.user.fullName}</span>
                    <a href="${pageContext.request.contextPath}/profile" class="btn btn-sm btn-outline-primary">
                        <i class="bi bi-person"></i> Profile
                    </a>
                </div>
            </div>
            
            <div class="admin-card">
                <div class="d-flex justify-content-between align-items-center mb-4">
                    <div>
                        <h2 class="card-title h5 mb-0">Book Inventory</h2>
                        <p class="text-muted small mb-0">Manage your book inventory</p>
                    </div>
                    <a href="${pageContext.request.contextPath}/admin/books?action=new" class="btn btn-primary">
                        <i class="bi bi-plus-circle"></i> Add New Book
                    </a>
                </div>

                <div class="mb-4">
                    <form action="admin-books" method="post">
                        <input type="hidden" name="action" value="bulkAdd">
                        <button type="submit" class="btn btn-success">
                            <i class="bi bi-plus-circle"></i> Add Sample Books in Bulk
                        </button>
                    </form>
                </div>
                
                <div class="table-responsive">
                    <table class="admin-table">
                        <thead>
                            <tr>
                                <th>ISBN</th>
                                <th>Title</th>
                                <th>Author</th>
                                <th>Category</th>
                                <th>Price</th>
                                <th>Rating</th>
                                <th>Stock</th>
                                <th>Actions</th>
                            </tr>
                        </thead>
                        <tbody>
                            <c:forEach var="book" items="${books}">
                                <tr>
                                    <td>${book.isbn}</td>
                                    <td>${book.title}</td>
                                    <td>${book.author}</td>
                                    <td>${book.category}</td>
                                    <td>$${book.price}</td>
                                    <td>
                                        <div class="rating-stars">
                                            <c:forEach begin="1" end="5" var="i">
                                                <i class="bi ${i <= book.rating ? 'bi-star-fill' : 'bi-star'}"></i>
                                            </c:forEach>
                                        </div>
                                    </td>
                                    <td>
                                        <c:choose>
                                            <c:when test="${book.quantity > 10}">
                                                <span class="badge bg-success">${book.quantity}</span>
                                            </c:when>
                                            <c:when test="${book.quantity > 0}">
                                                <span class="badge bg-warning">${book.quantity}</span>
                                            </c:when>
                                            <c:otherwise>
                                                <span class="badge bg-danger">Out of Stock</span>
                                            </c:otherwise>
                                        </c:choose>
                                    </td>
                                    <td>
                                        <div class="d-flex gap-2">
                                            <a href="${pageContext.request.contextPath}/admin/books?action=edit&isbn=${book.isbn}" class="action-btn btn-primary">Edit</a>
                                            <a href="${pageContext.request.contextPath}/admin/books/delete?isbn=${book.isbn}" class="action-btn btn-danger" onclick="return confirm('Are you sure you want to delete this book?')">Delete</a>
                                        </div>
                                    </td>
                                </tr>
                            </c:forEach>
                        </tbody>
                    </table>
                </div>
            </div>
        </div>
    </div>
    
    <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0-alpha1/dist/js/bootstrap.bundle.min.js"></script>
</body>
</html>
