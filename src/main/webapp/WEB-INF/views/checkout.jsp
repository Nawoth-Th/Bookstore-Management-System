<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Checkout - BOOKverse</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0-alpha1/dist/css/bootstrap.min.css" rel="stylesheet">
    <link href="https://cdn.jsdelivr.net/npm/bootstrap-icons@1.10.0/font/bootstrap-icons.css" rel="stylesheet">
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/styles.css">
</head>
<body>
    <jsp:include page="common/header.jsp" />
    
    <div class="container py-5">
        <h1 class="mb-4">Checkout</h1>
        
        <c:if test="${not empty error}">
            <div class="alert alert-danger alert-dismissible fade show" role="alert">
                ${error}
                <button type="button" class="btn-close" data-bs-dismiss="alert" aria-label="Close"></button>
            </div>
        </c:if>
        
        <c:choose>
            <c:when test="${empty sessionScope.cart or sessionScope.cart.isEmpty()}">
                <div class="text-center py-5">
                    <i class="bi bi-cart3" style="font-size: 4rem; color: var(--light-gray);"></i>
                    <h2 class="mt-3">Your cart is empty</h2>
                    <p class="text-muted mb-4">You need to add items to your cart before checkout.</p>
                    <a href="${pageContext.request.contextPath}/books" class="btn btn-primary">Browse Books</a>
                </div>
            </c:when>
            <c:otherwise>
                <div class="row">
                    <div class="col-lg-8">
                        <div class="card mb-4">
                            <div class="card-header bg-white">
                                <h2 class="h5 mb-0">Shipping Information</h2>
                            </div>
                            <div class="card-body">
                                <form action="${pageContext.request.contextPath}/orders?action=place" method="post" id="checkoutForm">
                                    <div class="row g-3">
                                        <div class="col-md-6">
                                            <label for="fullName" class="form-label">Full Name</label>
                                            <input type="text" class="form-control" id="fullName" name="fullName" value="${sessionScope.user.fullName}" required>
                                        </div>
                                        <div class="col-md-6">
                                            <label for="email" class="form-label">Email</label>
                                            <input type="email" class="form-control" id="email" name="email" value="${sessionScope.user.email}" required>
                                        </div>
                                        <div class="col-12">
                                            <label for="address" class="form-label">Shipping Address</label>
                                            <textarea class="form-control" id="address" name="address" rows="3" required>${sessionScope.user.address}</textarea>
                                        </div>
                                        <div class="col-md-6">
                                            <label for="phone" class="form-label">Phone Number</label>
                                            <input type="tel" class="form-control" id="phone" name="phone" required>
                                        </div>
                                    </div>
                                </form>
                            </div>
                        </div>
                        
                        <div class="card mb-4">
                            <div class="card-header bg-white">
                                <h2 class="h5 mb-0">Payment Method</h2>
                            </div>
                            <div class="card-body">
                                <div class="form-check mb-3">
                                    <input class="form-check-input" type="radio" name="paymentMethod" id="creditCard" checked>
                                    <label class="form-check-label" for="creditCard">
                                        Credit Card
                                    </label>
                                </div>
                                <div class="form-check mb-3">
                                    <input class="form-check-input" type="radio" name="paymentMethod" id="paypal">
                                    <label class="form-check-label" for="paypal">
                                        PayPal
                                    </label>
                                </div>
                                <div class="form-check">
                                    <input class="form-check-input" type="radio" name="paymentMethod" id="cashOnDelivery">
                                    <label class="form-check-label" for="cashOnDelivery">
                                        Cash on Delivery
                                    </label>
                                </div>
                                
                                <div class="mt-4">
                                    <p class="text-muted small">
                                        <i class="bi bi-info-circle me-2"></i>
                                        This is a demo application. No actual payment will be processed.
                                    </p>
                                </div>
                            </div>
                        </div>
                    </div>
                    
                    <div class="col-lg-4">
                        <div class="card">
                            <div class="card-header bg-white">
                                <h2 class="h5 mb-0">Order Summary</h2>
                            </div>
                            <div class="card-body">
                                <div class="mb-4">
                                    <h6 class="mb-3">Items (${sessionScope.cart.getItemCount()})</h6>
                                    <c:forEach var="item" items="${sessionScope.cart.getItems()}">
                                        <div class="d-flex justify-content-between mb-2">
                                            <span>${item.title} × ${item.quantity}</span>
                                            <span>$${item.price * item.quantity}</span>
                                        </div>
                                    </c:forEach>
                                </div>
                                
                                <hr>
                                
                                <div class="d-flex justify-content-between mb-2">
                                    <span>Subtotal</span>
                                    <span>$${sessionScope.cart.getTotalPrice()}</span>
                                </div>
                                <div class="d-flex justify-content-between mb-2">
                                    <span>Shipping</span>
                                    <span>$5.00</span>
                                </div>
                                <div class="d-flex justify-content-between mb-2">
                                    <span>Tax</span>
                                    <span>$${sessionScope.cart.getTotalPrice() * 0.1}</span>
                                </div>
                                
                                <hr>
                                
                                <div class="d-flex justify-content-between mb-4">
                                    <strong>Total</strong>
                                    <strong>$${sessionScope.cart.getTotalPrice() + 5.00 + (sessionScope.cart.getTotalPrice() * 0.1)}</strong>
                                </div>
                                
                                <button type="submit" form="checkoutForm" class="btn btn-primary w-100">
                                    Place Order
                                </button>
                                
                                <div class="mt-3">
                                    <a href="${pageContext.request.contextPath}/cart" class="btn btn-outline-secondary w-100">
                                        <i class="bi bi-arrow-left me-2"></i>Back to Cart
                                    </a>
                                </div>
                            </div>
                        </div>
                    </div>
                </div>
            </c:otherwise>
        </c:choose>
    </div>
    
    <jsp:include page="common/footer.jsp" />
    
    <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0-alpha1/dist/js/bootstrap.bundle.min.js"></script>
</body>
</html>
