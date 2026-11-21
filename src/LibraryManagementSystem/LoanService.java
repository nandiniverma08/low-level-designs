package LibraryManagementSystem;

import java.util.*;

public class LoanService {

    // Stores all loan records using loanId as the key
    private Map<String, Loan> loans = new HashMap<>();

    // Borrow a book copy
    public Loan borrowBook(Member member, BookCopy copy) {

        if (member == null || copy == null) {
            throw new IllegalArgumentException("Member and copy are required");
        }

        // Check member eligibility
        if (!member.canBorrow()) {
            throw new RuntimeException("Member cannot borrow books");
        }

        // Check copy availability
        if (copy.getStatus() != BookStatus.AVAILABLE) {
            throw new RuntimeException("Book copy is not available");
        }

        // Create a new loan
        Loan loan = new Loan(
                UUID.randomUUID().toString(),
                copy,
                member
        );

        // Update copy status
        copy.markBorrowed();

        // Add loan to member's active loans
        member.addLoan(loan);

        // Store loan record
        loans.put(loan.getLoanId(), loan);

        return loan;
    }

    // Return a borrowed book
    public Loan returnBook(String loanId) {

        Loan loan = getLoanById(loanId);

        if (loan.getReturnDate() != null) {
            throw new RuntimeException("Book already returned");
        }

        // Record return date
        loan.markReturned();

        // Make copy available again
        loan.getBookCopy().markAvailable();

        // Remove from member's active loans
        loan.getMember().removeLoan(loan);

        return loan;
    }

    // Get all active loans of a member
    public List<Loan> getActiveLoans(Member member) {

        if (member == null) {
            throw new IllegalArgumentException("Member cannot be null");
        }

        return new ArrayList<>(member.getBorrowedLoans());
    }

    // Find loan using loanId
    public Loan getLoanById(String loanId) {

        Loan loan = loans.get(loanId);

        if (loan == null) {
            throw new RuntimeException("Loan not found");
        }

        return loan;
    }
}
