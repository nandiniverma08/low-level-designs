package LibraryManagementSystem;

import java.time.temporal.ChronoUnit;
import java.util.*;

public class FineService {

    private Map<String, Fine> fines = new HashMap<>();

    private static final double FINE_PER_DAY = 5.0;

    // Calculate fine for a returned loan
    public double calculateFine(Loan loan) {

        if (loan == null) {
            throw new IllegalArgumentException("Loan cannot be null");
        }

        if (loan.getReturnDate() == null) {
            throw new RuntimeException("Book has not been returned yet");
        }

        long overdueDays = ChronoUnit.DAYS.between(
                loan.getDueDate(),
                loan.getReturnDate()
        );

        if (overdueDays <= 0) {
            return 0;
        }

        return overdueDays * FINE_PER_DAY;
    }

    // Create and store fine
    public Fine createFine(Loan loan) {

        double amount = calculateFine(loan);

        if (amount <= 0) {
            throw new RuntimeException("No fine applicable");
        }

        Fine fine = new Fine(
                UUID.randomUUID().toString(),
                loan,
                amount
        );

        fines.put(fine.getFineId(), fine);

        return fine;
    }

    // Record fine payment
    public void recordPayment(String fineId) {

        Fine fine = getFineById(fineId);

        if (fine.isPaid()) {
            throw new RuntimeException("Fine already paid");
        }

        fine.markAsPaid();
    }

    // Get fine by ID
    public Fine getFineById(String fineId) {

        Fine fine = fines.get(fineId);

        if (fine == null) {
            throw new RuntimeException("Fine not found");
        }

        return fine;
    }

    // Get outstanding fines for a member
    public List<Fine> getOutstandingFines(Member member) {

        if (member == null) {
            throw new IllegalArgumentException("Member cannot be null");
        }

        List<Fine> outstandingFines = new ArrayList<>();

        for (Fine fine : fines.values()) {

            if (fine.getLoan().getMember().equals(member)
                    && !fine.isPaid()) {

                outstandingFines.add(fine);
            }
        }

        return outstandingFines;
    }

}
