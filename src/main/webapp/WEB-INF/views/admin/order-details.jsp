<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Order Details - Admin Dashboard - BOOKverse</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0-alpha1/dist/css/bootstrap.min.css" rel="stylesheet">
    <link href="https://cdn.jsdelivr.net/npm/bootstrap-icons@1.10.0/font/bootstrap-icons.css" rel="stylesheet">
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/styles.css">
</head>
<body>
    <div class="admin-container">
        <jsp:include page="admin-sidebar.jsp" />
        
        <div class="admin-content">
            <div class="admin-header">
                <h1 class="admin-title">Order Details</h1>
                <div>
                    <span class="me-2">Welcome, ${sessionScope.user.fullName}</span>
                    <a href="${pageContext.request.contextPath}/profile" class="btn btn-sm btn-outline-primary">
                        <i class="bi bi-person"></i> Profile
                    </a>
                </div>
            </div>
            
            <div class="mb-4">
                <a href="${pageContext.request.contextPath}/admin/orders" class="text-decoration-none">
                    <i class="bi bi-arrow-left"></i> Back to Orders
                </a>
            </div>
            
            <div class="row">
                <div class="col-md-8">
                    <div class="admin-card">
                        <div class="d-flex justify-content-between align-items-center mb-4">
                            <div>
                                <h2 class="card-title h5 mb-0">Order #${order.orderId.substring(0, 8)}</h2>
                                <p class="text-muted small mb-0">Placed on ${order.orderDate}</p>
                            </div>
                            <span class="status-badge status-${order.status.toLowerCase()}">${order.status}</span>
                        </div>
                        
                        <h3 class="h6 mb-3">Items</h3>
                        <div class="table-responsive mb-4">
                            <table class="admin-table">
                                <thead>
                                    <tr>
                                        <th>Item</th>
                                        <th>Price</th>
                                        <th>Quantity</th>
                                        <th>Subtotal</th>
                                    </tr>
                                </thead>
                                <tbody>
                                    <c:forEach var="item" items="${order.items}">
                                        <tr>
                                            <td>
                                                <div>
                                                    <div class="fw-medium">${item.title}</div>
                                                    <div class="text-muted small">ISBN: ${item.isbn}</div>
                                                </div>
                                            </td>
                                            <td>$${item.price}</td>
                                            <td>${item.quantity}</td>
                                            <td>$${item.price * item.quantity}</td>
                                        </tr>
                                    </c:forEach>
                                </tbody>
                                <tfoot>
                                    <tr>
                                        <td colspan="3" class="text-end fw-bold">Total:</td>
                                        <td class="fw-bold">$${order.totalAmount}</td>
                                    </tr>
                                </tfoot>
                            </table>
                        </div>
                    </div>
                </div>
                
                <div class="col-md-4">
                    <div class="admin-card mb-4">
                        <h3 class="h6 mb-3">Customer Information</h3>
                        <p class="mb-1"><strong>Customer ID:</strong> ${order.userId}</p>
                        <p class="mb-1"><strong>Name:</strong> ${customer.fullName}</p>
                        <p class="mb-1"><strong>Email:</strong> ${customer.email}</p>
                        <p class="mb-0"><strong>Address:</strong> ${customer.address}</p>
                    </div>
                    
                    <div class="admin-card">
                        <h3 class="h6 mb-3">Update Order Status</h3>
                        <form action="${pageContext.request.contextPath}/admin/orders/update" method="post">
                            <input type="hidden" name="id" value="${order.orderId}">
                            <div class="mb-3">
                                <label for="status" class="form-label">Status</label>
                                <select class="form-select" id="status" name="status" required>
                                    <option value="Pending" ${order.status eq 'Pending' ? 'selected' : ''}>Pending</option>
                                    <option value="Shipped" ${order.status eq 'Shipped' ? 'selected' : ''}>Shipped</option>
                                    <option value="Delivered" ${order.status eq 'Delivered' ? 'selected' : ''}>Delivered</option>
                                    <option value="Cancelled" ${order.status eq 'Cancelled' ? 'selected' : ''}>Cancelled</option>
                                </select>
                            </div>
                            <button type="submit" class="btn btn-primary w-100">Update Status</button>
                        </form>
                    </div>
                </div>
            </div>
        </div>
    </div>
    
    <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0-alpha1/dist/js/bootstrap.bundle.min.js"></script>
</body>
</html>
