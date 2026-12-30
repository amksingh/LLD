package service;

import domain.*;

import java.util.Iterator;
import java.util.Map;
import java.util.Queue;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

public class ReservationService {

    Map<UUID, BorrowRequest> borrowRequestMap = new ConcurrentHashMap<>();

    public  void createBorrowRequest(Book book, UUID memberId){
        System.out.println("Creating the borrow request for the member");
        BorrowRequest request = new BorrowRequest(book, memberId);
        borrowRequestMap.put(memberId, request);
        book.addRequest(request);
        System.out.println("The request successfully added in the queue");
    }

    public boolean processPendingRequest(Book book, BookCopy bookCopy) {
        Queue<BorrowRequest> requests = book.getRequestQueue();
        Iterator<BorrowRequest> iterator = requests.iterator();
        while(iterator.hasNext()){
            BorrowRequest request = iterator.next();
            if(request.getStatus().equals(RequestStatus.CREATED)) {
                request.markRequestAsAllocated();
                bookCopy.setStatus(BookStaus.RESERVED);
                return true;
            }
        }
        return false;
    }

    public BorrowRequest checkAndProccessPendingRequest(UUID id, Book book) {
        BorrowRequest borrowRequest = null;
        Queue<BorrowRequest> requests = book.getRequestQueue();
        Iterator<BorrowRequest> iterator = requests.iterator();
        while(iterator.hasNext()){
            BorrowRequest request = iterator.next();
            if( request.getStatus() == RequestStatus.ALLOCATED
                    && request.getMemberId().equals(id)){
                borrowRequest = request;
                iterator.remove();
                return  borrowRequest;
            }
        }
        return  borrowRequest;
    }


}
