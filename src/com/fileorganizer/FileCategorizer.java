package com.fileorganizer;

import java.io.*;
import java.util.*;

public class FileCategorizer {

    // Method to categorize files by type
    public Map<String, List<File>> categorizeFiles(List<File> files) {
        Map<String, List<File>> categorized = new HashMap<>();

        for (File f : files) {
            String category = getCategory(f);
            categorized.putIfAbsent(category, new ArrayList<>());
            categorized.get(category).add(f);
        }

        return categorized;
    }

    // Helper: Detect file type based on extension
    private String getCategory(File f) {
        String name = f.getName().toLowerCase();

        if (name.endsWith(".jpg") || name.endsWith(".png")) return "Images";
        if (name.endsWith(".mp3") || name.endsWith(".wav")) return "Audio";
        if (name.endsWith(".mp4") || name.endsWith(".mkv")) return "Video";
        if (name.endsWith(".pdf") || name.endsWith(".docx") || name.endsWith(".txt")) return "Documents";
        return "Others";
    }
}
