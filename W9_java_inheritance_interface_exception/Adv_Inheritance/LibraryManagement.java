abstract class LibraryItem {
    String title;
    String itemId;
    boolean isCheckedOut;

    LibraryItem(String title, String itemId) {
        this.title = title;
        this.itemId = itemId;
        this.isCheckedOut = false;
    }

    abstract double calculateFine(int daysOverdue);

    void checkOut() {
        if(isCheckedOut) {
            System.out.println("Item is already checked out.");
            return;
        }
        isCheckedOut = true; // Placeholder: Add validation
    }

    void returnItem() {
        if(isCheckedOut) {
            System.out.println("Item returned: " + title);
        } else {
            System.out.println("Item was not checked out.");
            return;
        }
        isCheckedOut = false; // Placeholder: Add logic
    }
}

class Book extends LibraryItem {
    String author;

    Book(String title, String itemId, String author) {
        super(title, itemId);
        this.author = author;
    }

    @Override
    double calculateFine(int daysOverdue) {
        return daysOverdue*1.0; // Placeholder: Implement fine calculation
    }
}

class DVD extends LibraryItem {
    String director;

    DVD(String title, String itemId, String director) {
        super(title, itemId);
        this.director = director;
    }

    @Override
    double calculateFine(int daysOverdue) {
        return daysOverdue*2.0; // Placeholder: Implement fine calculation
    }
}

class Library {
    LibraryItem[] items;
    int itemCount;

    Library(int capacity) {
        items = new LibraryItem[capacity];
        itemCount = 0;
    }

    void addItem(LibraryItem item) {
        // Placeholder: Implement adding item to library
        if(itemCount < items.length) {
            items[itemCount++] = item;
        } else {
            System.out.println("Library is full, cannot add more items.");
        }
    }

    void checkOutItem(String itemId) {
        // Placeholder: Implement check-out logic
        for (LibraryItem item : items) {
            if (item != null && item.itemId.equals(itemId) && !item.isCheckedOut) {
                item.checkOut();
                System.out.println("Checked out: " + item.title);
                return;
            }
        }
    }

    void returnItem(String itemId, int daysOverdue) {
        // Placeholder: Implement return logic with fine calculation
        for (LibraryItem item : items) {
            if (item != null && item.itemId.equals(itemId) && item.isCheckedOut) {
                item.returnItem();
                double fine = item.calculateFine(daysOverdue);
                System.out.println("Returned: " + item.title + ", Fine: $" + fine);
                return;
            }
        }
    }
}

public class LibraryManagement {
    public static void main(String[] args) {
        Library library = new Library(10);
        // Placeholder: Add demo code to test functionality
        Book book1 = new Book("Effective Java", "B001", "Joshua Bloch");
        DVD dvd1 = new DVD("Inception", "D001", "Christopher Nolan");
        library.addItem(book1);
        library.addItem(dvd1);
        library.checkOutItem("B001");
        library.returnItem("B001", 3); // Assume 3 days overdue
        library.checkOutItem("D001");
        library.returnItem("D001", 1); // Assume 1 day overdue
        library.checkOutItem("B002"); // Attempt to check out a non-existent item
        library.returnItem("B002", 2); // Attempt to return a non-existent item
        // Output the final state of the library
        System.out.println("Library items:");
        for (LibraryItem item : library.items) {
            if (item != null) {
                System.out.println("Title: " + item.title + ", Item ID: " + item.itemId + ", Checked Out: " + item.isCheckedOut);
            }
        }
    }
}