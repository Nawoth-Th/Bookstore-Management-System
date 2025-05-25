<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>

<header>
  <nav class="navbar navbar-expand-lg navbar-light">
    <div class="container">
      <a class="navbar-brand" href="${pageContext.request.contextPath}/books">
        <span>BOOK</span>verse
      </a>
      <button class="navbar-toggler" type="button" data-bs-toggle="collapse" data-bs-target="#navbarNav" aria-controls="navbarNav" aria-expanded="false" aria-label="Toggle navigation">
        <span class="navbar-toggler-icon"></span>
      </button>
      <div class="collapse navbar-collapse" id="navbarNav">
        <ul class="navbar-nav me-auto">
          <li class="nav-item">
            <a class="nav-link" href="${pageContext.request.contextPath}/books">Explore</a>
          </li>
          <li class="nav-item">
            <a class="nav-link" href="${pageContext.request.contextPath}/category/new">New</a>
          </li>
          <li class="nav-item">
            <a class="nav-link" href="${pageContext.request.contextPath}/category/top">Top</a>
          </li>
          <li class="nav-item dropdown">
            <a class="nav-link dropdown-toggle" href="#" id="navbarDropdown" role="button" data-bs-toggle="dropdown" aria-expanded="false">
              Categories
            </a>
            <ul class="dropdown-menu" aria-labelledby="navbarDropdown">
              <li><a class="dropdown-item" href="${pageContext.request.contextPath}/category/all">All Genres</a></li>
              <li><a class="dropdown-item" href="${pageContext.request.contextPath}/category/business">Business</a></li>
              <li><a class="dropdown-item" href="${pageContext.request.contextPath}/category/science">Science</a></li>
              <li><a class="dropdown-item" href="${pageContext.request.contextPath}/category/fiction">Fiction</a></li>
              <li><a class="dropdown-item" href="${pageContext.request.contextPath}/category/philosophy">Philosophy</a></li>
              <li><a class="dropdown-item" href="${pageContext.request.contextPath}/category/biography">Biography</a></li>
            </ul>
          </li>
        </ul>
        
        <!-- Search Form -->
        <form class="d-flex me-3" action="${pageContext.request.contextPath}/books" method="get">
          <input type="hidden" name="action" value="search">
          <div class="search-form">
            <i class="bi bi-search search-icon"></i>
            <input type="text" class="form-control search-input" placeholder="Search books..." name="title" aria-label="Search">
          </div>
        </form>
        
        <div class="d-flex align-items-center">
          <a href="${pageContext.request.contextPath}/cart" class="me-3 position-relative">
            <i class="bi bi-cart fs-5"></i>
            <c:if test="${not empty sessionScope.cart && not sessionScope.cart.isEmpty()}">
              <span class="position-absolute top-0 start-100 translate-middle badge rounded-pill bg-danger">
                ${sessionScope.cart.getItemCount()}
              </span>
            </c:if>
          </a>
          <c:choose>
            <c:when test="${empty sessionScope.user}">
              <a href="${pageContext.request.contextPath}/login" class="btn btn-primary">Log in</a>
            </c:when>
            <c:otherwise>
              <div class="dropdown">
                <a class="nav-link dropdown-toggle" href="#" id="userDropdown" role="button" data-bs-toggle="dropdown" aria-expanded="false">
                  <span class="me-2">${sessionScope.user.username}</span>
                </a>
                <ul class="dropdown-menu dropdown-menu-end" aria-labelledby="userDropdown">
                  <c:if test="${sessionScope.user.admin}">
                    <li><a class="dropdown-item" href="${pageContext.request.contextPath}/admin/dashboard">
                      <i class="bi bi-speedometer2 me-2"></i>Admin Dashboard
                    </a></li>
                    <li><hr class="dropdown-divider"></li>
                  </c:if>
                  <li><a class="dropdown-item" href="${pageContext.request.contextPath}/profile/overview">
                    <i class="bi bi-person me-2"></i>My Profile
                  </a></li>
                  <li><a class="dropdown-item" href="${pageContext.request.contextPath}/orders">
                    <i class="bi bi-box me-2"></i>My Orders
                  </a></li>
                  <li><hr class="dropdown-divider"></li>
                  <li><a class="dropdown-item" href="${pageContext.request.contextPath}/logout">
                    <i class="bi bi-box-arrow-right me-2"></i>Logout
                  </a></li>
                </ul>
              </div>
            </c:otherwise>
          </c:choose>
        </div>
      </div>
    </div>
  </nav>
</header>
