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
            <!-- Profile Sidebar -->
            <div class="col-md-3 mb-4">
                <div class="card">
                    <div class="card-body text-center">
                        <div class="mb-3">
                            <i class="bi bi-person-circle" style="font-size: 5rem;"></i>
                        </div>
                        <h5 class="card-title">${sessionScope.user.fullName}</h5>
                        <p class="card-text text-muted">${sessionScope.user.email}</p>
                        <p class="card-text">
                            <span class="badge bg-primary">Member since 2023</span>
                        </p>
                    </div>
                </div>
                
                <div class="list-group mt-4">
                    <a href="#profile-overview" class="list-group-item list-group-item-action active" data-bs-toggle="list">
                        <i class="bi bi-house-door me-2"></i> Overview
                    </a>
                    <a href="#profile-orders" class="list-group-item list-group-item-action" data-bs-toggle="list">
                        <i class="bi bi-box me-2"></i> My Orders
                    </a>
                    <a href="#profile-reviews" class="list-group-item list-group-item-action" data-bs-toggle="list">
                        <i class="bi bi-star me-2"></i> My Reviews
                    </a>
                    <a href="#profile-wishlist" class="list-group-item list-group-item-action" data-bs-toggle="list">
                        <i class="bi bi-heart me-2"></i> Wishlist
                    </a>
                    <a href="#profile-settings" class="list-group-item list-group-item-action" data-bs-toggle="list">
                        <i class="bi bi-gear me-2"></i> Account Settings
                    </a>
                </div>
            </div>
            
            <!-- Profile Content -->
            <div class="col-md-9">
                <div class="tab-content">
                    <!-- Overview Tab -->
                    <div class="tab-pane fade show active" id="profile-overview">
                        <jsp:include page="overview.jsp" />
                    </div>
                    
                    <!-- Orders Tab -->
                    <div class="tab-pane fade" id="profile-orders">
                        <jsp:include page="orders.jsp" />
                    </div>
                    
                    <!-- Reviews Tab -->
                    <div class="tab-pane fade" id="profile-reviews">
                        <jsp:include page="reviews.jsp" />
                    </div>
                    
                    <!-- Wishlist Tab -->
                    <div class="tab-pane fade" id="profile-wishlist">
                        <jsp:include page="wishlist.jsp" />
                    </div>
                    
                    <!-- Settings Tab -->
                    <div class="tab-pane fade" id="profile-settings">
                        <jsp:include page="settings.jsp" />
                    </div>
                </div>
            </div>
        </div>
    </div>
    
    <jsp:include page="../common/footer.jsp" />
    
    <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0-alpha1/dist/js/bootstrap.bundle.min.js"></script>
    <script>
        // Activate tab based on URL hash
        document.addEventListener('DOMContentLoaded', function() {
            const hash = window.location.hash || '#profile-overview';
            const tab = document.querySelector(`a[href="${hash}"]`);
            if (tab) {
                new bootstrap.Tab(tab).show();
            }
            
            // Update URL hash when tab changes
            const tabs = document.querySelectorAll('a[data-bs-toggle="list"]');
            tabs.forEach(tab => {
                tab.addEventListener('shown.bs.tab', function(e) {
                    window.location.hash = e.target.getAttribute('href');
                });
            });
        });
    </script>
</body>
</html>
