package com.bookstore.service;

import com.bookstore.datastructure.LinkedList;
import com.bookstore.model.User;
import com.bookstore.util.FileUtil;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

/**
* Service class for managing users in the system.
* Enhanced with improved security and user management features.
*/
public class UserService {
    private static final String USERS_FILE = FileUtil.getDataDirectory() + File.separator + "users.dat";
    
    private LinkedList<User> users;
    private User currentUser;

    /**
     * Constructor to initialize the user service.
     */
    @SuppressWarnings("unchecked")
    public UserService() {
        try {
            // Load users from file
            Object usersObj = FileUtil.readObject(USERS_FILE);
            if (usersObj != null && usersObj instanceof LinkedList) {
                users = (LinkedList<User>) usersObj;
            } else {
                users = new LinkedList<>();
                initializeSampleUsers(); // Add sample users only if the file doesn't exist
                saveUsers(); // Save the sample users to file
            }
        } catch (Exception e) {
            // If there's an error, initialize with an empty collection
            users = new LinkedList<>();
            e.printStackTrace();
        }
    }

   /**
    * Registers a new user.
    * @param user The user to register
    * @return true if registration was successful, false if the username already exists
    */
   public boolean registerUser(User user) {
       // Check if username already exists
       for (User existingUser : users) {
           if (existingUser.getUsername().equals(user.getUsername())) {
               System.out.println("Registration failed: Username already exists: " + user.getUsername());
               return false;
           }
       }
       
       System.out.println("Adding user to list: " + user.getUsername());
       users.add(user);
       saveUsers();
       System.out.println("User registered successfully: " + user.getUsername());
       return true;
   }

   /**
    * Authenticates a user.
    * @param username The username
    * @param password The password
    * @return The authenticated user, or null if authentication failed
    */
   public User login(String username, String password) {
       // Add debug logging
       System.out.println("Attempting login for username: " + username);

       for (User user : users) {
           // Debug output to see what users exist in the system
           System.out.println("Checking user: " + user.getUsername() + ", password: " + user.getPassword());

           if (user.getUsername().equals(username) && user.getPassword().equals(password)) {
               currentUser = user;
               System.out.println("Login successful for: " + username);
               return user;
           }
       }

       System.out.println("Login failed for: " + username);
       return null;
   }

   /**
    * Logs out the current user.
    */
   public void logout() {
       currentUser = null;
   }

   /**
    * Gets the current logged-in user.
    * @return The current user, or null if no user is logged in
    */
   public User getCurrentUser() {
       return currentUser;
   }

   /**
    * Gets all registered users.
    * @return A list of all users
    */
   public List<User> getAllUsers() {
       List<User> userList = new ArrayList<>();
       for (User user : users) {
           userList.add(user);
       }
       return userList;
   }

   /**
    * Gets a user by their ID.
    * @param userId The ID of the user to get
    * @return The user with the specified ID, or null if not found
    */
   public User getUserById(String userId) {
       for (User user : users) {
           if (user.getUserId().equals(userId)) {
               return user;
           }
       }
       return null;
   }

   /**
    * Gets a user by their username.
    * @param username The username of the user to get
    * @return The user with the specified username, or null if not found
    */
   public User getUserByUsername(String username) {
       for (User user : users) {
           if (user.getUsername().equals(username)) {
               return user;
           }
       }
       return null;
   }

   /**
    * Updates a user in the system.
    * @param user The user to update
    * @return true if the user was found and updated, false otherwise
    */
   public boolean updateUser(User user) {
       for (User u : users) {
           if (u.getUserId().equals(user.getUserId())) {
               // Don't update username as it's used for login
               u.setPassword(user.getPassword());
               u.setEmail(user.getEmail());
               u.setFullName(user.getFullName());
               u.setAddress(user.getAddress());
               u.setAdmin(user.isAdmin());
               u.setOrderIds(user.getOrderIds());
               saveUsers();
               
               // Update current user if it's the same user
               if (currentUser != null && currentUser.getUserId().equals(user.getUserId())) {
                   currentUser = u;
               }
               
               return true;
           }
       }
       return false;
   }

   /**
    * Updates a user's password.
    * @param userId The ID of the user
    * @param newPassword The new password
    * @return true if the user was found and the password was updated, false otherwise
    */
   public boolean updatePassword(String userId, String newPassword) {
       User user = getUserById(userId);
       if (user != null) {
           user.setPassword(newPassword);
           saveUsers();
           return true;
       }
       return false;
   }

   /**
    * Adds an order ID to a user's order history.
    * @param userId The ID of the user
    * @param orderId The ID of the order to add
    * @return true if the user was found and updated, false otherwise
    */
   public boolean addOrderToUser(String userId, String orderId) {
       User user = getUserById(userId);
       if (user != null) {
           user.addOrderId(orderId);
           saveUsers();
           return true;
       }
       return false;
   }

   /**
    * Gets the total number of registered users.
    * @return The total number of users
    */
   public int getTotalUsers() {
       return users.size();
   }

   /**
    * Gets the number of users registered in the last month.
    * In a real application, this would use a registration date field.
    * @return The number of new users
    */
   public int getNewUsersCount() {
       // In a real application, you would filter by registration date
       // For this example, we'll just return a fixed number
       return 10;
   }

   /**
    * Gets users with admin privileges.
    * @return A list of admin users
    */
   public List<User> getAdminUsers() {
       return getAllUsers().stream()
               .filter(User::isAdmin)
               .collect(Collectors.toList());
   }

   /**
    * Deletes a user from the system.
    * @param userId The ID of the user to delete
    * @return true if the user was found and deleted, false otherwise
    */
   public boolean deleteUser(String userId) {
       User user = getUserById(userId);
       if (user != null) {
           boolean result = users.remove(user);
           if (result) {
               saveUsers();
           }
           return result;
       }
       return false;
   }

   /**
    * Saves the users to file.
    */
   private void saveUsers() {
       try {
           System.out.println("Saving users to file: " + USERS_FILE);
           FileUtil.writeObject(users, USERS_FILE);
           System.out.println("Users saved successfully.");
       } catch (IOException e) {
           System.err.println("Error saving users to file: " + e.getMessage());
           e.printStackTrace();
       }
   }

   /**
    * Initializes the system with some sample users.
    */
   private void initializeSampleUsers() {
       // Add an admin user
       users.add(new User("admin1", "admin", "admin123", "admin@bookstore.com", 
               "Admin User", "123 Admin St", true));
       
       // Add some regular users
       users.add(new User("user1", "john", "john123", "john@example.com", 
               "John Doe", "123 Main St", false));
       users.add(new User("user2", "jane", "jane123", "jane@example.com", 
               "Jane Smith", "456 Oak Ave", false));
   }
}
