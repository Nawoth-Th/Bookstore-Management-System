package com.bookstore.service;

import com.bookstore.datastructure.LinkedList;
import com.bookstore.model.User;
import com.bookstore.util.TextFileDatabase;
import com.bookstore.util.TextFileDatabase.FileChangeListener;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

/**
 * Service class for managing users in the system.
 * Enhanced with improved security and user management features.
 */
public class UserService implements FileChangeListener {
    private static final String USERS_FILE = "users.txt";
    
    private LinkedList<User> users;
    private User currentUser;

    /**
     * Constructor to initialize the user service.
     */
    public UserService() {
        users = new LinkedList<>();
        loadUsers();
        TextFileDatabase.addFileChangeListener(USERS_FILE, this);
    }
    
    @Override
    public void onFileChanged(String fileName) {
        if (fileName.equals(USERS_FILE)) {
            loadUsers();
        }
    }
    
    private void loadUsers() {
        List<String> lines = TextFileDatabase.readLines(USERS_FILE);
        users.clear();
        
        for (String line : lines) {
            String[] parts = line.split("\\|");
            if (parts.length >= 7) {
                User user = new User();
                user.setUserId(parts[0]);
                user.setUsername(parts[1]);
                user.setPassword(parts[2]);
                user.setEmail(parts[3]);
                user.setFullName(parts[4]);
                user.setAddress(parts[5]);
                user.setAdmin(Boolean.parseBoolean(parts[6]));
                
                // Parse order IDs if present
                if (parts.length > 7) {
                    String[] orderIds = parts[7].split(",");
                    List<String> orderIdList = new ArrayList<>();
                    for (String orderId : orderIds) {
                        if (!orderId.isEmpty()) {
                            orderIdList.add(orderId);
                        }
                    }
                    user.setOrderIds(orderIdList);
                }
                
                users.add(user);
            }
        }
        
        // If no users were loaded, initialize with sample users
        if (users.isEmpty()) {
            initializeSampleUsers();
        }
    }
    
    private void saveUsers() {
        List<String> lines = users.toList().stream()
            .map(user -> {
                String orderIdsStr = String.join(",", user.getOrderIds());
                return String.format("%s|%s|%s|%s|%s|%s|%s|%s",
                    user.getUserId(),
                    user.getUsername(),
                    user.getPassword(),
                    user.getEmail(),
                    user.getFullName(),
                    user.getAddress(),
                    user.isAdmin(),
                    orderIdsStr);
            })
            .collect(Collectors.toList());
        
        TextFileDatabase.writeLines(USERS_FILE, lines);
    }
    
    /**
     * Registers a new user.
     * @param user The user to register
     * @return true if registration was successful, false if the username already exists
     */
    public boolean registerUser(User user) {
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
     * Removes an order ID from a user's order history.
     * @param userId The ID of the user
     * @param orderId The ID of the order to remove
     * @return true if the user was found and updated, false otherwise
     */
    public boolean removeOrderFromUser(String userId, String orderId) {
        User user = getUserById(userId);
        if (user != null) {
            List<String> orderIds = user.getOrderIds();
            orderIds.remove(orderId);
            user.setOrderIds(orderIds);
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
     * @return true if the user was deleted successfully, false otherwise
     */
    public boolean deleteUser(String userId) {
        try {
            // Find the user in the list
            User userToDelete = null;
            for (User user : users) {
                if (user.getUserId().equals(userId)) {
                    userToDelete = user;
                    break;
                }
            }
            
            if (userToDelete != null) {
                // Remove the user from the list
                users.remove(userToDelete);
                
                // Save the updated user list
                saveUsers();
                
                return true;
            }
            
            return false;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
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
        
        saveUsers();
    }
}
