package service;

import domain.*;

import java.util.*;
import java.util.concurrent.ConcurrentHashMap;

public class ReservationService {

    private  LibraryService service;
    private  LoanService loanService;

    private Map<UUID, BookCopy> reservationMap = new ConcurrentHashMap<>();

    public ReservationService(LibraryService service,LoanService loanService) {
        this.service = service;
        this.loanService = loanService;

    }

    public BorrowRequest createBorrowRequest(Book book, UUID memberId) {
        BorrowRequest request = new BorrowRequest(book, memberId);
        System.out.println("borrow request has been created with id "+request.getRequestId());
        book.addRequestToWaitingList(request);
        System.out.println("request has been succesfull added to the waiting list");
        return request;
    }

    public void checkActiveBorrowRequest(Book book, BookCopy bookCopy) {
        BorrowRequest request = null;
        Queue<BorrowRequest> requestList = book.getWaitingList();
        Iterator iterator = requestList.iterator();
        while(iterator.hasNext()){
            BorrowRequest req = (BorrowRequest) iterator.next();
            if(loanService.isMemberEligible(req.getMemberId())){
                request = req;
                break;
            }
        }
        if(request != null){
            request.markRequestAsAllocated();
            bookCopy.setBookStatus(BookStatus.RESERVED);
            System.out.println("the book has been allocatied to "+request.getMemberId());
            Member member = service.getMember(request.getMemberId());

            if(member != null){
                reservationMap.put(member.getMemberId(), bookCopy);
                System.out.println("the book have been successfully issued to the member "+member.getName());
            }
        }else{
            bookCopy.setBookStatus(BookStatus.AVAILABLE);
        }
    }

    public BookCopy isCopyReservedForMember(UUID memberId) {
        return reservationMap.get(memberId);
    }
}
