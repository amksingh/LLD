package controller;

import domain.Book;
import domain.BookCopy;
import service.BorrowService;
import service.LibraryService;
import service.LoanService;
import service.ReservationService;

public class BorrowController {


    private LibraryService libraryService;
    private BorrowService borrowService;
    private LoanService loanService;
    private ReservationService reservationService;

    public BorrowController(BorrowService borrowService, LibraryService libraryService, LoanService loanService, ReservationService reservationService) {
        this.borrowService = borrowService;
        this.libraryService = libraryService;
        this.loanService = loanService;
        this.reservationService = reservationService;
    }

    public  void issueBook(String memberId, String bookIsbn){
        borrowService.issueBook(memberId, bookIsbn);

    }
}
