<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>

<div class="card">
    <div class="card-header">
        <h2 class="card-title h5 mb-0">My Reviews</h2>
    </div>
    <div class="card-body">
        <c:choose>
            <c:when test="${empty userReviews}">
                <div class="text-center py-5">
                    <p>You haven't written any reviews yet.</p>
                    <a href="${pageContext.request.contextPath}/books" class="btn btn-primary mt-3">Browse Books</a>
                </div>
            </c:when>
            <c:otherwise>
                <div class="row">
                    <c:forEach var="review" items="${userReviews}">
                        <div class="col-md-6 mb-4">
                            <div class="card h-100">
                                <div class="card-body">
                                    <h5 class="card-title">${review.bookTitle}</h5>
                                    <div class="d-flex justify-content-between align-items-center mb-3">
                                        <div class="rating-stars">
                                            <c:forEach begin="1" end="5" var="i">
                                                <i class="bi ${i <= review.rating ? 'bi-star-fill' : 'bi-star'}"></i>
                                            </c:forEach>
                                        </div>
                                        <small class="text-muted">${review.reviewDate}</small>
                                    </div>
                                    <p class="card-text">${review.comment}</p>
                                    <div class="d-flex justify-content-between">
                                        <a href="${pageContext.request.contextPath}/books?action=view&isbn=${review.isbn}" class="btn btn-sm btn-outline-primary">View Book</a>
                                        <a href="${pageContext.request.contextPath}/reviews?action=delete&id=${review.reviewId}&isbn=${review.isbn}" 
                                           class="btn btn-sm btn-outline-danger" 
                                           onclick="return confirm('Are you sure you want to delete this review?')">
                                            Delete
                                        </a>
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
