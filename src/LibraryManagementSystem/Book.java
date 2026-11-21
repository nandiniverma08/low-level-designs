package LibraryManagementSystem;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Book {

    private String isbn;
    private String title;
    private String author;
    private String publisher;

    private List<BookCopy> copies = new ArrayList<>();

    public Book(String isbn, String title, String author, String publisher) {
        this.isbn = isbn;
        this.title = title;
        this.author = author;
        this.publisher = publisher;
    }

    // Getters
    public String getIsbn() {
        return isbn;
    }

    public String getTitle() {
        return title;
    }

    public String getAuthor() {
        return author;
    }

    public String getPublisher() {
        return publisher;
    }

    public List<BookCopy> getCopies() {
        return Collections.unmodifiableList(copies);
    }

    // Add a physical copy of this book
    public void addCopy(BookCopy copy) {

        if (copy == null) {
            throw new IllegalArgumentException("Copy cannot be null");
        }

        copies.add(copy);
    }
}
