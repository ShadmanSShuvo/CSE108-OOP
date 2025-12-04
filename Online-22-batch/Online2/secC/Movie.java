public class Movie {
    private String title;
    private String genre;
    private double rating;
    private int totalCopies;
    private int rentedCopies;

    public Movie(String title, String genre, double rating, int totalCopies, int rentedCopies) {
        this.title = title;
        this.genre = genre;
        this.rating = rating;
        this.totalCopies = totalCopies;
        this.rentedCopies = rentedCopies;
    }

    public String getTitle() {
        return title;
    }

    public String getGenre() {
        return genre;
    }

    public double getRating() {
        return rating;
    }

    public int getTotalCopies() {
        return totalCopies;
    }

    public int getRentedCopies() {
        return rentedCopies;
    }

    public int getAvailableCopies() {
        return totalCopies - rentedCopies;
    }

    public boolean rentMovie() {
        if (getAvailableCopies() > 0) {
            rentedCopies++;
            return true;
        }
        return false;
    }

    public String toString() {
        return "Title: " + title + "\n" +
               "Genre: " + genre + "\n" +
               "Rating: " + rating + "\n" +
               "Available Copies: " + getAvailableCopies() + "\n";
    }
}