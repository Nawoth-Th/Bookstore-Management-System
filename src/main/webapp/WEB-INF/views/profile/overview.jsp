<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>

<div class="card">
    <div class="card-header">
        <h2 class="card-title h5 mb-0">Account Overview</h2>
    </div>
    <div class="card-body">
        <div class="row">
            <div class="col-md-6 mb-4">
                <div class="card h-100">
                    <div class="card-body">
                        <h3 class="h6 mb-3">Personal Information</h3>
                        <p class="mb-1"><strong>Full Name:</strong> ${sessionScope.user.fullName}</p>
                        <p class="mb-1"><strong>Email:</strong> ${sessionScope.user.email}</p>
                        <p class="mb-1"><strong>Username:</strong> ${sessionScope.user.username}</p>
                        <p class="mb-0"><strong>Address:</strong> ${sessionScope.user.address}</p>
                        <div class="mt-3">
                            <a href="${pageContext.request.contextPath}/profile/settings" class="btn btn-sm btn-outline-primary">Edit Information</a>
                        </div>
                    </div>
                </div>
            </div>
            
            <div class="col-md-6 mb-4">
                <div class="card h-100">
                    <div class="card-body">
                        <h3 class="h6 mb-3">Account Summary</h3>
                        <p class="mb-1"><strong>Account Type:</strong> ${sessionScope.user.admin ? 'Administrator' : 'Customer'}</p>
                        <p class="mb-1"><strong>Orders Placed:</strong> ${orderCount}</p>
                        <p class="mb-1"><strong>Reviews Written:</strong> ${reviewCount}</p>
                        <div class="mt-3">
                            <a href="${pageContext.request.contextPath}/books" class="btn btn-sm btn-primary">Browse Books</a>
                        </div>
                    </div>
                </div>
            </div>
            
            <div class="col-md-12">
                <div class="card">
                    <div class="card-header d-flex justify-content-between align-items-center">
                        <h3 class="h6 mb-0">Recent Orders</h3>
                        <a href="${pageContext.request.contextPath}/profile/orders" class="btn btn-sm btn-link">View All</a>
                    </div>
                    <div class="card-body p-0">
                        <c:choose>
                            <c:when test="${empty recentOrders}">
                                <div class="text-center py-4">
                                    <p class="mb-0">You haven't placed any orders yet.</p>
                                </div>
                            </c:when>
                            <c:otherwise>
                                <div class="list-group list-group-flush">
                                    <c:forEach var="order" items="${recentOrders}">
                                        <a href="${pageContext.request.contextPath}/orders?action=view&id=${order.orderId}" class="list-group-item list-group-item-action">
                                            <div class="d-flex justify-content-between align-items-center">
                                                <div>
                                                    <h6 class="mb-1">Order #${order.orderId.substring(0, 8)}</h6>
                                                    <p class="text-muted small mb-0">${order.orderDate}</p>
                                                </div>
                                                <div class="text-end">
                                                    <span class="status-badge status-${order.status.toLowerCase()}">${order.status}</span>
                                                    <p class="mb-0">$${order.totalAmount}</p>
                                                </div>
                                            </div>
                                        </a>
                                    </c:forEach>
                                </div>
                            </c:otherwise>
                        </c:choose>
                    </div>
                </div>
            </div>
            
            <div class="col-md-12 mt-4">
                <div class="card">
                    <div class="card-header d-flex justify-content-between align-items-center">
                        <h3 class="h6 mb-0">Recent Reviews</h3>
                        <a href="${pageContext.request.contextPath}/profile/reviews" class="btn btn-sm btn-link">View All</a>
                    </div>
                    <div class="card-body p-0">
                        <c:choose>
                            <c:when test="${empty recentReviews}">
                                <div class="text-center py-4">
                                    <p class="mb-0">You haven't written any reviews yet.</p>
                                </div>
                            </c:when>
                            <c:otherwise>
                                <div class="list-group list-group-flush">
                                    <c:forEach var="review" items="${recentReviews}">
                                        <a href="${pageContext.request.contextPath}/books?action=view&isbn=${review.isbn}" class="list-group-item list-group-item-action">
                                            <div class="d-flex justify-content-between align-items-center">
                                                <div>
                                                    <h6 class="mb-1">${review.bookTitle}</h6>
                                                    <div class="rating-stars">
                                                        <c:forEach begin="1" end="5" var="i">
                                                            <i class="bi ${i <= review.rating ? 'bi-star-fill' : 'bi-star'}"></i>
                                                        </c:forEach>
                                                    </div>
                                                </div>
                                                <div class="text-end">
                                                    <p class="text-muted small mb-0">${review.reviewDate}</p>
                                                </div>
                                            </div>
                                        </a>
                                    </c:forEach>
                                </div>
                            </c:otherwise>
                        </c:choose>
                    </div>
                </div>
            </div>
        </div>
    </div>
</div>
