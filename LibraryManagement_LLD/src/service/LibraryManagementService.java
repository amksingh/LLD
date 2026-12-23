package service;

import domain.Book;
import domain.BookCopy;
import domain.LoanConfig;
import domain.Member;

public class LibraryManagementService {

    public static void main(String[] args) {
        LibraryService libraryService = new LibraryService();
        LoanConfig loanConfig = new LoanConfig(1, 15);
        LoanService loanService = new LoanService(loanConfig);
        ReservationService reservationService = new ReservationService(libraryService, loanService);
        BorrowService borrowService = new BorrowService(libraryService, loanService, reservationService);

        System.out.println("Create book");
        Book book = new Book("aman", 2025, "dsa");
        Book book1 = new Book("somi", 2024, "lld");

        libraryService.addBook(book);
        libraryService.addBook(book1);

        System.out.println("creating the book copies");

            BookCopy bookCopy = new BookCopy(book);
            book.addCopy(bookCopy);
            libraryService.addBookCopies(bookCopy);
            BookCopy bookCopy1 = new BookCopy(book1);
            book1.addCopy(bookCopy1);
            libraryService.addBookCopies(bookCopy1);

        System.out.println("creating the member");

            Member member = new Member("90654", "A");
            Member member1 = new Member("829829", "B");
            Member member2 = new Member("234324", "C");
            Member member3 = new Member("3489374983", "D");

            libraryService.addMember(member);
            libraryService.addMember(member1);
        libraryService.addMember(member2);
        libraryService.addMember(member3);


        System.out.println("member with id issuing the book "+member.getMemberId());
        borrowService.issueBook(member.getMemberId(), book.getIsbn());
        borrowService.issueBook(member1.getMemberId(), book.getIsbn());
        borrowService.issueBook(member2.getMemberId(), book.getIsbn());
        borrowService.issueBook(member3.getMemberId(), book.getIsbn());
        System.out.println("current count of pending request is "+book.getWaitingList().size());
        borrowService.issueBook(member1.getMemberId(), book1.getIsbn());
        borrowService.returnBook(bookCopy);
        borrowService.issueBook(member1.getMemberId(), book.getIsbn());







    }


}
