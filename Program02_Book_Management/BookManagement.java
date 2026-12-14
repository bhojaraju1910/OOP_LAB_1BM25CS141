class Book {
    int bookId;
    String title;
    String author;
    double price;
    static int totalBooks = 0;

    Book(int bookId, String title, String author, double price) {
        this.bookId = bookId;
        this.title = title;
        this.author = author;
        this.price = price;
        totalBooks++;
    }

    void display() {
        System.out.println("ID: " + bookId + ", Title: " + title
                + ", Author: " + author + ", Price: Rs. " + price);
    }

    boolean search(int id) {
        return bookId == id;
    }

    boolean search(String name) {
        return title.equalsIgnoreCase(name);
    }

    Book costlier(Book other) {
        return (this.price >= other.price) ? this : other;
    }
}

public class BookManagement {
    public static void main(String[] args) {
        Book b1 = new Book(201, "Effective Java", "Joshua Bloch", 750);
        Book b2 = new Book(202, "Head First Java", "Kathy Sierra", 620);
        Book b3 = new Book(203, "Clean Code", "Robert Martin", 520);
        Book[] books = {b1, b2, b3};

        System.out.println("--- Book Details ---");
        for (Book b : books) {
            b.display();
        }

        System.out.println("\n--- Search by Book ID: 202 ---");
        for (Book b : books) {
            if (b.search(202)) {
                b.display();
            }
        }

        System.out.println("\n--- Search by Title: Clean Code ---");
        for (Book b : books) {
            if (b.search("Clean Code")) {
                b.display();
            }
        }

        System.out.println("\n--- Costlier of Book 201 and Book 202 ---");
        b1.costlier(b2).display();

        System.out.println("\nTotal books created: " + Book.totalBooks);
    }
}
