import java.util.Scanner;

public class Library {
    private Book[] books;
    private int bookCount;

    public Library(int size) {
        books = new Book[size];
        bookCount = 0;
    }

    public boolean isIsbnUnique(String isbn) {
        for (int i = 0; i < bookCount; i++) {
            if (books[i].getIsbn().equals(isbn)) {
                return false;
            }
        }
        return true;
    }

    public void addBook(Scanner scanner) {
        while (true) {
            System.out.println("Enter book title:");
            String title = scanner.nextLine();
            System.out.println("Enter author name:");
            String author = scanner.nextLine();
            System.out.println("Enter ISBN:");
            String isbn = scanner.nextLine();

            if (!isIsbnUnique(isbn)) {
                System.out.println("Error: ISBN already exists. Please enter details again.");
                continue;
            }

            System.out.println("Enter total copies:");
            int totalCopies = scanner.nextInt();
            System.out.println("Enter borrowed copies:");
            int borrowedCopies = scanner.nextInt();
            scanner.nextLine();

            if (borrowedCopies > totalCopies) {
                System.out.println("Error: Borrowed copies cannot exceed total copies. Please enter details again.");
                continue;
            }

            books[bookCount] = new Book(title, author, isbn, totalCopies, borrowedCopies);
            bookCount++;
            break;
        }
    }

    public void searchByTitle(String title) {
        boolean found = false;
        for (int i = 0; i < bookCount; i++) {
            if (books[i].getTitle().toLowerCase().contains(title.toLowerCase())) {
                displayBookDetails(books[i]);
                found = true;
            }
        }
        if (!found) {
            System.out.println("No books found with title containing: " + title);
        }
    }

    public void displayAllBooks() {
        if (bookCount == 0) {
            System.out.println("No books in library");
            return;
        }
        for (int i = 0; i < bookCount; i++) {
            displayBookDetails(books[i]);
        }
    }

    private void displayBookDetails(Book book) {
        System.out.println("Title: " + book.getTitle());
        System.out.println("Author: " + book.getAuthor());
        System.out.println("ISBN: " + book.getIsbn());
        System.out.println("Total Copies: " + book.getTotalCopies());
        System.out.println("Borrowed Copies: " + book.getBorrowedCopies());
        System.out.println("Available Copies: " + book.getAvailableCopies());
        System.out.println("Status: " + book.getAvailabilityStatus());
        System.out.println();
    }
}