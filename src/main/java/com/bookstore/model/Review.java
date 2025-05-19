package com.bookstore.model;

import java.io.Serializable;
import java.time.LocalDateTime;

/**
* Represents a book review.
*/
public class Review implements Serializable {
   private static final long serialVersionUID = 1L;
   
   private String reviewId;
   private String userId;
   private String username;
   private String isbn;
   private String bookTitle;
   private int rating;
   private String comment;
   private LocalDateTime reviewDate;
   
   public Review() {
       this.reviewDate = LocalDateTime.now();
   }
   
   public Review(String reviewId, String userId, String username, String isbn, String bookTitle, int rating, String comment) {
       this.reviewId = reviewId;
       this.userId = userId;
       this.username = username;
       this.isbn = isbn;
       this.bookTitle = bookTitle;
       this.rating = rating;
       this.comment = comment;
       this.reviewDate = LocalDateTime.now();
   }
   
   // Getters and Setters
   public String getReviewId() {
       return reviewId;
   }
   
   public void setReviewId(String reviewId) {
       this.reviewId = reviewId;
   }
   
   public String getUserId() {
       return userId;
   }
   
   public void setUserId(String userId) {
       this.userId = userId;
   }
   
   public String getUsername() {
       return username;
   }
   
   public void setUsername(String username) {
       this.username = username;
   }
   
   public String getIsbn() {
       return isbn;
   }
   
   public void setIsbn(String isbn) {
       this.isbn = isbn;
   }
   
   public String getBookTitle() {
       return bookTitle;
   }
   
   public void setBookTitle(String bookTitle) {
       this.bookTitle = bookTitle;
   }
   
   public int getRating() {
       return rating;
   }
   
   public void setRating(int rating) {
       this.rating = rating;
   }
   
   public String getComment() {
       return comment;
   }
   
   public void setComment(String comment) {
       this.comment = comment;
   }
   
   public LocalDateTime getReviewDate() {
       return reviewDate;
   }
   
   public void setReviewDate(LocalDateTime reviewDate) {
       this.reviewDate = reviewDate;
   }
}
