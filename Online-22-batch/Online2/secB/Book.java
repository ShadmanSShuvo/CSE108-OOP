public class Book {
    private String title;
    private String author;
    private String isbn;
    private int totalCopies;
    private int borrowedCopies;

    public Book(String title, String author, String isbn, int totalCopies, int borrowedCopies) {
        this.title = title;
        this.author = author;
        this.isbn = isbn;
        this.totalCopies = totalCopies;
        this.borrowedCopies = borrowedCopies;
    }

    public String getTitle() {
        return title;
    }

    public String getAuthor() {
        return author;
    }

    public String getIsbn() {
        return isbn;
    }

    public int getTotalCopies() {
        return totalCopies;
    }

    public int getBorrowedCopies() {
        return borrowedCopies;
    }

    public int getAvailableCopies() {
        return totalCopies - borrowedCopies;
    }

    public String getAvailabilityStatus() {
        return getAvailableCopies() > 0 ? "Available" : "All copies borrowed";
    }
}