package com.bookstore.model;

import java.io.Serializable;

/**
* Represents an item in a shopping cart.
*/
public class CartItem implements Serializable {
   private static final long serialVersionUID = 1L;
   
   private String isbn;
   private String title;
   private String author;
   private double price;
   private int quantity;
   private String coverImage;
   
   public CartItem() {
   }
   
   public CartItem(Book book, int quantity) {
       this.isbn = book.getIsbn();
       this.title = book.getTitle();
       this.author = book.getAuthor();
       this.price = book.getPrice();
       this.quantity = quantity;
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
   
   public int getQuantity() {
       return quantity;
   }
   
   public void setQuantity(int quantity) {
       this.quantity = quantity;
   }
   
   public String getCoverImage() {
       return coverImage;
   }
   
   public void setCoverImage(String coverImage) {
       this.coverImage = coverImage;
   }
   
   public double getSubtotal() {
       return price * quantity;
   }
   
   @Override
   public boolean equals(Object obj) {
       if (this == obj) return true;
       if (obj == null || getClass() != obj.getClass()) return false;
       CartItem cartItem = (CartItem) obj;
       return isbn.equals(cartItem.isbn);
   }
   
   @Override
   public int hashCode() {
       return isbn.hashCode();
   }
}
