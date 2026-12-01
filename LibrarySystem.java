import java.util.*;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

public class LibrarySystem {

    private Map<String, Book> books = new HashMap<>();
    private Map<String, Member> members = new HashMap<>();

    private static final int LOAN_PERIOD_DAYS = 14;
    private static final double FINE_PER_DAY = 5.0;

    private Scanner sc = new Scanner(System.in);

    // Add Book
    public void addBook() {
        System.out.print("Enter Title: ");
        String title = sc.nextLine();

        System.out.print("Enter Author: ");
        String author = sc.nextLine();

        System.out.print("Enter ISBN: ");
        String isbn = sc.nextLine();

        if (books.containsKey(isbn)) {
            System.out.println("Book already exists!");
            return;
        }

        Book book = new Book(title, author, isbn);
        books.put(isbn, book);

        System.out.println("Book added successfully!");
    }

    // Add Member
    public void addMember() {
        System.out.print("Enter Member ID: ");
        String id = sc.nextLine();

        System.out.print("Enter Member Name: ");
        String name = sc.nextLine();

        if (members.containsKey(id)) {
            System.out.println("Member already exists!");
            return;
        }

        Member member = new Member(id, name);
        members.put(id, member);

        System.out.println("Member added successfully!");
    }

    // Display Books
    public void displayBooks() {
        if (books.isEmpty()) {
            System.out.println("No books available.");
            return;
        }

        for (Book book : books.values()) {
            System.out.println(book);
        }
    }

    // Search Book
    public void searchBook() {
        System.out.print("Enter title or author: ");
        String keyword = sc.nextLine().toLowerCase();

        boolean found = false;

        for (Book book : books.values()) {
            if (book.getTitle().toLowerCase().contains(keyword)
                    || book.getAuthor().toLowerCase().contains(keyword)) {

                System.out.println(book);
                found = true;
            }
        }

        if (!found) {
            System.out.println("Book not found.");
        }
    }

    // Checkout Book
    public void checkoutBook() {
        System.out.print("Enter ISBN: ");
        String isbn = sc.nextLine();

        System.out.print("Enter Member ID: ");
        String memberId = sc.nextLine();

        Book book = books.get(isbn);
        Member member = members.get(memberId);

        if (book == null) {
            System.out.println("Book not found.");
            return;
        }

        if (member == null) {
            System.out.println("Member not found.");
            return;
        }

        if (!book.isAvailable()) {
            System.out.println("Book is already issued.");
            return;
        }

        LocalDate dueDate =
                LocalDate.now().plusDays(LOAN_PERIOD_DAYS);

        book.checkout(dueDate);

        System.out.println("Book issued successfully!");
        System.out.println("Issued to: " + member.getName());
        System.out.println("Due Date: " + dueDate);
    }

    // Return Book and Calculate Fine
    public void returnBook() {
        System.out.print("Enter ISBN: ");
        String isbn = sc.nextLine();

        Book book = books.get(isbn);

        if (book == null) {
            System.out.println("Book not found.");
            return;
        }

        if (book.isAvailable()) {
            System.out.println("Book was not issued.");
            return;
        }

        LocalDate returnDate = LocalDate.now();
        LocalDate dueDate = book.getDueDate();

        long overdueDays = ChronoUnit.DAYS.between(
                dueDate, returnDate
        );

        double fine = 0;

        if (overdueDays > 0) {
            fine = overdueDays * FINE_PER_DAY;
        }

        book.returnBook();

        System.out.println("Book returned successfully!");
        System.out.println("Return Date: " + returnDate);
        System.out.println("Overdue Days: "
                + Math.max(0, overdueDays));
        System.out.println("Fine Amount: Rs. " + fine);
    }

    // Main Menu
    public void menu() {
        while (true) {
            System.out.println("\n===== DIGITAL LIBRARY SYSTEM =====");
            System.out.println("1. Add Book");
            System.out.println("2. Add Member");
            System.out.println("3. Display Books");
            System.out.println("4. Search Book");
            System.out.println("5. Checkout Book");
            System.out.println("6. Return Book");
            System.out.println("7. Exit");

            System.out.print("Enter your choice: ");

            String choice = sc.nextLine();

            switch (choice) {
                case "1":
                    addBook();
                    break;

                case "2":
                    addMember();
                    break;

                case "3":
                    displayBooks();
                    break;

                case "4":
                    searchBook();
                    break;

                case "5":
                    checkoutBook();
                    break;

                case "6":
                    returnBook();
                    break;

                case "7":
                    System.out.println("Thank you!");
                    return;

                default:
                    System.out.println("Invalid choice!");
            }
        }
    }

    public static void main(String[] args) {
        LibrarySystem library = new LibrarySystem();
        library.menu();
    }
}