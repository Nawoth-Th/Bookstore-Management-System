<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>

<div class="book-rating-component">
    <form action="${pageContext.request.contextPath}/reviews" method="post" class="rating-form">
        <input type="hidden" name="isbn" value="${book.isbn}">
        <div class="mb-3">
            <label class="form-label">Your Rating</label>
            <div class="rating-stars-input">
                <c:forEach begin="1" end="5" var="i">
                    <input type="radio" id="star${i}" name="rating" value="${i}" ${i eq 5 ? 'checked' : ''}>
                    <label for="star${i}"><i class="bi bi-star-fill"></i></label>
                </c:forEach>
            </div>
        </div>
        <div class="mb-3">
            <label for="comment" class="form-label">Your Review</label>
            <textarea class="form-control" id="comment" name="comment" rows="3" required></textarea>
        </div>
        <button type="submit" class="btn btn-primary">Submit Review</button>
    </form>
</div>

<style>
    .rating-stars-input {
        display: flex;
        flex-direction: row-reverse;
        justify-content: flex-end;
    }
    
    .rating-stars-input input {
        display: none;
    }
    
    .rating-stars-input label {
        cursor: pointer;
        font-size: 1.5rem;
        color: #ddd;
        margin-right: 5px;
    }
    
    .rating-stars-input label:hover,
    .rating-stars-input label:hover ~ label,
    .rating-stars-input input:checked ~ label {
        color: #FFD700;
    }
</style>
