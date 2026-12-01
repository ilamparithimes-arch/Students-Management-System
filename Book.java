import java.time.LocalDate;

public class Book {
    private String title;
    private String author;
    private String isbn;
    private boolean available;
    private LocalDate dueDate;

    public Book(String title, String author, String isbn) {
        this.title = title;
        this.author = author;
        this.isbn = isbn;
        this.available = true;
        this.dueDate = null;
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

    public boolean isAvailable() {
        return available;
    }

    public LocalDate getDueDate() {
        return dueDate;
    }

    public void checkout(LocalDate dueDate) {
        this.available = false;
        this.dueDate = dueDate;
    }

    public void returnBook() {
        this.available = true;
        this.dueDate = null;
    }

    @Override
    public String toString() {
        return "Title: " + title
                + ", Author: " + author
                + ", ISBN: " + isbn
                + ", Status: "
                + (available ? "Available" : "Issued")
                + (dueDate != null
                    ? ", Due Date: " + dueDate : "");
    }
}