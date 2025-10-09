package com.fileorganizer;

import java.io.*;
import java.nio.file.*;
import java.util.*;

public class FileOperations {

    public void manageFilesMenu(List<File> files) {
        Scanner sc = new Scanner(System.in);
        System.out.println("\n1. Move File");
        System.out.println("2. Delete File");
        System.out.print("Enter your choice: ");
        int ch = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter file name to process: ");
        String name = sc.nextLine();
        File target = null;

        for (File f : files) {
            if (f.getName().equalsIgnoreCase(name)) {
                target = f;
                break;
            }
        }

        if (target == null) {
            System.out.println("File not found!");
            return;
        }

        try {
            if (ch == 1) {
                System.out.print("Enter destination folder path: ");
                String destPath = sc.nextLine();
                Files.move(target.toPath(), Paths.get(destPath, target.getName()), StandardCopyOption.REPLACE_EXISTING);
                System.out.println("File moved successfully!");
            } else if (ch == 2) {
                if (target.delete()) {
                    System.out.println("File deleted successfully!");
                } else {
                    System.out.println("Failed to delete file.");
                }
            } else {
                System.out.println("Invalid choice!");
            }
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
