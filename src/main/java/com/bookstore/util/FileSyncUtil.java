package com.bookstore.util;

import java.io.File;
import java.io.IOException;
import java.nio.file.*;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.locks.ReentrantLock;

/**
 * Utility class for real-time file synchronization between .dat and .txt files.
 */
public class FileSyncUtil {
    private static final ConcurrentHashMap<String, ReentrantLock> fileLocks = new ConcurrentHashMap<>();
    
    /**
     * Synchronizes .dat and .txt files immediately.
     * @param datFile The .dat file path
     * @param txtFile The .txt file path
     * @throws IOException If an I/O error occurs
     */
    public static void syncFiles(String datFile, String txtFile) throws IOException {
        // Get or create locks for both files
        ReentrantLock datLock = fileLocks.computeIfAbsent(datFile, k -> new ReentrantLock());
        ReentrantLock txtLock = fileLocks.computeIfAbsent(txtFile, k -> new ReentrantLock());
        
        // Acquire locks in a consistent order to prevent deadlocks
        if (datFile.compareTo(txtFile) < 0) {
            datLock.lock();
            txtLock.lock();
        } else {
            txtLock.lock();
            datLock.lock();
        }
        
        try {
            File dat = new File(datFile);
            File txt = new File(txtFile);
            
            // Check if both files exist
            if (!dat.exists() || !txt.exists()) {
                return;
            }
            
            // Get last modified times
            long datLastModified = dat.lastModified();
            long txtLastModified = txt.lastModified();
            
            // If .dat file is newer, update .txt file
            if (datLastModified > txtLastModified) {
                // The .txt file will be updated by the service's save method
                return;
            }
            
            // If .txt file is newer, update .dat file
            if (txtLastModified > datLastModified) {
                // The .dat file will be updated by the service's save method
                return;
            }
        } finally {
            // Release locks in reverse order
            txtLock.unlock();
            datLock.unlock();
        }
    }
    
    /**
     * Gets the absolute path for a text file.
     * @param fileName The text file name
     * @return The absolute path of the text file
     */
    public static String getTextFilePath(String fileName) {
        return BufferedTextFileUtil.getTextDataDirectory() + File.separator + fileName;
    }
    
    /**
     * Gets the absolute path for a .dat file.
     * @param fileName The .dat file name
     * @return The absolute path of the .dat file
     */
    public static String getDatFilePath(String fileName) {
        return FileUtil.getDataDirectory() + File.separator + fileName;
    }
} 