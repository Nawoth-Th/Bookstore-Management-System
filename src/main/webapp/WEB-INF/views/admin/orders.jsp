<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Manage Orders - Admin Dashboard - BOOKverse</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0-alpha1/dist/css/bootstrap.min.css" rel="stylesheet">
    <link href="https://cdn.jsdelivr.net/npm/bootstrap-icons@1.10.0/font/bootstrap-icons.css" rel="stylesheet">
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/styles.css">
</head>
<body>
    <div class="admin-container">
        <jsp:include page="admin-sidebar.jsp" />
        
        <div class="admin-content">
            <div class="admin-header">
                <h1 class="admin-title">Manage Orders</h1>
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
                        <h2 class="card-title h5 mb-0">All Orders</h2>
                        <p class="text-muted small mb-0">View and manage customer orders</p>
                    </div>
                    <div>
                        <select class="form-select" id="orderFilter">
                            <option value="all">All Orders</option>
                            <option value="Pending">Pending</option>
                            <option value="Shipped">Shipped</option>
                            <option value="Delivered">Delivered</option>
                            <option value="Cancelled">Cancelled</option>
                        </select>
                    </div>
                </div>
                
                <div class="table-responsive">
                    <table class="admin-table">
                        <thead>
                            <tr>
                                <th>Order ID</th>
                                <th>Customer</th>
                                <th>Date</th>
                                <th>Total</th>
                                <th>Status</th>
                                <th>Actions</th>
                            </tr>
                        </thead>
                        <tbody>
                            <c:forEach var="order" items="${orders}">
                                <tr class="order-row" data-status="${order.status}">
                                    <td>${order.orderId.substring(0, 8)}</td>
                                    <td>${order.userId}</td>
                                    <td>${order.orderDate}</td>
                                    <td>$${order.totalAmount}</td>
                                    <td>
                                        <span class="status-badge status-${order.status.toLowerCase()}">${order.status}</span>
                                    </td>
                                    <td>
                                        <div class="d-flex gap-2">
                                            <a href="${pageContext.request.contextPath}/admin/orders?action=view&id=${order.orderId}" class="action-btn btn-primary">View</a>
                                            <button type="button" class="action-btn btn-secondary" data-bs-toggle="modal" data-bs-target="#updateStatusModal${order.orderId.substring(0, 8)}">
                                                Update Status
                                            </button>
                                            <button class="btn btn-sm btn-danger" 
                                                    onclick="confirmDelete('${order.orderId}')">
                                                <i class="bi bi-trash"></i> Delete
                                            </button>
                                            
                                            <!-- Status Update Modal -->
                                            <div class="modal fade" id="updateStatusModal${order.orderId.substring(0, 8)}" tabindex="-1" aria-labelledby="updateStatusModalLabel" aria-hidden="true">
                                                <div class="modal-dialog">
                                                    <div class="modal-content">
                                                        <div class="modal-header">
                                                            <h5 class="modal-title" id="updateStatusModalLabel">Update Order Status</h5>
                                                            <button type="button" class="btn-close" data-bs-dismiss="modal" aria-label="Close"></button>
                                                        </div>
                                                        <form action="${pageContext.request.contextPath}/admin/orders/update" method="post">
                                                            <div class="modal-body">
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
                                                            </div>
                                                            <div class="modal-footer">
                                                                <button type="button" class="btn btn-secondary" data-bs-dismiss="modal">Close</button>
                                                                <button type="submit" class="btn btn-primary">Update Status</button>
                                                            </div>
                                                        </form>
                                                    </div>
                                                </div>
                                            </div>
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
    
    <!-- Delete Confirmation Modal -->
    <div class="modal fade" id="deleteModal" tabindex="-1" aria-hidden="true">
        <div class="modal-dialog">
            <div class="modal-content">
                <div class="modal-header">
                    <h5 class="modal-title">Confirm Delete</h5>
                    <button type="button" class="btn-close" data-bs-dismiss="modal" aria-label="Close"></button>
                </div>
                <div class="modal-body">
                    Are you sure you want to delete this order? This action cannot be undone.
                </div>
                <div class="modal-footer">
                    <button type="button" class="btn btn-secondary" data-bs-dismiss="modal">Cancel</button>
                    <form id="deleteForm" action="${pageContext.request.contextPath}/admin/orders/delete" method="post">
                        <input type="hidden" id="deleteOrderId" name="orderId" value="">
                        <button type="submit" class="btn btn-danger">Delete</button>
                    </form>
                </div>
            </div>
        </div>
    </div>

    <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0-alpha1/dist/js/bootstrap.bundle.min.js"></script>
    <script>
        document.addEventListener('DOMContentLoaded', function() {
            const orderFilter = document.getElementById('orderFilter');
            const orderRows = document.querySelectorAll('.order-row');
            
            orderFilter.addEventListener('change', function() {
                const selectedStatus = this.value;
                
                orderRows.forEach(row => {
                    const rowStatus = row.getAttribute('data-status');
                    
                    if (selectedStatus === 'all' || selectedStatus === rowStatus) {
                        row.style.display = '';
                    } else {
                        row.style.display = 'none';
                    }
                });
            });
        });

        function confirmDelete(orderId) {
            document.getElementById('deleteOrderId').value = orderId;
            new bootstrap.Modal(document.getElementById('deleteModal')).show();
        }
    </script>
</body>
</html>
