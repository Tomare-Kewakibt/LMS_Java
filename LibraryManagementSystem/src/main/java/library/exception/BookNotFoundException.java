package library.exception;

/**
 * Exception thrown when a book with a given ISBN is not found.
 */
public class BookNotFoundException extends Exception {
    public BookNotFoundException(String message) {
        super(message);
    }
}
