import java.util.ArrayList;

public class Library {
    private final ArrayList<Book> books = new ArrayList<>();

    public boolean addBook(Book book) {
        if (findBookById(book.getBookId()) != null) {
            System.out.println("Error: A book with this ID already exists.");
            return false;
        }

        books.add(book);
        System.out.println("Book added successfully!");
        return true;
    }


    public void viewBooks() {
        boolean available = false;

        for (Book book : books) {
            if (!book.isIssued()) {
                if (!available) {
                    System.out.println("\n========== AVAILABLE BOOKS ==========");
                    available = true;
                }
                book.displayBook();
            }
        }

        if (!available) {
            System.out.println("No books available in the library.");
        }
    }


    public void searchBook(int bookId) {
        Book book = findBookById(bookId);

        if (book == null) {
            System.out.println("Book not found.");
        } else {
            System.out.println("\n========== BOOK FOUND ==========");
            book.displayBook();
        }
    }

    public void issueBook(int bookId) {
        Book book = findBookById(bookId);

        if (book == null) {
            System.out.println("Book not found.");
        } else if (book.isIssued()) {
            System.out.println("This book has already been issued.");
        } else {
            book.issueBook();
            System.out.println("Book issued successfully!");
        }
    }

    public void returnBook(int bookId) {
        Book book = findBookById(bookId);

        if (book == null) {
            System.out.println("Book not found.");
        } else if (!book.isIssued()) {
            System.out.println("This book is already available.");
        } else {
            book.returnBook();
            System.out.println("Book returned successfully!");
        }
    }

    private Book findBookById(int bookId) {
        for (Book book : books) {
            if (book.getBookId() == bookId) {
                return book;
            }
        }

        return null;
    }
}