package LibraryManagementSystem;

public class Library {

    private BookService bookService;
    private MemberService memberService;
    private LoanService loanService;
    private ReservationService reservationService;
    private FineService fineService;

    public Library() {
        bookService = new BookService();
        memberService = new MemberService();
        loanService = new LoanService();
        reservationService = new ReservationService();
        fineService = new FineService();
    }

    public BookService getBookService() {
        return bookService;
    }

    public MemberService getMemberService() {
        return memberService;
    }

    public LoanService getLoanService() {
        return loanService;
    }

    public ReservationService getReservationService() {
        return reservationService;
    }

    public FineService getFineService() {
        return fineService;
    }

}
