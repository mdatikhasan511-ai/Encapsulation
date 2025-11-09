public class Book {
    private String title;
    private String author;
    private double price;

    public Book(String title, String author, double price) {
        this.title = title;
        this.author = author;
        this.price = price;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getAuthor() {
        return author;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        if (price >= 0) {
            this.price = price;
        } else {
            System.out.println("Price cannot be negative.");
        }
    }

    public void applyDiscount(double percentage) {
        if (percentage >= 0 && percentage <= 100) {
            price -= (price * percentage / 100);
        } else {
            System.out.println("Discount must be between 0% and 100%.");
        }
    }

    public void displayDetails() {
        System.out.println("Title: " + title);
        System.out.println("Author: " + author);
        System.out.println("Price: $" + price);
    }

    public static void main(String[] args) {
        Book book = new Book("Java Programming", "Alice Smith", 50.0);
        System.out.println("Initial Book Details:");
        book.displayDetails();

        book.applyDiscount(10);
        System.out.println("\nAfter Applying 10% Discount:");
        book.displayDetails();

        book.setTitle("Advanced Java");
        book.setAuthor("Bob Johnson");
        book.setPrice(60.0);
        System.out.println("\nUpdated Book Details:");
        book.displayDetails();
    }
}