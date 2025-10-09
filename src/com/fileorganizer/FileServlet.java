package com.fileorganizer;

import java.io.*;
import java.util.*;
import jakarta.servlet.*;
import jakarta.servlet.http.*;

public class FileServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException {
        res.setContentType("text/html");
        PrintWriter out = res.getWriter();

        String folderPath = req.getParameter("folderPath");
        String action = req.getParameter("action");

        File dir = new File(folderPath);
        if (!dir.exists() || !dir.isDirectory()) {
            out.println("<h4 class='text-danger'>Invalid folder path!</h4>");
            return;
        }

        FileScanner scanner = new FileScanner();
        List<File> files = scanner.scanFiles(dir);

        if (action.equals("scan")) {
            displayFiles(out, files, "Scanned Files");
        } else if (action.equals("sort")) {
            files.sort(Comparator.comparing(File::getName));
            displayFiles(out, files, "Sorted Files");
        } else if (action.equals("search")) {
            String keyword = req.getParameter("keyword");
            List<File> result = new ArrayList<>();
            for (File f : files) {
                if (f.getName().toLowerCase().contains(keyword.toLowerCase())) {
                    result.add(f);
                }
            }
            displayFiles(out, result, "Search Results");
        }
    }

    private void displayFiles(PrintWriter out, List<File> files, String title) {
        out.println("<h3>" + title + "</h3>");
        out.println("<table class='table table-striped mt-3'>");
        out.println("<tr><th>Name</th><th>Size (KB)</th><th>Last Modified</th></tr>");
        for (File f : files) {
            out.println("<tr>");
            out.println("<td>" + f.getName() + "</td>");
            out.println("<td>" + (f.length() / 1024) + "</td>");
            out.println("<td>" + new Date(f.lastModified()) + "</td>");
            out.println("</tr>");
        }
        out.println("</table>");
    }
}
