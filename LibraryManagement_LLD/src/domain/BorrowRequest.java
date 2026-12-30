package domain;

import java.time.LocalDateTime;
import java.util.UUID;

public class BorrowRequest {

    private UUID id;
    private Book book;
    private UUID memberId;
    private LocalDateTime creationDate;
    private LocalDateTime activePeriod;
    private RequestStatus status;

    public BorrowRequest(Book book, UUID memberId) {
        this.book = book;
        this.memberId = memberId;
        this.id = UUID.randomUUID();
        this.creationDate = LocalDateTime.now();
        this.activePeriod = LocalDateTime.now().plusDays(15);
        this.status = RequestStatus.CREATED;
    }

    public  boolean isRequestActive(){
        return this.status == RequestStatus.CREATED;
    }
    public  void markRequestAsCancelled(){
        this.status = RequestStatus.CANCELLEDSS;
    }
    public  void markRequestAsFullFilled(){
        this.status = RequestStatus.FULLFILLED;
    }
    public  void markRequestAsAllocated(){
        this.status = RequestStatus.ALLOCATED;
    }

    public UUID getId() {
        return id;
    }

    public Book getCopy() {
        return book;
    }

    public UUID getMemberId() {
        return memberId;
    }

    public LocalDateTime getCreationDate() {
        return creationDate;
    }

    public LocalDateTime getActivePeriod() {
        return activePeriod;
    }

    public RequestStatus getStatus() {
        return status;
    }

    public void markRequestAsReserved() {
        this.status = RequestStatus.RESERVED;
    }
}
