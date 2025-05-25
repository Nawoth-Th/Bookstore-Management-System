package com.bookstore.service;

import com.bookstore.datastructure.LinkedList;
import com.bookstore.model.Book;
import com.bookstore.model.Review;
import com.bookstore.model.User;
import com.bookstore.util.TextFileDatabase;
import com.bookstore.util.TextFileDatabase.FileChangeListener;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

/**
 * Service class for managing book reviews.
 */
public class ReviewService implements FileChangeListener {
    private static final String REVIEWS_FILE = "reviews.txt";
    private static final DateTimeFormatter DATE_FORMATTER = DateTimeFormatter.ISO_LOCAL_DATE_TIME;
    
    private LinkedList<Review> reviews;
    private BookService bookService;
    private UserService userService;
    
    /**
     * Constructor to initialize the review service.
     */
    public ReviewService(BookService bookService, UserService userService) {
        this.bookService = bookService;
        this.userService = userService;
        
        reviews = new LinkedList<>();
        loadReviews();
        TextFileDatabase.addFileChangeListener(REVIEWS_FILE, this);
    }
    
    @Override
    public void onFileChanged(String fileName) {
        if (fileName.equals(REVIEWS_FILE)) {
            loadReviews();
        }
    }
    
    private void loadReviews() {
        List<String> lines = TextFileDatabase.readLines(REVIEWS_FILE);
        reviews.clear();
        
        for (String line : lines) {
            String[] parts = line.split("\\|");
            if (parts.length >= 8) {
                Review review = new Review();
                review.setReviewId(parts[0]);
                review.setUserId(parts[1]);
                review.setUsername(parts[2]);
                review.setIsbn(parts[3]);
                review.setBookTitle(parts[4]);
                review.setRating((int) Double.parseDouble(parts[5]));
                review.setComment(parts[6]);
                review.setReviewDate(LocalDateTime.parse(parts[7], DATE_FORMATTER));
                
                reviews.add(review);
            }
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
        try {
            Review reviewToDelete = null;
            for (Review review : reviews) {
                if (review.getReviewId().equals(reviewId)) {
                    reviewToDelete = review;
                    break;
                }
            }
            
            if (reviewToDelete != null) {
                reviews.remove(reviewToDelete);
                saveReviews();
                return true;
            }
            
            return false;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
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
     * Saves the reviews to the text file.
     */
    private void saveReviews() {
        List<String> lines = reviews.toList().stream()
            .map(review -> String.format("%s|%s|%s|%s|%s|%d|%s|%s",
                review.getReviewId(),
                review.getUserId(),
                review.getUsername(),
                review.getIsbn(),
                review.getBookTitle(),
                review.getRating(),
                review.getComment(),
                review.getReviewDate().format(DATE_FORMATTER)))
            .collect(Collectors.toList());
        
        TextFileDatabase.writeLines(REVIEWS_FILE, lines);
    }
    
    public double getAverageRating(String isbn) {
        List<Review> bookReviews = getReviewsByIsbn(isbn);
        if (bookReviews.isEmpty()) {
            return 0.0;
        }
        
        double sum = 0.0;
        for (Review review : bookReviews) {
            sum += review.getRating();
        }
        
        return sum / bookReviews.size();
    }
}
