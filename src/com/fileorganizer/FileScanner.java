package com.fileorganizer;

import java.io.*;
import java.util.*;

public class FileScanner {

    // Method to scan folder and collect all files
    public List<File> scanFiles(File directory) {
        List<File> files = new ArrayList<>();
        scanRecursive(directory, files);
        System.out.println("Total files found: " + files.size());
        return files;
    }

    // Recursive helper function
    private void scanRecursive(File dir, List<File> files) {
        File[] list = dir.listFiles();
        if (list == null) return;

        for (File f : list) {
            if (f.isFile()) {
                files.add(f);
            } else if (f.isDirectory()) {
                scanRecursive(f, files);
            }
        }
    }
}
