<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>My Profile - BOOKverse</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0-alpha1/dist/css/bootstrap.min.css" rel="stylesheet">
    <link href="https://cdn.jsdelivr.net/npm/bootstrap-icons@1.10.0/font/bootstrap-icons.css" rel="stylesheet">
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/styles.css">
</head>
<body>
    <jsp:include page="../common/header.jsp" />
    
    <div class="container py-5">
        <div class="row">
            <div class="col-md-3">
                <div class="card mb-4">
                    <div class="card-body text-center">
                        <div class="mb-3">
                            <i class="bi bi-person-circle" style="font-size: 4rem;"></i>
                        </div>
                        <h5 class="card-title">${sessionScope.user.fullName}</h5>
                        <p class="card-text text-muted">${sessionScope.user.email}</p>
                    </div>
                </div>
                
                <div class="list-group mb-4">
                    <a href="${pageContext.request.contextPath}/profile/overview" class="list-group-item list-group-item-action ${activeTab eq 'overview' ? 'active' : ''}">
                        <i class="bi bi-house-door me-2"></i> Overview
                    </a>
                    <a href="${pageContext.request.contextPath}/profile/orders" class="list-group-item list-group-item-action ${activeTab eq 'orders' ? 'active' : ''}">
                        <i class="bi bi-box me-2"></i> My Orders
                    </a>
                    <a href="${pageContext.request.contextPath}/profile/reviews" class="list-group-item list-group-item-action ${activeTab eq 'reviews' ? 'active' : ''}">
                        <i class="bi bi-star me-2"></i> My Reviews
                    </a>
                    <a href="${pageContext.request.contextPath}/profile/settings" class="list-group-item list-group-item-action ${activeTab eq 'settings' ? 'active' : ''}">
                        <i class="bi bi-gear me-2"></i> Settings
                    </a>
                </div>
            </div>
            
            <div class="col-md-9">
                <jsp:include page="${activeTab}.jsp" />
            </div>
        </div>
    </div>
    
    <jsp:include page="../common/footer.jsp" />
</body>
</html>
