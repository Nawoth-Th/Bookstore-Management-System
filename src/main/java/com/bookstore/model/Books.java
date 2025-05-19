package com.bookstore.model;

import java.io.Serializable;

/**
* Represents a book in the bookstore inventory.
* Contains all relevant information about a book.
* Implements Serializable for file I/O operations.
*/
public class Book implements Serializable {
   private static final long serialVersionUID = 1L;
   
   private String isbn;
   private String title;
   private String author;
   private double price;
   private double rating;
   private int quantity;
   private String category;
   private String description;
   // Add a new field for the book cover image path
   private String coverImage;

   /**
    * Default constructor for JSP compatibility
    */
   public Book() {
   }

   /**
    * Constructor to create a new Book object with all details.
    */
   public Book(String isbn, String title, String author, double price, 
               double rating, int quantity, String category, String description) {
       this.isbn = isbn;
       this.title = title;
       this.author = author;
       this.price = price;
       this.rating = rating;
       this.quantity = quantity;
       this.category = category;
       this.description = description;
       this.coverImage = "/images/book-cover-placeholder.jpg"; // Default placeholder
   }

   // Getters and Setters
   public String getIsbn() {
       return isbn;
   }

   public void setIsbn(String isbn) {
       this.isbn = isbn;
   }

   public String getTitle() {
       return title;
   }

   public void setTitle(String title) {
       this.title = title;
   }

   public String getAuthor() {
       return author;
   }

   public void setAuthor(String author) {
       this.author = author;
   }

   public double getPrice() {
       return price;
   }

   public void setPrice(double price) {
       this.price = price;
   }

   public double getRating() {
       return rating;
   }

   public void setRating(double rating) {
       this.rating = rating;
   }

   public int getQuantity() {
       return quantity;
   }

   public void setQuantity(int quantity) {
       this.quantity = quantity;
   }

   public String getCategory() {
       return category;
   }

   public void setCategory(String category) {
       this.category = category;
   }

   public String getDescription() {
       return description;
   }

   public void setDescription(String description) {
       this.description = description;
   }

   // Add getter and setter for coverImage
   public String getCoverImage() {
       return coverImage;
   }

   public void setCoverImage(String coverImage) {
       this.coverImage = coverImage;
   }

   /**
    * Decreases the quantity of this book by the specified amount.
    * @param amount The amount to decrease by
    * @return true if successful, false if not enough quantity
    */
   public boolean decreaseQuantity(int amount) {
       if (quantity >= amount) {
           quantity -= amount;
           return true;
       }
       return false;
   }

   /**
    * Increases the quantity of this book by the specified amount.
    * @param amount The amount to increase by
    */
   public void increaseQuantity(int amount) {
       quantity += amount;
   }

   @Override
   public String toString() {
       return "Book{" +
               "isbn='" + isbn + '\'' +
               ", title='" + title + '\'' +
               ", author='" + author + '\'' +
               ", price=" + price +
               ", rating=" + rating +
               ", quantity=" + quantity +
               ", category='" + category + '\'' +
               '}';
   }
}
