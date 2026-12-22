package service;

import domain.*;

import java.util.Random;
import java.util.UUID;

public class ReservationService {


    public BorrowRequest createBorrowRequest(Book book, UUID memberId) {
        BorrowRequest request = new BorrowRequest(book, memberId);
        System.out.println("borrow request has been created with id "+request.getRequestId());
        book.addRequestToWaitingList(request);
        System.out.println("request has been succesfull added to the waiting list");
        return request;
    }

    public void checkActiveBorrowRequest(Book book, BookCopy bookCopy) {
        BorrowRequest request = book.isPendingRequest();
        if(request != null){
            request.markRequestAsFullFilled();
            bookCopy.setBookStatus(BookStatus.RESERVED);
        }else{
            bookCopy.setBookStatus(BookStatus.AVAILABLE);
        }
    }
}
