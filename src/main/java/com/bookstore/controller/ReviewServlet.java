package com.bookstore.controller;

import com.bookstore.model.Book;
import com.bookstore.model.Review;
import com.bookstore.model.User;
import com.bookstore.service.BookService;
import com.bookstore.service.ReviewService;
import com.bookstore.service.UserService;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import java.io.IOException;
import java.util.List;
import java.util.UUID;

/**
 * Servlet for handling book reviews.
 */
@WebServlet("/reviews")
public class ReviewServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;
    
    private ReviewService reviewService;
    private BookService bookService;
    private UserService userService;
    
    @Override
    public void init() throws ServletException {
        bookService = new BookService();
        userService = new UserService();
        reviewService = new ReviewService(bookService, userService);
    }
    
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String action = request.getParameter("action");
        
        if (action == null) {
            // Default action: list reviews for a book
            String isbn = request.getParameter("isbn");
            if (isbn != null && !isbn.trim().isEmpty()) {
                listReviewsByBook(request, response, isbn);
            } else {
                response.sendRedirect(request.getContextPath() + "/books");
            }
        } else {
            switch (action) {
                case "delete":
                    deleteReview(request, response);
                    break;
                default:
                    response.sendRedirect(request.getContextPath() + "/books");
                    break;
            }
        }
    }
    
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        // Add a new review
        HttpSession session = request.getSession();
        User user = (User) session.getAttribute("user");
        
        if (user == null) {
            response.sendRedirect(request.getContextPath() + "/login");
            return;
        }
        
        String isbn = request.getParameter("isbn");
        String ratingStr = request.getParameter("rating");
        String comment = request.getParameter("comment");
        
        if (isbn == null || isbn.trim().isEmpty() || 
            ratingStr == null || ratingStr.trim().isEmpty() || 
            comment == null || comment.trim().isEmpty()) {
        
            // Set error message
            session.setAttribute("error", "All fields are required for a review");
            response.sendRedirect(request.getContextPath() + "/books?action=view&isbn=" + isbn);
            return;
        }
        
        try {
            int rating = Integer.parseInt(ratingStr);
            
            if (rating < 1 || rating > 5) {
                session.setAttribute("error", "Rating must be between 1 and 5");
                response.sendRedirect(request.getContextPath() + "/books?action=view&isbn=" + isbn);
                return;
            }
            
            Review review = reviewService.addReview(user.getUserId(), isbn, rating, comment);
            
            if (review != null) {
                // Set success message
                session.setAttribute("message", "Your review has been submitted successfully!");
                response.sendRedirect(request.getContextPath() + "/books?action=view&isbn=" + isbn);
            } else {
                session.setAttribute("error", "Failed to submit review. Please try again.");
                response.sendRedirect(request.getContextPath() + "/books?action=view&isbn=" + isbn);
            }
        } catch (NumberFormatException e) {
            session.setAttribute("error", "Invalid rating format");
            response.sendRedirect(request.getContextPath() + "/books?action=view&isbn=" + isbn);
        }
    }
    
    private void listReviewsByBook(HttpServletRequest request, HttpServletResponse response, String isbn) throws ServletException, IOException {
        List<Review> reviews = reviewService.getReviewsByIsbn(isbn);
        Book book = bookService.getBookByIsbn(isbn);
        
        if (book == null) {
            response.sendRedirect(request.getContextPath() + "/books");
            return;
        }
        
        request.setAttribute("book", book);
        request.setAttribute("reviews", reviews);
        request.getRequestDispatcher("/WEB-INF/views/reviews.jsp").forward(request, response);
    }
    
    private void deleteReview(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        HttpSession session = request.getSession();
        User user = (User) session.getAttribute("user");
        
        if (user == null) {
            response.sendRedirect(request.getContextPath() + "/login");
            return;
        }
        
        String reviewId = request.getParameter("id");
        String isbn = request.getParameter("isbn");
        
        if (reviewId == null || reviewId.trim().isEmpty() || isbn == null || isbn.trim().isEmpty()) {
            response.sendRedirect(request.getContextPath() + "/books");
            return;
        }
        
        Review review = reviewService.getReviewById(reviewId);
        
        if (review == null) {
            response.sendRedirect(request.getContextPath() + "/books?action=view&isbn=" + isbn);
            return;
        }
        
        // Only the review author or an admin can delete a review
        if (review.getUserId().equals(user.getUserId()) || user.isAdmin()) {
            boolean deleted = reviewService.deleteReview(reviewId);
            
            if (deleted) {
                response.sendRedirect(request.getContextPath() + "/books?action=view&isbn=" + isbn + "&reviewDeleted=true");
            } else {
                response.sendRedirect(request.getContextPath() + "/books?action=view&isbn=" + isbn + "&reviewError=true");
            }
        } else {
            response.sendRedirect(request.getContextPath() + "/books?action=view&isbn=" + isbn);
        }
    }
}
