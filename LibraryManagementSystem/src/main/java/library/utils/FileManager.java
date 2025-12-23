package library.utils;

import library.Book;

import java.io.*;
import java.util.ArrayList;

public class FileManager {

    private static final String BOOKS_FILE = "books.txt";

    // Save the list of books to a file
    public static void saveBooks(ArrayList<Book> books) {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(BOOKS_FILE))) {
            for (Book book : books) {
                // Format: title,author,ISBN,available
                String line = book.getTitle() + "," + book.getAuthor() + "," + book.getISBN() + "," + book.isAvailable();
                writer.write(line);
                writer.newLine();
            }
        } catch (IOException e) {
            System.err.println("Error saving books: " + e.getMessage());
        }
    }

    // Load the list of books from a file
    public static ArrayList<Book> loadBooks() {
        ArrayList<Book> books = new ArrayList<>();

        File file = new File(BOOKS_FILE);
        if (!file.exists()) {
            // No file yet, return empty list
            return books;
        }

        try (BufferedReader reader = new BufferedReader(new FileReader(BOOKS_FILE))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] parts = line.split(",", 4); // Expecting 4 parts
                if (parts.length == 4) {
                    String title = parts[0];
                    String author = parts[1];
                    String ISBN = parts[2];
                    boolean available = Boolean.parseBoolean(parts[3]);

                    Book book = new Book(title, author, ISBN);
                    book.setAvailable(available);
                    books.add(book);
                }
            }
        } catch (IOException e) {
            System.err.println("Error loading books: " + e.getMessage());
        }

        return books;
    }
}
