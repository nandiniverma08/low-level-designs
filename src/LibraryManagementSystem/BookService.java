package LibraryManagementSystem;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class BookService {
    // Stores all books using ISBN as the key
    private Map<String, Book> books = new HashMap<>();

    // Add a new book
    public void addBook(Book book) {

        if (book == null) {
            throw new IllegalArgumentException("Book cannot be null");
        }

        if (books.containsKey(book.getIsbn())) {
            throw new RuntimeException("Book already exists");
        }

        books.put(book.getIsbn(), book);
    }

    // Search book using ISBN
    public Book searchBook(String isbn) {

        Book book = books.get(isbn);

        if (book == null) {
            throw new RuntimeException("Book not found");
        }

        return book;
    }

    // Add a physical copy to an existing book
    public void addBookCopy(String isbn, BookCopy copy) {

        Book book = searchBook(isbn);

        if (copy == null) {
            throw new IllegalArgumentException("Copy cannot be null");
        }

        book.addCopy(copy);
    }

    // Get all available copies of a book
    public List<BookCopy> getAvailableCopies(String isbn) {

        Book book = searchBook(isbn);

        List<BookCopy> availableCopies = new ArrayList<>();

        for (BookCopy copy : book.getCopies()) {

            if (copy.getStatus() == BookStatus.AVAILABLE) {
                availableCopies.add(copy);
            }
        }

        return availableCopies;
    }

    // Get all books
    public List<Book> getAllBooks() {
        return new ArrayList<>(books.values());
    }

}
