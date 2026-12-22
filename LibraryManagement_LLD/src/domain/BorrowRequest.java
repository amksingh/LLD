package domain;

public class BorrowRequest {
    private String requestId;
    private  Book book;
    private String memberId;
    private BorrowStatus borrowStatus;

    public BorrowRequest(Book book, BorrowStatus borrowStatus, String memberId, String requestId) {
        this.book = book;
        this.borrowStatus = borrowStatus;
        this.memberId = memberId;
        this.requestId = requestId;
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

    public void setStatus(BorrowStatus borrowStatus) {
    }
}
