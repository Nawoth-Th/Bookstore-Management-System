<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Order Details - BOOKverse</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0-alpha1/dist/css/bootstrap.min.css" rel="stylesheet">
    <link href="https://cdn.jsdelivr.net/npm/bootstrap-icons@1.10.0/font/bootstrap-icons.css" rel="stylesheet">
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/styles.css">
</head>
<body>
    <jsp:include page="common/header.jsp" />
    
    <div class="container py-5">
        <div class="mb-4">
            <a href="${pageContext.request.contextPath}/orders" class="text-decoration-none">
                <i class="bi bi-arrow-left"></i> Back to My Orders
            </a>
        </div>
        
        <div class="card mb-4">
            <div class="card-header bg-white">
                <div class="d-flex justify-content-between align-items-center">
                    <div>
                        <h1 class="h4 mb-0">Order #${order.orderId.substring(0, 8)}</h1>
                        <p class="text-muted mb-0">Placed on ${order.orderDate}</p>
                    </div>
                    <span class="status-badge status-${order.status.toLowerCase()}">${order.status}</span>
                </div>
            </div>
            <div class="card-body">
                <h2 class="h5 mb-3">Items</h2>
                <div class="table-responsive mb-4">
                    <table class="table">
                        <thead>
                            <tr>
                                <th>Item</th>
                                <th>Price</th>
                                <th>Quantity</th>
                                <th class="text-end">Subtotal</th>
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
                                    <td class="text-end">$${item.price * item.quantity}</td>
                                </tr>
                            </c:forEach>
                        </tbody>
                        <tfoot>
                            <tr>
                                <td colspan="3" class="text-end fw-bold">Total:</td>
                                <td class="text-end fw-bold">$${order.totalAmount}</td>
                            </tr>
                        </tfoot>
                    </table>
                </div>
                
                <div class="row">
                    <div class="col-md-6">
                        <h2 class="h5 mb-3">Shipping Address</h2>
                        <p class="mb-0">${sessionScope.user.fullName}</p>
                        <p class="mb-0">${sessionScope.user.address}</p>
                    </div>
                    <div class="col-md-6">
                        <h2 class="h5 mb-3">Order Status</h2>
                        <div class="d-flex align-items-center mb-2">
                            <div class="me-2">
                                <span class="status-badge status-${order.status.toLowerCase()}">${order.status}</span>
                            </div>
                            <div>
                                <c:choose>
                                    <c:when test="${order.status eq 'Pending'}">
                                        Your order has been received and is being processed.
                                    </c:when>
                                    <c:when test="${order.status eq 'Shipped'}">
                                        Your order has been shipped and is on its way to you.
                                    </c:when>
                                    <c:when test="${order.status eq 'Delivered'}">
                                        Your order has been delivered. Enjoy your books!
                                    </c:when>
                                    <c:when test="${order.status eq 'Cancelled'}">
                                        Your order has been cancelled.
                                    </c:when>
                                </c:choose>
                            </div>
                        </div>
                    </div>
                </div>
            </div>
        </div>
        
        <div class="text-center">
            <a href="${pageContext.request.contextPath}/books" class="btn btn-primary">Continue Shopping</a>
        </div>
    </div>
    
    <jsp:include page="common/footer.jsp" />
</body>
</html>
