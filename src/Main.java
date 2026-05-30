import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
import java.util.Iterator;

/**
 * Represents a single book in the library.
 * Each book has a title and an author.
 */
class Book {
    private String title;
    private String author;

    /**
     * Constructor for the Book class.
     * @param title The title of the book.
     * @param author The author of the book.
     */
    public Book(String title, String author) {
        this.title = title;
        this.author = author;
    }

    /**
     * Get the title of the book.
     * @return The title of the book.
     */
    public String getTitle() {
        return title;
    }

    /**
     * Get the author of the book.
     * @return The author of the book.
     */
    public String getAuthor() {
        return author;
    }

    /**
     * Provides a string representation of the Book object.
     * @return A formatted string showing the book's title and author.
     */
    @Override
    public String toString() {
        return "Title: \"" + title + "\", Author: " + author;
    }

    /**
     * Compares this Book object to another object for equality.
     * Books are considered equal if their titles and authors are the same (case-insensitive).
     * @param obj The object to compare with.
     * @return true if the objects are equal, false otherwise.
     */
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Book book = (Book) obj;
        return title.equalsIgnoreCase(book.title) &&
                author.equalsIgnoreCase(book.author);
    }

    /**
     * Returns a hash code value for the book.
     * This is consistent with the equals method.
     * @return A hash code for this book.
     */
    @Override
    public int hashCode() {
        return (title.toLowerCase() + author.toLowerCase()).hashCode();
    }
}

/**
 * Manages the collection of books in the central library.
 * Provides methods to add, issue, and display books.
 */
class Library {
    private List<Book> books; // Using ArrayList to store books

    /**
     * Constructor for the Library class.
     * Initializes the list of books.
     */
    public Library() {
        books = new ArrayList<>();
    }

    /**
     * Adds a book to the central library collection.
     * Checks if a book with the same title and author already exists before adding.
     * @param book The Book object to be added.
     */
    public void addBook(Book book) {
        // Check if a book with the same title and author already exists
        for (Book existingBook : books) {
            if (existingBook.getTitle().equalsIgnoreCase(book.getTitle()) &&
                    existingBook.getAuthor().equalsIgnoreCase(book.getAuthor())) {
                System.out.println("Error: The book \"" + book.getTitle() + "\" by " + book.getAuthor() + " already exists in the library.");
                return;
            }
        }
        books.add(book);
        System.out.println("Book added: \"" + book.getTitle() + "\" by " + book.getAuthor() + " has been added to the central library.");
    }

    /**
     * Issues (removes) a book from the central library collection based on its title and author.
     * @param title The title of the book to be issued.
     * @param author The author of the book to be issued.
     * @return The Book object that was issued, or null if the book was not found.
     */
    public Book issueBook(String title, String author) {
        Iterator<Book> iterator = books.iterator();
        while (iterator.hasNext()) {
            Book book = iterator.next();
            if (book.getTitle().equalsIgnoreCase(title) && book.getAuthor().equalsIgnoreCase(author)) {
                iterator.remove(); // Remove the book safely using iterator
                System.out.println("Book issued: \"" + book.getTitle() + "\" by " + book.getAuthor() + " has been removed from the central library.");
                return book;
            }
        }
        System.out.println("Error: Book \"" + title + "\" by " + author + " not found in the central library.");
        return null; // Book not found
    }

    /**
     * Displays all books currently available in the central library.
     */
    public void displayAllBooks() {
        if (books.isEmpty()) {
            System.out.println("The central library currently has no books.");
            return;
        }
        System.out.println("\n--- Books in Central Library ---");
        for (Book book : books) {
            System.out.println("- " + book);
        }
        System.out.println("--------------------------------\n");
    }
}

/**
 * Main class to run the Central Library application.
 * Contains the main method and handles user interaction.
 */
class CentralLibraryApp {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in); // Scanner for user input
        Library centralLibrary = new Library(); // Create a new Library instance

        // Initialize the central library with 7 predefined books
        centralLibrary.addBook(new Book("To Kill a Mockingbird", "Harper Lee"));
        centralLibrary.addBook(new Book("The Great Gatsby", "F. Scott Fitzgerald"));
        centralLibrary.addBook(new Book("Pride and Prejudice", "Jane Austen"));
        centralLibrary.addBook(new Book("Dune", "Frank Herbert"));
        centralLibrary.addBook(new Book("Sapiens: A Brief History of Humankind", "Yuval Noah Harari"));

        int choice; // Variable to store user's menu choice

        // Main loop for the library application menu
        do {
            System.out.println("\n--- Central Library Menu ---");
            System.out.println("1. Display All Books");
            System.out.println("2. Issue a Book");
            System.out.println("3. Add a Book");
            System.out.println("4. Exit");
            System.out.print("Enter your choice: ");

            // Input validation for menu choice
            while (!scanner.hasNextInt()) {
                System.out.println("Invalid input. Please enter a number between 1 and 4.");
                scanner.next(); // Consume the invalid input
                System.out.print("Enter your choice: ");
            }
            choice = scanner.nextInt(); // Read user's choice
            scanner.nextLine(); // Consume newline left-over

            // Perform actions based on user's choice
            switch (choice) {
                case 1:
                    centralLibrary.displayAllBooks();
                    break;
                case 2:
                    System.out.print("Enter the title of the book to issue: ");
                    String issueTitle = scanner.nextLine();
                    System.out.print("Enter the author of the book to issue: ");
                    String issueAuthor = scanner.nextLine();
                    centralLibrary.issueBook(issueTitle, issueAuthor);
                    break;
                case 3:
                    System.out.print("Enter the title of the new book: ");
                    String newTitle = scanner.nextLine();
                    System.out.print("Enter the author of the new book: ");
                    String newAuthor = scanner.nextLine();
                    centralLibrary.addBook(new Book(newTitle, newAuthor));
                    break;
                case 4:
                    System.out.println("Exiting Central Library application. Goodbye!");
                    break;
                default:
                    System.out.println("Invalid choice. Please enter a number between 1 and 4.");
            }
        } while (choice != 4); // Continue loop until user chooses to exit

        scanner.close(); // Close the scanner to release resources
    }
}