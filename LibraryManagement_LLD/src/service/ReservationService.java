package service;

import domain.*;

import java.util.Random;

public class ReservationService {

    public BorrowRequest createBorrowRequest(Book book, String memberId) {
        Random random = new Random(1000);
        Integer id = random.nextInt();
        System.out.println("Creating a borrow request ");
        BorrowRequest borrowRequest = new BorrowRequest(book, BorrowStatus.WAITING, memberId, id.toString());
        return borrowRequest;
    }

    public void reserveTheCopy(BorrowRequest isActiveRequest, BookCopy bookCopy) {
        bookCopy.setBookStatus(BookStatus.RESERVED);
        isActiveRequest.markRequestAsFullFilled();
    }
}
