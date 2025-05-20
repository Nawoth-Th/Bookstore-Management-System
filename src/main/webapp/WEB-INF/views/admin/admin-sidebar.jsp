<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>

<div class="admin-sidebar">
    <div class="admin-sidebar-title">BOOKverse Admin</div>
    <ul class="admin-menu">
        <li class="admin-menu-item ${requestScope['javax.servlet.forward.servlet_path'].endsWith('/dashboard') ? 'active' : ''}">
            <a href="${pageContext.request.contextPath}/admin/dashboard" class="admin-menu-link">
                <i class="bi bi-speedometer2 admin-menu-icon"></i> Dashboard
            </a>
        </li>
        <li class="admin-menu-item ${requestScope['javax.servlet.forward.servlet_path'].endsWith('/books') ? 'active' : ''}">
            <a href="${pageContext.request.contextPath}/admin/books" class="admin-menu-link">
                <i class="bi bi-book admin-menu-icon"></i> Books
            </a>
        </li>
        <li class="admin-menu-item ${requestScope['javax.servlet.forward.servlet_path'].endsWith('/orders') ? 'active' : ''}">
            <a href="${pageContext.request.contextPath}/admin/orders" class="admin-menu-link">
                <i class="bi bi-box admin-menu-icon"></i> Orders
            </a>
        </li>
        <li class="admin-menu-item ${requestScope['javax.servlet.forward.servlet_path'].endsWith('/users') ? 'active' : ''}">
            <a href="${pageContext.request.contextPath}/admin/users" class="admin-menu-link">
                <i class="bi bi-people admin-menu-icon"></i> Users
            </a>
        </li>
        <li class="admin-menu-item">
            <a href="${pageContext.request.contextPath}/books" class="admin-menu-link">
                <i class="bi bi-arrow-left admin-menu-icon"></i> Back to Store
            </a>
        </li>
        <li class="admin-menu-item">
            <a href="${pageContext.request.contextPath}/logout" class="admin-menu-link">
                <i class="bi bi-box-arrow-right admin-menu-icon"></i> Logout
            </a>
        </li>
    </ul>
</div>
