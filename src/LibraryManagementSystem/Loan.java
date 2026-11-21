package LibraryManagementSystem;

import java.time.LocalDate;

public class Loan {

    private String loanId;
    private BookCopy bookCopy;
    private Member member;

    private LocalDate borrowDate;
    private LocalDate dueDate;
    private LocalDate returnDate;

    public Loan(String loanId, BookCopy bookCopy, Member member) {
        this.loanId = loanId;
        this.bookCopy = bookCopy;
        this.member = member;

        this.borrowDate = LocalDate.now();
        this.dueDate = borrowDate.plusDays(14);
    }

    // Getters
    public String getLoanId() {
        return loanId;
    }

    public BookCopy getBookCopy() {
        return bookCopy;
    }

    public Member getMember() {
        return member;
    }

    public LocalDate getBorrowDate() {
        return borrowDate;
    }

    public LocalDate getDueDate() {
        return dueDate;
    }

    public LocalDate getReturnDate() {
        return returnDate;
    }

    // Mark loan as returned
    public void markReturned() {
        this.returnDate = LocalDate.now();
    }
}
