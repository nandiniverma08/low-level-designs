package LibraryManagementSystem;

public class BookCopy {

    private String copyId;
    private Book book;
    private BookStatus status;

    public BookCopy(String copyId, Book book) {

        this.copyId = copyId;
        this.book = book;
        this.status = BookStatus.AVAILABLE;
    }

    // Getters
    public String getCopyId() {
        return copyId;
    }

    public Book getBook() {
        return book;
    }

    public BookStatus getStatus() {
        return status;
    }

    // Change copy status when borrowed
    public void markBorrowed() {

        if (status != BookStatus.AVAILABLE) {
            throw new IllegalStateException("Copy is not available");
        }

        this.status = BookStatus.BORROWED;
    }

    // Change copy status when returned
    public void markAvailable() {

        if (status != BookStatus.BORROWED) {
            throw new IllegalStateException("Copy is not currently borrowed");
        }

        this.status = BookStatus.AVAILABLE;
    }
}
