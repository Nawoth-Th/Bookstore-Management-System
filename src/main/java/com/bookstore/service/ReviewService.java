package com.bookstore.service;

import com.bookstore.datastructure.LinkedList;
import com.bookstore.model.Book;
import com.bookstore.model.Review;
import com.bookstore.model.User;
import com.bookstore.util.FileUtil;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

/**
 * Service class for managing book reviews.
 */
public class ReviewService {
    private static final String REVIEWS_FILE = FileUtil.getDataDirectory() + File.separator + "reviews.dat";
    
    private LinkedList<Review> reviews;
    private BookService bookService;
    private UserService userService;
    
    /**
     * Constructor to initialize the review service.
     */
    @SuppressWarnings("unchecked")
    public ReviewService(BookService bookService, UserService userService) {
        this.bookService = bookService;
        this.userService = userService;
        
        try {
            // Load reviews from file
            Object reviewsObj = FileUtil.readObject(REVIEWS_FILE);
            if (reviewsObj != null && reviewsObj instanceof LinkedList) {
                reviews = (LinkedList<Review>) reviewsObj;
            } else {
                reviews = new LinkedList<>();
                saveReviews(); // Save the empty reviews list to file
            }
        } catch (Exception e) {
            // If there's an error, initialize with an empty collection
            reviews = new LinkedList<>();
            e.printStackTrace();
        }
    }
    
    /**
     * Adds a new review.
     * @param userId The ID of the user writing the review
     * @param isbn The ISBN of the book being reviewed
     * @param rating The rating (1-5)
     * @param comment The review comment
     * @return The created review, or null if the review could not be created
     */
    public Review addReview(String userId, String isbn, int rating, String comment) {
        User user = userService.getUserById(userId);
        Book book = bookService.getBookByIsbn(isbn);
        
        if (user == null || book == null) {
            return null;
        }
        
        // Check if the user has already reviewed this book
        for (Review review : reviews) {
            if (review.getUserId().equals(userId) && review.getIsbn().equals(isbn)) {
                // Update the existing review instead of creating a new one
                review.setRating(rating);
                review.setComment(comment);
                saveReviews();
                updateBookRating(isbn);
                return review;
            }
        }
        
        // Create a new review
        String reviewId = UUID.randomUUID().toString();
        Review review = new Review(reviewId, userId, user.getUsername(), isbn, book.getTitle(), rating, comment);
        
        reviews.add(review);
        saveReviews();
        
        // Update the book's rating
        updateBookRating(isbn);
        
        return review;
    }
    
    /**
     * Gets all reviews for a book.
     * @param isbn The ISBN of the book
     * @return A list of reviews for the book
     */
    public List<Review> getReviewsByIsbn(String isbn) {
        List<Review> bookReviews = new ArrayList<>();
        
        for (Review review : reviews) {
            if (review.getIsbn().equals(isbn)) {
                bookReviews.add(review);
            }
        }
        
        return bookReviews;
    }
    
    /**
     * Gets all reviews by a user.
     * @param userId The ID of the user
     * @return A list of reviews by the user
     */
    public List<Review> getReviewsByUserId(String userId) {
        List<Review> userReviews = new ArrayList<>();
        
        for (Review review : reviews) {
            if (review.getUserId().equals(userId)) {
                userReviews.add(review);
            }
        }
        
        return userReviews;
    }
    
    /**
     * Gets a review by its ID.
     * @param reviewId The ID of the review
     * @return The review with the specified ID, or null if not found
     */
    public Review getReviewById(String reviewId) {
        for (Review review : reviews) {
            if (review.getReviewId().equals(reviewId)) {
                return review;
            }
        }
        
        return null;
    }
    
    /**
     * Deletes a review.
     * @param reviewId The ID of the review to delete
     * @return true if the review was found and deleted, false otherwise
     */
    public boolean deleteReview(String reviewId) {
        Review review = getReviewById(reviewId);
        
        if (review != null) {
            String isbn = review.getIsbn();
            boolean result = reviews.remove(review);
            
            if (result) {
                saveReviews();
                updateBookRating(isbn);
            }
            
            return result;
        }
        
        return false;
    }
    
    /**
     * Updates the rating of a book based on its reviews.
     * @param isbn The ISBN of the book
     */
    private void updateBookRating(String isbn) {
        List<Review> bookReviews = getReviewsByIsbn(isbn);
        
        if (bookReviews.isEmpty()) {
            return;
        }
        
        // Calculate the average rating
        double totalRating = 0;
        for (Review review : bookReviews) {
            totalRating += review.getRating();
        }
        
        double averageRating = totalRating / bookReviews.size();
        
        // Update the book's rating
        Book book = bookService.getBookByIsbn(isbn);
        if (book != null) {
            book.setRating(averageRating);
            bookService.updateBook(book);
        }
    }
    
    /**
     * Saves the reviews to file.
     */
    private void saveReviews() {
        try {
            FileUtil.writeObject(reviews, REVIEWS_FILE);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
