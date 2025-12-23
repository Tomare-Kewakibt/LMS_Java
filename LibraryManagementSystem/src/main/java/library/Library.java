package library;


import library.utils.FileManager;
import java.util.ArrayList;
import library.exception.BookNotFoundException;

public class Library {
    private ArrayList<Book> books;

    public Library() {
        books = FileManager.loadBooks();
    }

    public void addBook(Book book) {
        books.add(book);
        FileManager.saveBooks(books);
    }

    public void displayAvailableBooks() {
        boolean found = false;
        for (Book book : books) {
            if (book.isAvailable()) {
                System.out.println(book);
                found = true;
            }
        }
        if (!found) {
            System.out.println("No available books at the moment.");
        }
    }

    public void borrowBook(String ISBN) throws BookNotFoundException {
        for (Book book : books) {
            if (book.getISBN().equals(ISBN)) {
                if (book.isAvailable()) {
                    book.setAvailable(false);
                    FileManager.saveBooks(books);
                    return;
                } else {
                    throw new BookNotFoundException("Book with ISBN " + ISBN + " is currently not available.");
                }
            }
        }
        throw new BookNotFoundException("Book with ISBN " + ISBN + " not found.");
    }

    public void returnBook(String ISBN) throws BookNotFoundException {
        for (Book book : books) {
            if (book.getISBN().equals(ISBN)) {
                if (!book.isAvailable()) {
                    book.setAvailable(true);
                    FileManager.saveBooks(books);
                    return;
                } else {
                    throw new BookNotFoundException("Book with ISBN " + ISBN + " was not borrowed.");
                }
            }
        }
        throw new BookNotFoundException("Book with ISBN " + ISBN + " not found.");
    }
}
