package com.bookstore.util;

import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.util.Base64;

/**
 * Utility class for security-related operations.
 */
public class SecurityUtil {
    
    private static final int SALT_LENGTH = 16;
    
    /**
     * Hashes a password using SHA-256 with a random salt.
     * @param password The password to hash
     * @return The hashed password with salt
     */
    public static String hashPassword(String password) {
        try {
            // Generate a random salt
            SecureRandom random = new SecureRandom();
            byte[] salt = new byte[SALT_LENGTH];
            random.nextBytes(salt);
            
            // Hash the password with the salt
            MessageDigest md = MessageDigest.getInstance("SHA-256");
            md.update(salt);
            byte[] hashedPassword = md.digest(password.getBytes());
            
            // Combine salt and hashed password
            byte[] combined = new byte[salt.length + hashedPassword.length];
            System.arraycopy(salt, 0, combined, 0, salt.length);
            System.arraycopy(hashedPassword, 0, combined, salt.length, hashedPassword.length);
            
            // Encode as Base64 for storage
            return Base64.getEncoder().encodeToString(combined);
        } catch (NoSuchAlgorithmException e) {
            // Fallback to plain text if hashing fails
            e.printStackTrace();
            return password;
        }
    }
    
    /**
     * Verifies a password against a hashed password.
     * @param password The password to verify
     * @param hashedPassword The hashed password to verify against
     * @return true if the password matches, false otherwise
     */
    public static boolean verifyPassword(String password, String hashedPassword) {
        // If the hashed password doesn't look like a proper hash, do a direct comparison
        // This is for backward compatibility with existing users
        if (hashedPassword.length() < SALT_LENGTH * 2) {
            return password.equals(hashedPassword);
        }
        
        try {
            // Decode the combined salt and hash
            byte[] combined = Base64.getDecoder().decode(hashedPassword);
            
            // Extract the salt
            byte[] salt = new byte[SALT_LENGTH];
            System.arraycopy(combined, 0, salt, 0, SALT_LENGTH);
            
            // Hash the password with the extracted salt
            MessageDigest md = MessageDigest.getInstance("SHA-256");
            md.update(salt);
            byte[] hashedInput = md.digest(password.getBytes());
            
            // Compare the hashed input with the stored hash
            for (int i = 0; i < hashedInput.length; i++) {
                if (hashedInput[i] != combined[SALT_LENGTH + i]) {
                    return false;
                }
            }
            
            return true;
        } catch (Exception e) {
            // If verification fails, fall back to direct comparison
            e.printStackTrace();
            return password.equals(hashedPassword);
        }
    }
    
    /**
     * Generates a secure random token.
     * @param length The length of the token
     * @return A secure random token
     */
    public static String generateToken(int length) {
        SecureRandom random = new SecureRandom();
        byte[] bytes = new byte[length];
        random.nextBytes(bytes);
        return Base64.getUrlEncoder().withoutPadding().encodeToString(bytes);
    }
}
