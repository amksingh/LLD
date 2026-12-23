package domain;

import java.util.UUID;

public class BorrowRequest {
    private UUID requestId;
    private  Book book;
    private UUID memberId;
    private BorrowStatus borrowStatus;

    public BorrowRequest(Book book, UUID memberId) {
        this.book = book;
        this.borrowStatus = BorrowStatus.WAITING;
        this.memberId = memberId;
        this.requestId = UUID.randomUUID();
    }

    public BorrowStatus getBorrowStatus() {
        return borrowStatus;
    }

    public  void markRequestAsFullFilled(){
        this.borrowStatus = BorrowStatus.FULLFILLED;
    }
    public  void cancelledRequest(){
        this.borrowStatus = BorrowStatus.CANCELLED;
    }

    public Book getBook() {
        return book;
    }

    public UUID getMemberId() {
        return memberId;
    }

    public UUID getRequestId() {
        return requestId;
    }

    public void markRequestAsAllocated() {
        borrowStatus = BorrowStatus.ALLOCATED;
    }
}
