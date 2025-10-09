package com.fileorganizer;

import java.io.*;
import java.util.*;

public class FileSearcher {

    public void searchMenu(List<File> files) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter keyword to search: ");
        String keyword = sc.nextLine().toLowerCase();

        System.out.println("\nSearch Results:");
        boolean found = false;
        for (File f : files) {
            if (f.getName().toLowerCase().contains(keyword)) {
                System.out.println(" - " + f.getName());
                found = true;
            }
        }

        if (!found) System.out.println("No matching files found!");
    }
}
