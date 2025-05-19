<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>My Orders - BOOKverse</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0-alpha1/dist/css/bootstrap.min.css" rel="stylesheet">
    <link href="https://cdn.jsdelivr.net/npm/bootstrap-icons@1.10.0/font/bootstrap-icons.css" rel="stylesheet">
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/styles.css">
</head>
<body>
    <jsp:include page="common/header.jsp" />
    
    <div class="container py-5">
        <h1 class="mb-4">My Orders</h1>
        
        <c:choose>
            <c:when test="${empty orders}">
                <div class="text-center py-5">
                    <p>You haven't placed any orders yet.</p>
                    <a href="${pageContext.request.contextPath}/books" class="btn btn-primary mt-3">Browse Books</a>
                </div>
            </c:when>
            <c:otherwise>
                <div class="row">
                    <div class="col-md-3 mb-4">
                        <div class="card">
                            <div class="card-header bg-white">
                                <h2 class="h5 mb-0">Filter Orders</h2>
                            </div>
                            <div class="card-body">
                                <div class="mb-3">
                                    <label class="form-label">Order Status</label>
                                    <div class="form-check">
                                        <input class="form-check-input filter-status" type="checkbox" value="all" id="statusAll" checked>
                                        <label class="form-check-label" for="statusAll">
                                            All
                                        </label>
                                    </div>
                                    <div class="form-check">
                                        <input class="form-check-input filter-status" type="checkbox" value="Pending" id="statusPending">
                                        <label class="form-check-label" for="statusPending">
                                            Pending
                                        </label>
                                    </div>
                                    <div class="form-check">
                                        <input class="form-check-input filter-status" type="checkbox" value="Shipped" id="statusShipped">
                                        <label class="form-check-label" for="statusShipped">
                                            Shipped
                                        </label>
                                    </div>
                                    <div class="form-check">
                                        <input class="form-check-input filter-status" type="checkbox" value="Delivered" id="statusDelivered">
                                        <label class="form-check-label" for="statusDelivered">
                                            Delivered
                                        </label>
                                    </div>
                                    <div class="form-check">
                                        <input class="form-check-input filter-status" type="checkbox" value="Cancelled" id="statusCancelled">
                                        <label class="form-check-label" for="statusCancelled">
                                            Cancelled
                                        </label>
                                    </div>
                                </div>
                            </div>
                        </div>
                    </div>
                    
                    <div class="col-md-9">
                        <div class="card">
                            <div class="card-header bg-white">
                                <h2 class="h5 mb-0">Order History</h2>
                            </div>
                            <div class="card-body p-0">
                                <div class="list-group list-group-flush">
                                    <c:forEach var="order" items="${orders}">
                                        <div class="list-group-item order-item" data-status="${order.status}">
                                            <div class="d-flex justify-content-between align-items-center mb-2">
                                                <div>
                                                    <h3 class="h6 mb-0">Order #${order.orderId.substring(0, 8)}</h3>
                                                    <p class="text-muted small mb-0">Placed on ${order.orderDate}</p>
                                                </div>
                                                <span class="status-badge status-${order.status.toLowerCase()}">${order.status}</span>
                                            </div>
                                            
                                            <div class="row mt-3">
                                                <div class="col-md-8">
                                                    <div class="d-flex flex-wrap gap-2">
                                                        <c:forEach var="item" items="${order.items}" varStatus="status">
                                                            <c:if test="${status.index < 3}">
                                                                <div class="border rounded p-2 text-center" style="width: 80px;">
                                                                    <div class="small fw-medium text-truncate" style="max-width: 70px;">${item.title}</div>
                                                                    <div class="small text-muted">x${item.quantity}</div>
                                                                </div>
                                                            </c:if>
                                                        </c:forEach>
                                                        <c:if test="${order.items.size() > 3}">
                                                            <div class="border rounded p-2 d-flex align-items-center justify-content-center" style="width: 80px;">
                                                                <div class="small text-muted">+${order.items.size() - 3} more</div>
                                                            </div>
                                                        </c:if>
                                                    </div>
                                                </div>
                                                <div class="col-md-4 d-flex flex-column align-items-end justify-content-center">
                                                    <div class="fw-medium mb-2">$${order.totalAmount}</div>
                                                    <a href="${pageContext.request.contextPath}/orders?action=view&id=${order.orderId}" class="btn btn-sm btn-outline-primary">View Details</a>
                                                </div>
                                            </div>
                                        </div>
                                    </c:forEach>
                                </div>
                            </div>
                        </div>
                    </div>
                </div>
            </c:otherwise>
        </c:choose>
    </div>
    
    <jsp:include page="common/footer.jsp" />
    
    <script>
        document.addEventListener('DOMContentLoaded', function() {
            const statusAll = document.getElementById('statusAll');
            const statusFilters = document.querySelectorAll('.filter-status:not(#statusAll)');
            const orderItems = document.querySelectorAll('.order-item');
            
            // Handle "All" checkbox
            statusAll.addEventListener('change', function() {
                if (this.checked) {
                    statusFilters.forEach(filter => {
                        filter.checked = false;
                    });
                    
                    orderItems.forEach(item => {
                        item.style.display = '';
                    });
                } else {
                    // If "All" is unchecked and no other filter is checked, check "All" again
                    const anyChecked = Array.from(statusFilters).some(filter => filter.checked);
                    if (!anyChecked) {
                        this.checked = true;
                    }
                }
            });
            
            // Handle individual status filters
            statusFilters.forEach(filter => {
                filter.addEventListener('change', function() {
                    const checkedFilters = Array.from(statusFilters).filter(f => f.checked);
                    
                    if (checkedFilters.length > 0) {
                        statusAll.checked = false;
                        
                        orderItems.forEach(item => {
                            const itemStatus = item.getAttribute('data-status');
                            const shouldShow = checkedFilters.some(f => f.value === itemStatus);
                            
                            item.style.display = shouldShow ? '' : 'none';
                        });
                    } else {
                        statusAll.checked = true;
                        
                        orderItems.forEach(item => {
                            item.style.display = '';
                        });
                    }
                });
            });
        });
    </script>
</body>
</html>
