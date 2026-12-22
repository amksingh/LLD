package service;

import domain.*;

import java.time.LocalDateTime;
import java.util.UUID;

public class BorrowService {
    private LibraryService libraryService;
    private ReservationService reservationService;
    private LoanService loanService;

    public BorrowService(LibraryService libraryService, LoanService loanService, ReservationService reservationService) {
        this.libraryService = libraryService;
        this.loanService = loanService;
        this.reservationService = reservationService;
    }

    public synchronized void issueBook(UUID memberId, UUID bookIstb) {
        boolean canIssueTheBook = loanService.isMemberEligible(memberId);
        if (!canIssueTheBook) {
            System.out.println("Member has already reached the limit and he could not issue the book");
            return;
        }
        Book book = libraryService.getBookDetails(bookIstb);
        if (book == null) {
            System.out.println("The requested book is not present in the catalog");
            return;
        }
        BookCopy copies = book.getAvailableCopy();
        if (copies == null) {
            System.out.println("Currently all the copies are been issued adding the request in the waiting list");
            BorrowRequest request = reservationService.createBorrowRequest(book, memberId);
        } else {


            copies.setBookStatus(BookStatus.ISSUED);
            Loan loan = loanService.createLoan(copies, memberId);
            System.out.println("book is successfully issued with the id " + loan.getMemberId());

        }
    }

    public  void returnBook(UUID memberId, BookCopy copy){
        System.out.println("Returning the book with the barcode "+copy.getBarcode());
        BookCopy bookCopy = libraryService.getBookCopy(copy.getBarcode());
        if(bookCopy == null){
            System.out.println("This book copy is not being issued by the library");
            return;
        }
        Book book = bookCopy.getBook();
        reservationService.checkActiveBorrowRequest(book, bookCopy);
        loanService.updateLoanStatus(memberId, bookCopy);
    }
}


