package LibraryManagementSystem;

import java.util.*;

public class ReservationService {

    // Stores reservations using reservationId
    private Map<String, Reservation> reservations = new HashMap<>();

    // Maintains a separate waiting queue for each book
    private Map<String, Queue<Reservation>> reservationQueues = new HashMap<>();

    // Reserve a book
    public Reservation reserveBook(Book book, Member member) {

        if (book == null || member == null) {
            throw new IllegalArgumentException("Book and member are required");
        }

        // Create reservation
        Reservation reservation = new Reservation(
                UUID.randomUUID().toString(),
                book,
                member
        );

        // Store reservation
        reservations.put(reservation.getReservationId(), reservation);

        // Get ISBN to identify the book
        String isbn = book.getIsbn();

        // Create queue if it does not already exist
        reservationQueues.putIfAbsent(isbn, new LinkedList<>());

        // Add reservation to the waiting queue
        reservationQueues.get(isbn).offer(reservation);

        return reservation;
    }

    // Find reservation using reservationId
    public Reservation getReservationById(String reservationId) {

        Reservation reservation = reservations.get(reservationId);

        if (reservation == null) {
            throw new RuntimeException("Reservation not found");
        }

        return reservation;
    }

    // Cancel a reservation
    public void cancelReservation(String reservationId) {

        Reservation reservation = getReservationById(reservationId);

        if (reservation.getStatus() == ReservationStatus.COMPLETED) {
            throw new RuntimeException("Reservation already completed");
        }

        if (reservation.getStatus() == ReservationStatus.CANCELLED) {
            throw new RuntimeException("Reservation already cancelled");
        }

        reservation.cancel();

        // Remove from waiting queue
        String isbn = reservation.getBook().getIsbn();

        Queue<Reservation> queue = reservationQueues.get(isbn);

        if (queue != null) {
            queue.remove(reservation);
        }
    }

    // Get reservations for a particular book
    public List<Reservation> getReservations(Book book) {

        if (book == null) {
            throw new IllegalArgumentException("Book cannot be null");
        }

        Queue<Reservation> queue = reservationQueues.get(book.getIsbn());

        if (queue == null) {
            return new ArrayList<>();
        }

        return new ArrayList<>(queue);
    }

    // Process next reservation in the queue
    public Reservation processNextReservation(Book book) {

        if (book == null) {
            throw new IllegalArgumentException("Book cannot be null");
        }

        Queue<Reservation> queue = reservationQueues.get(book.getIsbn());

        if (queue == null || queue.isEmpty()) {
            return null;
        }

        // Get the first reservation
        Reservation reservation = queue.poll();

        // Notify the member
        reservation.markNotified();

        return reservation;
    }
}
