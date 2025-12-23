package library.app;

import library.Book;
import library.Library;
import java.util.Scanner;
import library.exception.BookNotFoundException;
import library.exception.InvalidInputException;

public class Main {
    private static Scanner scanner = new Scanner(System.in);
    private static Library library = new Library();

    public static void main(String[] args) {
        while (true) {
            try {
                showMenu();
                int choice = getIntInput("Enter your choice: ");
                handleMenuChoice(choice);
            } catch (InvalidInputException e) {
                System.out.println("Input error: " + e.getMessage());
            } catch (BookNotFoundException e) {
                System.out.println("Operation error: " + e.getMessage());
            } catch (Exception e) {
                System.out.println("Unexpected error: " + e.getMessage());
            }
        }
    }

    private static void showMenu() {
        System.out.println("\n=== Library Management System ===");
        System.out.println("1. Add Book");
        System.out.println("2. Display Available Books");
        System.out.println("3. Borrow Book");
        System.out.println("4. Return Book");
        System.out.println("5. Exit");
    }

    private static int getIntInput(String prompt) throws InvalidInputException {
        System.out.print(prompt);
        String input = scanner.nextLine();
        try {
            return Integer.parseInt(input);
        } catch (NumberFormatException e) {
            throw new InvalidInputException("Please enter a valid number.");
        }
    }

    private static void handleMenuChoice(int choice) throws InvalidInputException, BookNotFoundException {
        switch (choice) {
            case 1:
                addBook();
                break;
            case 2:
                library.displayAvailableBooks();
                break;
            case 3:
                borrowBook();
                break;
            case 4:
                returnBook();
                break;
            case 5:
                System.out.println("Exiting the system. Goodbye!");
                scanner.close();
                System.exit(0);
            default:
                throw new InvalidInputException("Invalid menu choice. Please select 1-5.");
        }
    }

    private static void addBook() {
        System.out.print("Enter book title: ");
        String title = scanner.nextLine();

        System.out.print("Enter author name: ");
        String author = scanner.nextLine();

        System.out.print("Enter ISBN: ");
        String ISBN = scanner.nextLine();

        Book book = new Book(title, author, ISBN);
        library.addBook(book);
        System.out.println("Book added successfully.");
    }

    private static void borrowBook() throws BookNotFoundException, InvalidInputException {
        System.out.print("Enter ISBN of the book to borrow: ");
        String ISBN = scanner.nextLine();
        if (ISBN.isEmpty()) {
            throw new InvalidInputException("ISBN cannot be empty.");
        }
        library.borrowBook(ISBN);
        System.out.println("Book borrowed successfully.");
    }

    private static void returnBook() throws BookNotFoundException, InvalidInputException {
        System.out.print("Enter ISBN of the book to return: ");
        String ISBN = scanner.nextLine();
        if (ISBN.isEmpty()) {
            throw new InvalidInputException("ISBN cannot be empty.");
        }
        library.returnBook(ISBN);
        System.out.println("Book returned successfully.");
    }
}
