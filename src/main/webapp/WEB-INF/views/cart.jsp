<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Shopping Cart - BOOKverse</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0-alpha1/dist/css/bootstrap.min.css" rel="stylesheet">
    <link href="https://cdn.jsdelivr.net/npm/bootstrap-icons@1.10.0/font/bootstrap-icons.css" rel="stylesheet">
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/styles.css">
</head>
<body>
    <jsp:include page="common/header.jsp" />
    
    <div class="container py-5">
        <h1 class="mb-4">Your Shopping Cart</h1>
        
        <c:if test="${not empty sessionScope.message}">
            <div class="alert alert-success alert-dismissible fade show" role="alert">
                ${sessionScope.message}
                <button type="button" class="btn-close" data-bs-dismiss="alert" aria-label="Close"></button>
            </div>
            <c:remove var="message" scope="session" />
        </c:if>
        
        <c:choose>
            <c:when test="${empty sessionScope.cart or sessionScope.cart.isEmpty()}">
                <div class="text-center py-5">
                    <i class="bi bi-cart3" style="font-size: 4rem; color: var(--light-gray);"></i>
                    <h2 class="mt-3">Your cart is empty</h2>
                    <p class="text-muted mb-4">Looks like you haven't added any books to your cart yet.</p>
                    <a href="${pageContext.request.contextPath}/books" class="btn btn-primary">Browse Books</a>
                </div>
            </c:when>
            <c:otherwise>
                <div class="row">
                    <div class="col-lg-8">
                        <div class="card mb-4">
                            <div class="card-header bg-white">
                                <h2 class="h5 mb-0">Cart Items (${sessionScope.cart.getItemCount()})</h2>
                            </div>
                            <div class="card-body p-0">
                                <div class="table-responsive">
                                    <table class="table table-borderless mb-0">
                                        <thead class="text-muted">
                                            <tr>
                                                <th scope="col">Book</th>
                                                <th scope="col">Price</th>
                                                <th scope="col">Quantity</th>
                                                <th scope="col">Subtotal</th>
                                                <th scope="col"></th>
                                            </tr>
                                        </thead>
                                        <tbody>
                                            <c:forEach var="item" items="${sessionScope.cart.getItems()}">
                                                <tr>
                                                    <td>
                                                        <div class="d-flex align-items-center">
                                                            <div class="flex-shrink-0">
                                                                <img src="${pageContext.request.contextPath}${item.coverImage}" alt="${item.title}" class="img-fluid" style="width: 60px; height: 90px; object-fit: cover;">
                                                            </div>
                                                            <div class="ms-3">
                                                                <h6 class="mb-1">${item.title}</h6>
                                                                <p class="text-muted small mb-0">by ${item.author}</p>
                                                            </div>
                                                        </div>
                                                    </td>
                                                    <td>$${item.price}</td>
                                                    <td>
                                                        <div class="d-flex align-items-center">
                                                            <form action="${pageContext.request.contextPath}/cart" method="get" class="d-flex align-items-center">
                                                                <input type="hidden" name="action" value="update">
                                                                <input type="hidden" name="isbn" value="${item.isbn}">
                                                                <button type="submit" name="quantity" value="${item.quantity - 1}" class="btn btn-sm btn-outline-secondary" ${item.quantity <= 1 ? 'disabled' : ''}>-</button>
                                                                <span class="mx-2">${item.quantity}</span>
                                                                <button type="submit" name="quantity" value="${item.quantity + 1}" class="btn btn-sm btn-outline-secondary">+</button>
                                                            </form>
                                                        </div>
                                                    </td>
                                                    <td>$${item.price * item.quantity}</td>
                                                    <td>
                                                        <a href="${pageContext.request.contextPath}/cart?action=remove&isbn=${item.isbn}" class="text-danger" onclick="return confirm('Are you sure you want to remove this item?')">
                                                            <i class="bi bi-trash"></i>
                                                        </a>
                                                    </td>
                                                </tr>
                                            </c:forEach>
                                        </tbody>
                                    </table>
                                </div>
                            </div>
                            <div class="card-footer bg-white d-flex justify-content-between">
                                <a href="${pageContext.request.contextPath}/books" class="btn btn-outline-primary">
                                    <i class="bi bi-arrow-left me-2"></i>Continue Shopping
                                </a>
                                <a href="${pageContext.request.contextPath}/cart?action=clear" class="btn btn-outline-danger" onclick="return confirm('Are you sure you want to clear your cart?')">
                                    <i class="bi bi-trash me-2"></i>Clear Cart
                                </a>
                            </div>
                        </div>
                    </div>
                    <div class="col-lg-4">
                        <div class="card">
                            <div class="card-header bg-white">
                                <h2 class="h5 mb-0">Order Summary</h2>
                            </div>
                            <div class="card-body">
                                <div class="d-flex justify-content-between mb-3">
                                    <span>Subtotal</span>
                                    <span>$${sessionScope.cart.getTotalPrice()}</span>
                                </div>
                                <div class="d-flex justify-content-between mb-3">
                                    <span>Shipping</span>
                                    <span>$5.00</span>
                                </div>
                                <hr>
                                <div class="d-flex justify-content-between mb-4">
                                    <strong>Total</strong>
                                    <strong>$${sessionScope.cart.getTotalPrice() + 5.00}</strong>
                                </div>
                                <a href="${pageContext.request.contextPath}/orders?action=checkout" class="btn btn-primary w-100">
                                    Proceed to Checkout
                                </a>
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
