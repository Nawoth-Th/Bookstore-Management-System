<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Admin Dashboard - BOOKverse</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0-alpha1/dist/css/bootstrap.min.css" rel="stylesheet">
    <link href="https://cdn.jsdelivr.net/npm/bootstrap-icons@1.10.0/font/bootstrap-icons.css" rel="stylesheet">
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/styles.css">
</head>
<body>
    <div class="admin-container">
        <div class="admin-sidebar">
            <div class="admin-sidebar-title">BOOKverse Admin</div>
            <ul class="admin-menu">
                <li class="admin-menu-item active">
                    <a href="${pageContext.request.contextPath}/admin/dashboard" class="admin-menu-link">
                        <i class="bi bi-speedometer2 admin-menu-icon"></i> Dashboard
                    </a>
                </li>
                <li class="admin-menu-item">
                    <a href="${pageContext.request.contextPath}/admin/books" class="admin-menu-link">
                        <i class="bi bi-book admin-menu-icon"></i> Books
                    </a>
                </li>
                <li class="admin-menu-item">
                    <a href="${pageContext.request.contextPath}/admin/orders" class="admin-menu-link">
                        <i class="bi bi-box admin-menu-icon"></i> Orders
                    </a>
                </li>
                <li class="admin-menu-item">
                    <a href="${pageContext.request.contextPath}/admin/users" class="admin-menu-link">
                        <i class="bi bi-people admin-menu-icon"></i> Users
                    </a>
                </li>
                <li class="admin-menu-item">
                    <a href="${pageContext.request.contextPath}/books" class="admin-menu-link">
                        <i class="bi bi-arrow-left admin-menu-icon"></i> Back to Store
                    </a>
                </li>
                <li class="admin-menu-item">
                    <a href="${pageContext.request.contextPath}/logout" class="admin-menu-link">
                        <i class="bi bi-box-arrow-right admin-menu-icon"></i> Logout
                    </a>
                </li>
            </ul>
        </div>
        
        <div class="admin-content">
            <div class="admin-header">
                <h1 class="admin-title">Dashboard</h1>
                <div>
                    <span class="me-2">Welcome, ${sessionScope.user.fullName}</span>
                    <a href="${pageContext.request.contextPath}/profile" class="btn btn-sm btn-outline-primary">
                        <i class="bi bi-person"></i> Profile
                    </a>
                </div>
            </div>
            
            <div class="stats-grid">
                <div class="stat-card">
                    <div class="stat-title">Total Books</div>
                    <div class="stat-value">${totalBooks}</div>
                </div>
                <div class="stat-card">
                    <div class="stat-title">Unique Titles</div>
                    <div class="stat-value">${uniqueBooks}</div>
                </div>
                <div class="stat-card">
                    <div class="stat-title">Total Users</div>
                    <div class="stat-value">${totalUsers}</div>
                </div>
                <div class="stat-card">
                    <div class="stat-title">Total Orders</div>
                    <div class="stat-value">${totalOrders}</div>
                </div>
            </div>
            
            <div class="row">
                <div class="col-md-6">
                    <div class="admin-card">
                        <div class="admin-card-title">New Orders</div>
                        <c:choose>
                            <c:when test="${empty newOrders}">
                                <p>No new orders.</p>
                            </c:when>
                            <c:otherwise>
                                <div class="table-responsive">
                                    <table class="admin-table">
                                        <thead>
                                            <tr>
                                                <th>Order ID</th>
                                                <th>Customer</th>
                                                <th>Total</th>
                                                <th>Date</th>
                                                <th>Actions</th>
                                            </tr>
                                        </thead>
                                        <tbody>
                                            <c:forEach var="order" items="${newOrders}">
                                                <tr>
                                                    <td>${order.orderId.substring(0, 8)}</td>
                                                    <td>${order.userId}</td>
                                                    <td>$${order.totalAmount}</td>
                                                    <td>${order.orderDate}</td>
                                                    <td>
                                                        <a href="${pageContext.request.contextPath}/admin/orders?action=view&id=${order.orderId}" class="action-btn btn-primary">View</a>
                                                    </td>
                                                </tr>
                                            </c:forEach>
                                        </tbody>
                                    </table>
                                </div>
                            </c:otherwise>
                        </c:choose>
                    </div>
                </div>
                
                <div class="col-md-6">
                    <div class="admin-card">
                        <div class="admin-card-title">Top Selling Books</div>
                        <c:choose>
                            <c:when test="${empty topBooks}">
                                <p>No sales data available.</p>
                            </c:when>
                            <c:otherwise>
                                <div class="table-responsive">
                                    <table class="admin-table">
                                        <thead>
                                            <tr>
                                                <th>Title</th>
                                                <th>Author</th>
                                                <th>Price</th>
                                                <th>Stock</th>
                                            </tr>
                                        </thead>
                                        <tbody>
                                            <c:forEach var="book" items="${topBooks}">
                                                <tr>
                                                    <td>${book.title}</td>
                                                    <td>${book.author}</td>
                                                    <td>$${book.price}</td>
                                                    <td>${book.quantity}</td>
                                                </tr>
                                            </c:forEach>
                                        </tbody>
                                    </table>
                                </div>
                            </c:otherwise>
                        </c:choose>
                    </div>
                </div>
            </div>
            
            <div class="row mt-4">
                <div class="col-md-6">
                    <div class="admin-card">
                        <div class="admin-card-title">Recent Users</div>
                        <c:choose>
                            <c:when test="${empty recentUsers}">
                                <p>No users registered yet.</p>
                            </c:when>
                            <c:otherwise>
                                <div class="table-responsive">
                                    <table class="admin-table">
                                        <thead>
                                            <tr>
                                                <th>Username</th>
                                                <th>Full Name</th>
                                                <th>Email</th>
                                                <th>Role</th>
                                            </tr>
                                        </thead>
                                        <tbody>
                                            <c:forEach var="user" items="${recentUsers}">
                                                <tr>
                                                    <td>${user.username}</td>
                                                    <td>${user.fullName}</td>
                                                    <td>${user.email}</td>
                                                    <td>${user.admin ? 'Admin' : 'Customer'}</td>
                                                </tr>
                                            </c:forEach>
                                        </tbody>
                                    </table>
                                </div>
                            </c:otherwise>
                        </c:choose>
                    </div>
                </div>
                
                <div class="col-md-6">
                    <div class="admin-card">
                        <div class="admin-card-title">Quick Actions</div>
                        <div class="d-grid gap-2">
                            <a href="${pageContext.request.contextPath}/admin/books?action=new" class="btn btn-primary">
                                <i class="bi bi-plus-circle"></i> Add New Book
                            </a>
                            <a href="${pageContext.request.contextPath}/admin/orders" class="btn btn-outline-primary">
                                <i class="bi bi-box"></i> Manage Orders
                            </a>
                            <a href="${pageContext.request.contextPath}/admin/users" class="btn btn-outline-primary">
                                <i class="bi bi-people"></i> Manage Users
                            </a>
                        </div>
                    </div>
                </div>
            </div>
        </div>
    </div>
    
    <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0-alpha1/dist/js/bootstrap.bundle.min.js"></script>
</body>
</html>
