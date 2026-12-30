package service;

import domain.*;

public class LibraryManagementSystem {

    public static void main(String[] args) {
        Book book = new Book("DSA","CODE_HELP", "2026");
        Book book1 = new Book("HLD", "AMAN", "2022");

        LoanService loanService = new LoanService();
        ReservationService reservationService = new ReservationService();
        LibraryService libraryService = new LibraryService(loanService, reservationService);

        libraryService.addBook(book);
        libraryService.addBook(book1);


            BookCopy copy = new BookCopy(book);
            BookCopy copy1 = new BookCopy(book1);
            libraryService.addBookCopy(copy);
            libraryService.addBookCopy(copy1);


        BorrowingPolicy generalPolicy = new GeneralPolicy();
        BorrowingPolicy premiumPolicy = new PremiumPolicy();

        Member member = new Member("somi", "somi@gmail.com", "12345", generalPolicy);
        Member member1 = new Member("timshi", "timshi@gmail.com", "1234", generalPolicy);

        libraryService.addMember(member);
        libraryService.addMember(member1);

        libraryService.issueBook(book, member);
        book.getPendingRequestCount();
        libraryService.issueBook(book, member1);
        libraryService.issueBook(book, member1);
        book.getPendingRequestCount();
        libraryService.returnBook(copy, member);
        book.getPendingRequestCount();
        libraryService.issueBook(book, member1);
        book.getPendingRequestCount();

    }
}
