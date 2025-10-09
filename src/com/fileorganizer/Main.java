package com.fileorganizer;

import java.util.*;
import java.io.*;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("==== Digital File Organizer ====");
        System.out.print("Enter folder path: ");
        String path = scanner.nextLine();

        File directory = new File(path);
        if (!directory.exists() || !directory.isDirectory()) {
            System.out.println("Invalid directory path!");
            return;
        }

        // Step 1: Scan files
        FileScanner fileScanner = new FileScanner();
        List<File> files = fileScanner.scanFiles(directory);

        // Step 2: Categorize
        FileCategorizer categorizer = new FileCategorizer();
        Map<String, List<File>> categorizedFiles = categorizer.categorizeFiles(files);

        // Step 3: Display categorized files
        for (String category : categorizedFiles.keySet()) {
            System.out.println("\nCategory: " + category);
            for (File f : categorizedFiles.get(category)) {
                System.out.println(" - " + f.getName());
            }
        }

        // Step 4: Sort or Search options
        FileSorter sorter = new FileSorter();
        FileSearcher searcher = new FileSearcher();
        FileOperations operations = new FileOperations();

        while (true) {
            System.out.println("\nOptions:");
            System.out.println("1. Sort Files");
            System.out.println("2. Search File");
            System.out.println("3. Move/Delete File");
            System.out.println("4. Exit");
            System.out.print("Enter your choice: ");
            int choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {
                case 1:
                    sorter.sortMenu(files);
                    break;
                case 2:
                    searcher.searchMenu(files);
                    break;
                case 3:
                    operations.manageFilesMenu(files);
                    break;
                case 4:
                    System.out.println("Exiting... Thank you!");
                    return;
                default:
                    System.out.println("Invalid option!");
            }
        }
    }
}
