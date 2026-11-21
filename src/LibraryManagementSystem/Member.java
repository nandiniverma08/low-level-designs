package LibraryManagementSystem;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Member {

    private String memberId;
    private String name;
    private String email;
    private MemberStatus status;

    private List<Loan> borrowedLoans = new ArrayList<>();

    private static final int MAX_BORROW_LIMIT = 5;

    public Member(String memberId, String name, String email) {
        this.memberId = memberId;
        this.name = name;
        this.email = email;
        this.status = MemberStatus.ACTIVE;
    }

    // Getters
    public String getMemberId() {
        return memberId;
    }

    public String getName() {
        return name;
    }

    public String getEmail() {
        return email;
    }

    public MemberStatus getStatus() {
        return status;
    }

    // Check whether member is active
    public boolean isActive() {
        return status == MemberStatus.ACTIVE;
    }

    // Check whether member can borrow another book
    public boolean canBorrow() {
        return isActive() && borrowedLoans.size() < MAX_BORROW_LIMIT;
    }

    // Add a loan to member's active loans
    public void addLoan(Loan loan) {
        borrowedLoans.add(loan);
    }

    // Remove loan when book is returned
    public void removeLoan(Loan loan) {
        borrowedLoans.remove(loan);
    }

    // Return active loans list
    public List<Loan> getBorrowedLoans() {
        return Collections.unmodifiableList(borrowedLoans);
    }

    // Deactivate member
    public void deactivate() {
        this.status = MemberStatus.INACTIVE;
    }
}
