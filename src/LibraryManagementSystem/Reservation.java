package LibraryManagementSystem;

import java.time.LocalDate;

public class Reservation {

    private String reservationId;
    private Book book;
    private Member member;
    private LocalDate reservationDate;
    private ReservationStatus status;

    public Reservation(String reservationId, Book book, Member member) {
        this.reservationId = reservationId;
        this.book = book;
        this.member = member;
        this.reservationDate = LocalDate.now();
        this.status = ReservationStatus.WAITING;
    }

    public String getReservationId() {
        return reservationId;
    }

    public Book getBook() {
        return book;
    }

    public Member getMember() {
        return member;
    }

    public LocalDate getReservationDate() {
        return reservationDate;
    }

    public ReservationStatus getStatus() {
        return status;
    }

    public void markNotified() {
        this.status = ReservationStatus.NOTIFIED;
    }

    public void complete() {
        this.status = ReservationStatus.COMPLETED;
    }

    public void cancel() {
        this.status = ReservationStatus.CANCELLED;
    }
}
