package com.bookstore.model;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

/**
* Represents a shopping cart.
*/
public class Cart implements Serializable {
   private static final long serialVersionUID = 1L;
   
   private List<CartItem> items;
   
   public Cart() {
       this.items = new ArrayList<>();
   }
   
   public List<CartItem> getItems() {
       return items;
   }
   
   public void setItems(List<CartItem> items) {
       this.items = items;
   }
   
   public void addItem(Book book, int quantity) {
       CartItem newItem = new CartItem(book, quantity);
       
       // Check if the item already exists in the cart
       for (CartItem item : items) {
           if (item.getIsbn().equals(book.getIsbn())) {
               item.setQuantity(item.getQuantity() + quantity);
               return;
           }
       }
       
       // If the item doesn't exist, add it
       items.add(newItem);
   }
   
   public void updateItemQuantity(String isbn, int quantity) {
       for (CartItem item : items) {
           if (item.getIsbn().equals(isbn)) {
               item.setQuantity(quantity);
               return;
           }
       }
   }
   
   public void removeItem(String isbn) {
       items.removeIf(item -> item.getIsbn().equals(isbn));
   }
   
   public void clear() {
       items.clear();
   }
   
   public int getItemCount() {
       return items.size();
   }
   
   public double getTotalPrice() {
       double total = 0;
       for (CartItem item : items) {
           total += item.getSubtotal();
       }
       return total;
   }
   
   public boolean isEmpty() {
       return items.isEmpty();
   }
}
