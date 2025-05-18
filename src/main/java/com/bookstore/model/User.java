package com.bookstore.model;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

/**
* Represents a user in the bookstore system.
* Can be either a customer or an admin.
* Implements Serializable for file I/O operations.
*/
public class User implements Serializable {
   private static final long serialVersionUID = 1L;
   
   private String userId;
   private String username;
   private String password;
   private String email;
   private String fullName;
   private String address;
   private boolean isAdmin;
   private List<String> orderIds; // Store order IDs instead of full Order objects

   /**
    * Default constructor for JSP compatibility
    */
   public User() {
       this.orderIds = new ArrayList<>();
   }

   /**
    * Constructor to create a new User object.
    */
   public User(String userId, String username, String password, String email, 
               String fullName, String address, boolean isAdmin) {
       this.userId = userId;
       this.username = username;
       this.password = password;
       this.email = email;
       this.fullName = fullName;
       this.address = address;
       this.isAdmin = isAdmin;
       this.orderIds = new ArrayList<>();
   }

   // Getters and Setters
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

   public String getPassword() {
       return password;
   }

   public void setPassword(String password) {
       this.password = password;
   }

   public String getEmail() {
       return email;
   }

   public void setEmail(String email) {
       this.email = email;
   }

   public String getFullName() {
       return fullName;
   }

   public void setFullName(String fullName) {
       this.fullName = fullName;
   }

   public String getAddress() {
       return address;
   }

   public void setAddress(String address) {
       this.address = address;
   }

   public boolean isAdmin() {
       return isAdmin;
   }

   public void setAdmin(boolean admin) {
       isAdmin = admin;
   }

   public List<String> getOrderIds() {
       return orderIds;
   }

   public void setOrderIds(List<String> orderIds) {
       this.orderIds = orderIds;
   }

   public void addOrderId(String orderId) {
       orderIds.add(orderId);
   }

   @Override
   public String toString() {
       return "User{" +
               "userId='" + userId + '\'' +
               ", username='" + username + '\'' +
               ", email='" + email + '\'' +
               ", fullName='" + fullName + '\'' +
               ", address='" + address + '\'' +
               ", isAdmin=" + isAdmin +
               '}';
   }
}
