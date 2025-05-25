<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>

<div class="card">
    <div class="card-header d-flex justify-content-between align-items-center">
        <h2 class="card-title h5 mb-0">Order History</h2>
        <div class="d-flex gap-2">
            <div class="dropdown">
                <button class="btn btn-sm btn-outline-secondary dropdown-toggle" type="button" id="orderFilterDropdown" data-bs-toggle="dropdown" aria-expanded="false">
                    Filter
                </button>
                <ul class="dropdown-menu" aria-labelledby="orderFilterDropdown">
                    <li><a class="dropdown-item filter-status" href="#" data-status="all">All Orders</a></li>
                    <li><a class="dropdown-item filter-status" href="#" data-status="Pending">Pending</a></li>
                    <li><a class="dropdown-item filter-status" href="#" data-status="Shipped">Shipped</a></li>
                    <li><a class="dropdown-item filter-status" href="#" data-status="Delivered">Delivered</a></li>
                    <li><a class="dropdown-item filter-status" href="#" data-status="Cancelled">Cancelled</a></li>
                </ul>
            </div>
            <div class="dropdown">
                <button class="btn btn-sm btn-outline-secondary dropdown-toggle" type="button" id="orderSortDropdown" data-bs-toggle="dropdown" aria-expanded="false">
                    Sort By
                </button>
                <ul class="dropdown-menu" aria-labelledby="orderSortDropdown">
                    <li><a class="dropdown-item sort-orders" href="#" data-sort="date-desc">Date (Newest First)</a></li>
                    <li><a class="dropdown-item sort-orders" href="#" data-sort="date-asc">Date (Oldest First)</a></li>
                    <li><a class="dropdown-item sort-orders" href="#" data-sort="total-desc">Total (High to Low)</a></li>
                    <li><a class="dropdown-item sort-orders" href="#" data-sort="total-asc">Total (Low to High)</a></li>
                </ul>
            </div>
        </div>
    </div>
    <div class="card-body">
        <c:choose>
            <c:when test="${empty userOrders}">
                <div class="text-center py-5">
                    <p class="mb-3">You haven't placed any orders yet.</p>
                    <a href="${pageContext.request.contextPath}/books" class="btn btn-primary">Browse Books</a>
                </div>
            </c:when>
            <c:otherwise>
                <div class="order-list">
                    <c:forEach var="order" items="${userOrders}">
                        <div class="card mb-3 order-item" data-status="${order.status}" data-date="${order.orderDate.toEpochDay()}" data-total="${order.totalAmount}">
                            <div class="card-header bg-light d-flex justify-content-between align-items-center">
                                <div>
                                    <h3 class="h6 mb-0">Order #${order.orderId.substring(0, 8)}</h3>
                                    <small class="text-muted">Placed on ${order.orderDate}</small>
                                </div>
                                <span class="status-badge status-${order.status.toLowerCase()}">${order.status}</span>
                            </div>
                            <div class="card-body">
                                <div class="row">
                                    <div class="col-md-8">
                                        <div class="d-flex flex-wrap gap-2 mb-3">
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
                        </div>
                    </c:forEach>
                </div>
            </c:otherwise>
        </c:choose>
    </div>
</div>

<script>
    document.addEventListener('DOMContentLoaded', function() {
        // Filter orders by status
        const filterLinks = document.querySelectorAll('.filter-status');
        filterLinks.forEach(link => {
            link.addEventListener('click', function(e) {
                e.preventDefault();
                const status = this.getAttribute('data-status');
                const orderItems = document.querySelectorAll('.order-item');
                
                orderItems.forEach(item => {
                    if (status === 'all' || item.getAttribute('data-status') === status) {
                        item.style.display = '';
                    } else {
                        item.style.display = 'none';
                    }
                });
                
                // Update dropdown button text
                document.getElementById('orderFilterDropdown').textContent = this.textContent;
            });
        });
        
        // Sort orders
        const sortLinks = document.querySelectorAll('.sort-orders');
        sortLinks.forEach(link => {
            link.addEventListener('click', function(e) {
                e.preventDefault();
                const sortBy = this.getAttribute('data-sort');
                const orderList = document.querySelector('.order-list');
                const orderItems = Array.from(document.querySelectorAll('.order-item'));
                
                orderItems.sort((a, b) => {
                    if (sortBy === 'date-desc') {
                        return b.getAttribute('data-date') - a.getAttribute('data-date');
                    } else if (sortBy === 'date-asc') {
                        return a.getAttribute('data-date') - b.getAttribute('data-date');
                    } else if (sortBy === 'total-desc') {
                        return b.getAttribute('data-total') - a.getAttribute('data-total');
                    } else if (sortBy === 'total-asc') {
                        return a.getAttribute('data-total') - b.getAttribute('data-total');
                    }
                });
                
                // Reorder elements
                orderItems.forEach(item => {
                    orderList.appendChild(item);
                });
                
                // Update dropdown button text
                document.getElementById('orderSortDropdown').textContent = this.textContent;
            });
        });
    });
</script>
