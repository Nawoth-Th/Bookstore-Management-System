<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>User Details - Admin Dashboard - BOOKverse</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0-alpha1/dist/css/bootstrap.min.css" rel="stylesheet">
    <link href="https://cdn.jsdelivr.net/npm/bootstrap-icons@1.10.0/font/bootstrap-icons.css" rel="stylesheet">
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/styles.css">
</head>
<body>
    <div class="admin-container">
        <jsp:include page="admin-sidebar.jsp" />
        
        <div class="admin-content">
            <div class="admin-header">
                <h1 class="admin-title">User Details</h1>
                <div>
                    <span class="me-2">Welcome, ${sessionScope.user.fullName}</span>
                    <a href="${pageContext.request.contextPath}/profile" class="btn btn-sm btn-outline-primary">
                        <i class="bi bi-person"></i> Profile
                    </a>
                </div>
            </div>
            
            <div class="mb-4">
                <a href="${pageContext.request.contextPath}/admin/users" class="text-decoration-none">
                    <i class="bi bi-arrow-left"></i> Back to Users
                </a>
            </div>
            
            <div class="row">
                <div class="col-md-4">
                    <div class="admin-card mb-4">
                        <div class="text-center mb-4">
                            <div class="d-inline-block rounded-circle bg-light p-3 mb-3">
                                <i class="bi bi-person-circle" style="font-size: 5rem;"></i>
                            </div>
                            <h2 class="h5 mb-0">${viewUser.fullName}</h2>
                            <p class="text-muted">${viewUser.email}</p>
                            <div class="mt-2">
                                <c:choose>
                                    <c:when test="${viewUser.admin}">
                                        <span class="badge bg-primary">Admin</span>
                                    </c:when>
                                    <c:otherwise>
                                        <span class="badge bg-secondary">Customer</span>
                                    </c:otherwise>
                                </c:choose>
                            </div>
                        </div>
                        
                        <div class="border-top pt-3">
                            <p class="mb-1"><strong>User ID:</strong> ${viewUser.userId}</p>
                            <p class="mb-1"><strong>Username:</strong> ${viewUser.username}</p>
                            <p class="mb-0"><strong>Address:</strong> ${viewUser.address}</p>
                        </div>
                    </div>
                    
                    <div class="admin-card">
                        <h3 class="h6 mb-3">Actions</h3>
                        <form action="${pageContext.request.contextPath}/admin/users/toggle-admin" method="post" class="mb-2">
                            <input type="hidden" name="userId" value="${viewUser.userId}">
                            <input type="hidden" name="isAdmin" value="${!viewUser.admin}">
                            <button type="submit" class="btn ${viewUser.admin ? 'btn-warning' : 'btn-success'} w-100" 
                                    ${viewUser.userId eq sessionScope.user.userId ? 'disabled' : ''}>
                                ${viewUser.admin ? 'Remove Admin Privileges' : 'Grant Admin Privileges'}
                            </button>
                        </form>
                        <a href="${pageContext.request.contextPath}/admin/users?action=reset-password&id=${viewUser.userId}" 
                           class="btn btn-outline-secondary w-100">Reset Password</a>
                    </div>
                </div>
                
                <div class="col-md-8">
                    <div class="admin-card mb-4">
                        <h3 class="h6 mb-3">Order History</h3>
                        <c:choose>
                            <c:when test="${empty userOrders}">
                                <p class="text-muted">This user has not placed any orders yet.</p>
                            </c:when>
                            <c:otherwise>
                                <div class="table-responsive">
                                    <table class="admin-table">
                                        <thead>
                                            <tr>
                                                <th>Order ID</th>
                                                <th>Date</th>
                                                <th>Total</th>
                                                <th>Status</th>
                                                <th>Actions</th>
                                            </tr>
                                        </thead>
                                        <tbody>
                                            <c:forEach var="order" items="${userOrders}">
                                                <tr>
                                                    <td>${order.orderId.substring(0, 8)}</td>
                                                    <td>${order.orderDate}</td>
                                                    <td>$${order.totalAmount}</td>
                                                    <td>
                                                        <span class="status-badge status-${order.status.toLowerCase()}">${order.status}</span>
                                                    </td>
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
            </div>
        </div>
    </div>
    
    <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0-alpha1/dist/js/bootstrap.bundle.min.js"></script>
</body>
</html>
