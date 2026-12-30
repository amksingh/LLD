package domain;

import java.time.LocalDateTime;
import java.util.UUID;

public class Loan {

    private UUID loadId;
    private BookCopy copy;
    private  Member member;
    private LocalDateTime issueDate;
    private LocalDateTime returnDate;
    private LocalDateTime dueDate;
    private  boolean isActive;

    public Loan(BookCopy copy, Member member, LocalDateTime issueDate) {
        this.copy = copy;
        this.member = member;
        this.issueDate = issueDate;
        this.loadId = UUID.randomUUID();
        this.isActive = true;
        this.returnDate = null;
        int days =  member.getBorrowingPolicy().getMaxLoanDuration();
        this.dueDate = LocalDateTime.now().plusDays(days);
    }


    public UUID getLoadId() {
        return loadId;
    }

    public BookCopy getCopy() {
        return copy;
    }

    public Member getMember() {
        return member;
    }

    public LocalDateTime getIssueDate() {
        return issueDate;
    }

    public LocalDateTime getReturnDate() {
        return returnDate;
    }

    public boolean isActive() {
        return this.returnDate == null;
    }

    public void setReturnDate(LocalDateTime now) {
        this.returnDate = now;
    }
}
