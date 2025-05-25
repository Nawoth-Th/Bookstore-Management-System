package com.bookstore.model;

import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

/**
* Represents an order placed by a user.
* Contains information about the ordered books and order status.
* Implements Serializable for file I/O operations.
*/
public class Order implements Serializable {
   private static final long serialVersionUID = 1L;
   
   private String orderId;
   private String userId;
   private List<OrderItem> items;
   private double totalAmount;
   private LocalDateTime orderDate;
   private String status; // "Pending", "Shipped", "Delivered", "Cancelled"

   /**
    * Default constructor for JSP compatibility
    */
   public Order() {
       this.items = new ArrayList<>();
       this.orderDate = LocalDateTime.now();
   }

   /**
    * Constructor to create a new Order object.
    */
   public Order(String userId) {
       this.orderId = UUID.randomUUID().toString();
       this.userId = userId;
       this.items = new ArrayList<>();
       this.totalAmount = 0.0;
       this.orderDate = LocalDateTime.now();
       this.status = "Pending";
   }

   // Getters and Setters
   public String getOrderId() {
       return orderId;
   }

   public void setOrderId(String orderId) {
       this.orderId = orderId;
   }

   public String getUserId() {
       return userId;
   }

   public void setUserId(String userId) {
       this.userId = userId;
   }

   public List<OrderItem> getItems() {
       return items;
   }

   public void setItems(List<OrderItem> items) {
       this.items = items;
   }

   public double getTotalAmount() {
       return totalAmount;
   }

   public void setTotalAmount(double totalAmount) {
       this.totalAmount = totalAmount;
   }

   public LocalDateTime getOrderDate() {
       return orderDate;
   }

   public void setOrderDate(LocalDateTime orderDate) {
       this.orderDate = orderDate;
   }

   public String getStatus() {
       return status;
   }

   public void setStatus(String status) {
       this.status = status;
   }

   /**
    * Adds an item to the order and updates the total amount.
    * @param book The book to add
    * @param quantity The quantity to order
    */
   public void addItem(Book book, int quantity) {
       OrderItem item = new OrderItem(book.getIsbn(), book.getTitle(), book.getPrice(), quantity);
       items.add(item);
       totalAmount += book.getPrice() * quantity;
   }

   @Override
   public String toString() {
       return "Order{" +
               "orderId='" + orderId + '\'' +
               ", userId='" + userId + '\'' +
               ", items=" + items.size() +
               ", totalAmount=" + totalAmount +
               ", orderDate=" + orderDate +
               ", status='" + status + '\'' +
               '}';
   }

   /**
    * Inner class to represent an item in an order.
    * Implements Serializable for file I/O operations.
    */
   public static class OrderItem implements Serializable {
       private static final long serialVersionUID = 1L;
       
       private String isbn;
       private String title;
       private double price;
       private int quantity;

       /**
        * Default constructor for JSP compatibility
        */
       public OrderItem() {
       }

       public OrderItem(String isbn, String title, double price, int quantity) {
           this.isbn = isbn;
           this.title = title;
           this.price = price;
           this.quantity = quantity;
       }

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

       public double getSubtotal() {
           return price * quantity;
       }

       @Override
       public String toString() {
           return "OrderItem{" +
                   "isbn='" + isbn + '\'' +
                   ", title='" + title + '\'' +
                   ", price=" + price +
                   ", quantity=" + quantity +
                   '}';
       }
   }
}
