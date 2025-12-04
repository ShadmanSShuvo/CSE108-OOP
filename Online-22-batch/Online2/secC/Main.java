import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        MovieCollection collection = new MovieCollection();

        // Input number of movies
        int n = scanner.nextInt();
        scanner.nextLine(); // Consume newline

        // Input movie details
        for (int i = 0; i < n; i++) {
            boolean validInput = false;
            while (!validInput) {
                String title = scanner.nextLine();
                String genre = scanner.nextLine();
                double rating = scanner.nextDouble();
                int totalCopies = scanner.nextInt();
                int rentedCopies = scanner.nextInt();
                scanner.nextLine(); // Consume newline

                // Validate input
                if (rating < 0 || rating > 10) {
                    System.out.println("Error: Rating must be between 0 and 10. Please enter movie details again.");
                    continue;
                }
                if (rentedCopies > totalCopies || totalCopies < 0 || rentedCopies < 0) {
                    System.out.println("Error: Invalid number of copies. Please enter movie details again.");
                    continue;
                }

                Movie movie = new Movie(title, genre, rating, totalCopies, rentedCopies);
                collection.addMovie(movie);
                validInput = true;
            }
        }

        // Process commands
        while (true) {
            String command = scanner.nextLine();
            if (command.equals("Done")) {
                break;
            }

            if (command.equals("Search")) {
                String title = scanner.nextLine();
                Movie movie = collection.searchMovie(title);
                if (movie != null) {
                    System.out.println(movie);
                } else {
                    System.out.println("Movie not found!\n");
                }
            } else if (command.equals("Rent")) {
                String title = scanner.nextLine();
                boolean success = collection.rentMovie(title);
                if (success) {
                    System.out.println("Movie rented successfully!\n");
                } else {
                    System.out.println("Movie not available or not found!\n");
                }
            }
        }

        scanner.close();
    }
}