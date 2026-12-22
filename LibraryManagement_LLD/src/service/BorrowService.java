package service;

import domain.*;

import java.time.LocalDateTime;

public class BorrowService {
    private  LibraryService libraryService;
    private  LoanService loanService;
    private LoanConfig loanConfig;
    private  ReservationService reservationService;


    public BorrowService(LibraryService libraryService, LoanConfig loanConfig, LoanService loanService, ReservationService reservationService) {
        this.libraryService = libraryService;
        this.loanConfig = loanConfig;
        this.loanService = loanService;
        this.reservationService = reservationService;
    }

    public void issueBook(String memberId, String bookIsbn) {
        System.out.println("Checking the book is available or not");
        Book book = libraryService.findBookByIsbn(bookIsbn);
        if(book == null){
            System.out.println("Given book is not present in the catalog");
            return;
        }
        boolean isValidMember = libraryService.isValidMember(memberId);
        if(isValidMember){
            System.out.println("checking the copy of the book is availabe or not");
            BookCopy isAvailable = book.isBookCopyAvailable();
            if(isAvailable != null){
                synchronized (this){
                    loanService.createLoan(memberId, isAvailable);
                    System.out.println("loan is created");
                    isAvailable.setBookStatus(BookStatus.ISSUED);
                    System.out.println("book is issued to the member with id "+ memberId);
                }
            }else{
                System.out.println("The book copy is currently not avaialbel adding the request in queue");
                domain.BorrowRequest request = reservationService.createBorrowRequest(book, memberId);
                System.out.println("borrow request has been created for the member");
                book.addRequestToWaitingList(request);
            }
        }

    }

    public  void returnBook(String memberId, BookCopy copy){
        System.out.println("the user is returning the book");
        BookCopy bookCopy = libraryService.findBookCopyByBarcode(copy.getBarcode());
        if(bookCopy == null){
            System.out.println("invalid book is been returned");
        }
        Loan loan = loanService.findLoanByMemberId(memberId);
        loan.setReturnDate(LocalDateTime.now());
        BorrowRequest isActiveRequest = bookCopy.getBook().isPendingRequest();
        if(isActiveRequest != null){
            reservationService.reserveTheCopy(isActiveRequest, bookCopy);

        }else{
            bookCopy.setBookStatus(BookStatus.AVAILABLE);
        }
    }
}
