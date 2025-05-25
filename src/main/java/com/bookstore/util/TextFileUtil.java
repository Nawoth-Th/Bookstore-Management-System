package com.bookstore.util;

import java.io.*;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;

/**
 * Utility class for text file I/O operations.
 */
public class TextFileUtil {
    
    private static final String TEXT_DATA_DIR = "bookstore_data/text";
    
    /**
     * Writes text content to a file.
     * @param content The text content to write
     * @param fileName The name of the file to write to
     * @throws IOException If an I/O error occurs
     */
    public static void writeText(String content, String fileName) throws IOException {
        Path path = Paths.get(getTextDataDirectory(), fileName);
        Path parentDir = path.getParent();
        
        // Create parent directories if they don't exist
        if (parentDir != null && !Files.exists(parentDir)) {
            Files.createDirectories(parentDir);
        }
        
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(path.toFile()))) {
            writer.write(content);
        }
    }
    
    /**
     * Reads text content from a file.
     * @param fileName The name of the file to read from
     * @return The text content read from the file
     * @throws IOException If an I/O error occurs
     */
    public static String readText(String fileName) throws IOException {
        Path path = Paths.get(getTextDataDirectory(), fileName);
        
        if (!Files.exists(path)) {
            return "";
        }
        
        return new String(Files.readAllBytes(path));
    }
    
    /**
     * Writes a list of strings to a file, one per line.
     * @param lines The list of strings to write
     * @param fileName The name of the file to write to
     * @throws IOException If an I/O error occurs
     */
    public static void writeLines(List<String> lines, String fileName) throws IOException {
        Path path = Paths.get(getTextDataDirectory(), fileName);
        Path parentDir = path.getParent();
        
        // Create parent directories if they don't exist
        if (parentDir != null && !Files.exists(parentDir)) {
            Files.createDirectories(parentDir);
        }
        
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(path.toFile()))) {
            for (String line : lines) {
                writer.write(line);
                writer.newLine();
            }
        }
    }
    
    /**
     * Reads lines from a file.
     * @param fileName The name of the file to read from
     * @return The list of lines read from the file
     * @throws IOException If an I/O error occurs
     */
    public static List<String> readLines(String fileName) throws IOException {
        Path path = Paths.get(getTextDataDirectory(), fileName);
        
        if (!Files.exists(path)) {
            return new ArrayList<>();
        }
        
        return Files.readAllLines(path);
    }
    
    /**
     * Gets the absolute path of the text data directory.
     * @return The absolute path of the text data directory
     */
    public static String getTextDataDirectory() {
        // Create a text data directory in the user's home directory
        String userHome = System.getProperty("user.home");
        Path dataDir = Paths.get(userHome, TEXT_DATA_DIR);
        
        // Create the directory if it doesn't exist
        if (!Files.exists(dataDir)) {
            try {
                Files.createDirectories(dataDir);
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
        
        return dataDir.toString();
    }
} 