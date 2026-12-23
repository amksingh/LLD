package service;

import domain.*;

import java.time.LocalDateTime;
import java.util.Iterator;
import java.util.Map;
import java.util.Queue;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.locks.ReentrantLock;

public class BorrowService {
    private LibraryService libraryService;
    private ReservationService reservationService;
    private LoanService loanService;

    private final Map<UUID, ReentrantLock> bookLocks =
            new ConcurrentHashMap<>();

    public BorrowService(LibraryService libraryService, LoanService loanService, ReservationService reservationService) {
        this.libraryService = libraryService;
        this.loanService = loanService;
        this.reservationService = reservationService;
    }

    public  void issueBook(UUID memberId, UUID bookIstb) {

        Book book = libraryService.getBookDetails(bookIstb);


        if (book == null) {
            System.out.println("The requested book is not present in the catalog");
            return;
        }
        ReentrantLock lock = getBookLock(book.getIsbn());
        lock.lock();
        try {
            boolean isValidmember = libraryService.isMemberValid(memberId);
            if(!isValidmember){
                System.out.println("Member is not a valid user");
                return;
            }
            boolean canIssueTheBook = loanService.isMemberEligible(memberId);
            if (!canIssueTheBook) {
                System.out.println("Member has already reached the limit and he could not issue the book");
                return;
            }
            BookCopy copy = reservationService.isCopyReservedForMember(memberId);
            if(copy != null){
                Queue<BorrowRequest> requests = book.getWaitingList();
                Iterator<BorrowRequest> iterator = requests.iterator();
                while(iterator.hasNext()){
                    BorrowRequest request = iterator.next();
                    if(request.getMemberId().equals(memberId)){
                        iterator.remove();
                        copy.setBookStatus(BookStatus.AVAILABLE);
                        break;
                    }
                }
            }
            BookCopy copies = book.getAvailableCopy();
            if (copies == null) {
                System.out.println("Currently all the copies are been issued adding the request in the waiting list");
                BorrowRequest request = reservationService.createBorrowRequest(book, memberId);
                return;
            } else {


                copies.setBookStatus(BookStatus.ISSUED);
                Loan loan = loanService.createLoan(copies, memberId);
                System.out.println("book is successfully issued with the id " + loan.getMemberId());

            }
        }finally {
            lock.unlock();
        }
    }

    public  void returnBook(BookCopy copy){
        System.out.println("Returning the book with the barcode "+copy.getBarcode());
        BookCopy bookCopy = libraryService.getBookCopy(copy.getBarcode());
        if(bookCopy == null){
            System.out.println("This book copy is not being issued by the library");
            return;
        }
        Book book = bookCopy.getBook();
        UUID bookId = book.getIsbn();
        ReentrantLock lock = getBookLock(bookId);
        lock.lock();
        try {
            Loan loan = loanService.getActiceLoanByBarcode(bookCopy.getBarcode());
            if(loan == null){
                System.out.println("There is no active loan on this barcode");
                return;
            }
            loanService.updateLoan(loan);
            System.out.println("loan is been settled book succesfully returned");

            reservationService.checkActiveBorrowRequest(book, bookCopy);


        }finally {
            lock.unlock();
        }
    }

    private ReentrantLock getBookLock(UUID bookId) {
        return bookLocks.computeIfAbsent(
                bookId,
                id -> new ReentrantLock()
        );
    }
}


