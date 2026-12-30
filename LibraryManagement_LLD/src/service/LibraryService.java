package service;

import domain.*;
import exception.LibraryException;

import javax.swing.*;
import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;
import java.util.Optional;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.locks.ReentrantLock;

public class LibraryService {

    private Map<UUID, Book> books = new ConcurrentHashMap<>();
    private Map<UUID, Member> members = new ConcurrentHashMap<>();
    private Map<UUID, BookCopy> copies = new ConcurrentHashMap<>();

    private Map<UUID, ReentrantLock> lockMap = new ConcurrentHashMap<>();

    private final Map<UUID, ReentrantLock> memberLocks = new ConcurrentHashMap<>();

    private ReentrantLock getMemberLock(UUID memberId) {
        return memberLocks.computeIfAbsent(memberId, k -> new ReentrantLock());
    }

    private  LoanService loanService;
    private  ReservationService reservationService;

    public LibraryService(LoanService loanService, ReservationService resService) {
        this.loanService = loanService;
        this.reservationService = resService;
    }

    private  ReentrantLock getLock(Book book){
        UUID isbn = book.getIsbn();
        return lockMap.computeIfAbsent(isbn, k -> new ReentrantLock());
    }

    public void addBook(Book book){
        System.out.println("*********ADDING THE BOOK TO LIBRARY CATALOG***********");
        books.put(book.getIsbn(), book);
    }

    public  void addBookCopy(BookCopy copy){
        Book book = copy.getBook();
        if(!books.containsKey(book.getIsbn())){
            throw new LibraryException("No book is present for this copy");
        }
        book.addBookCopy(copy);
        boolean isPendingRequestProcessed = reservationService.processPendingRequest(book, copy);
        if(isPendingRequestProcessed){
            System.out.println("The copy has been reserved for the pre order member");
        }
        copies.put(copy.getBarcode(), copy);
    }

    public  void addMember(Member member){
        System.out.println("******adding the member to the library**********");
        members.put(member.getId(), member);
    }

    public  void issueBook(Book book, Member member){
        Book curBook = books.get(book.getIsbn());
        if(curBook == null){
            throw new LibraryException("The book is not present in the library catalog");

        }
        Member curMember = members.get(member.getId());
        if(curMember == null){
            throw new LibraryException("Member is not valid meber");

        }

        ReentrantLock memberLock = getMemberLock(curMember.getId());
        memberLock.lock();

        try{

            ReentrantLock bookLock = getLock(book);
            bookLock.lock();
            try {

                boolean canIssueBook = loanService.canIssueBook(curMember);
                if (!canIssueBook) {
                    System.out.println("Member could not issue the book as total active loan count exceeds the limit");
                    return;
                }
                BorrowRequest request = reservationService.checkAndProccessPendingRequest(member.getId(), curBook);
                if (request != null) {
                    if (curMember.getId().equals(request.getMemberId())) {
                        BookCopy resCopy = curBook.getReservedCopy();
                        if (resCopy != null) {
                            resCopy.setStatus(BookStaus.AVAILABLE);
                        }
                    }
                }
                Optional<BookCopy> copy = curBook.getAvailableCopy();
                if (copy.isEmpty()) {
                    System.out.println("The book copy is currently unavailble adding the request in the queueu");
                    BorrowRequest borrowRequest = curBook.getActivePendingRequestInQeuue(curMember.getId());
                    if (borrowRequest == null)
                        reservationService.createBorrowRequest(curBook, curMember.getId());
                } else {
                    BookCopy bookCopy = curBook.getAvailableCopy().get();
                    bookCopy.setStatus(BookStaus.ISSUED);
                    Loan loan = loanService.createLoan(bookCopy, curMember);
                    System.out.println("Book is successfully issue to the member " + curMember.getName());
                }
            }finally {
                bookLock.unlock();
            }

        }finally {
            memberLock.unlock();
        }
    }

    public  void returnBook(BookCopy copy, Member member){
        BookCopy bookCopy = copies.get(copy.getBarcode());
        if(bookCopy == null){
            throw new LibraryException("This copy is not issued from the library");
        }
        Book book = bookCopy.getBook();
        ReentrantLock lock = getLock(book);
        lock.lock();
        try{
            Optional<Loan> loan = loanService.getLoanByBookCopyAndMemberId(bookCopy, member.getId());
            if(loan.isEmpty()){
                throw new LibraryException("No active loan is been present for this member");
            }
            Loan curLoan = loan.get();
            curLoan.setReturnDate(LocalDateTime.now());
            boolean isPendingRequestProcessed = reservationService.processPendingRequest(book, bookCopy);
            if(isPendingRequestProcessed){
                System.out.println("The copy has been reserved for the pre order member");
            }else{
                bookCopy.setStatus(BookStaus.AVAILABLE);
            }
        }finally {
            lock.unlock();
        }
    }


}
