import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        if (args.length != 1) {
            System.out.println("Please provide the number of books as a command line argument");
            return;
        }

        int numBooks;
        try {
            numBooks = Integer.parseInt(args[0]);
            if (numBooks <= 0) {
                System.out.println("Number of books must be positive");
                return;
            }
        } catch (NumberFormatException e) {
            System.out.println("Invalid number format");
            return;
        }

        Library library = new Library(numBooks);
        Scanner scanner = new Scanner(System.in);

        for (int i = 0; i < numBooks; i++) {
            System.out.println("Enter details for book " + (i + 1) + ":");
            library.addBook(scanner);
        }

        while (true) {
            System.out.println("\nLibrary Management System");
            System.out.println("1. Search by title");
            System.out.println("2. Display all books");
            System.out.println("3. Exit");
            System.out.println("Enter choice:");

            int choice;
            try {
                choice = scanner.nextInt();
                scanner.nextLine();
            } catch (Exception e) {
                scanner.nextLine();
                System.out.println("Invalid input. Please enter a number.");
                continue;
            }

            switch (choice) {
                case 1:
                    System.out.println("Enter title to search:");
                    String title = scanner.nextLine();
                    library.searchByTitle(title);
                    break;
                case 2:
                    library.displayAllBooks();
                    break;
                case 3:
                    System.out.println("Exiting...");
                    scanner.close();
                    return;
                default:
                    System.out.println("Invalid choice. Please enter 1, 2, or 3.");
            }
        }
    }
}