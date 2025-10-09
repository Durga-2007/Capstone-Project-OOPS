package com.fileorganizer;

import java.io.*;
import java.util.*;

public class FileSorter {

    public void sortMenu(List<File> files) {
        Scanner sc = new Scanner(System.in);
        System.out.println("\nSort by:");
        System.out.println("1. Name");
        System.out.println("2. Size");
        System.out.println("3. Last Modified Date");
        System.out.print("Enter choice: ");
        int ch = sc.nextInt();

        switch (ch) {
            case 1:
                files.sort(Comparator.comparing(File::getName));
                break;
            case 2:
                files.sort(Comparator.comparingLong(File::length));
                break;
            case 3:
                files.sort(Comparator.comparingLong(File::lastModified));
                break;
            default:
                System.out.println("Invalid choice!");
                return;
        }

        System.out.println("Files sorted successfully!\n");
        for (File f : files) {
            System.out.println(f.getName());
        }
    }
}
