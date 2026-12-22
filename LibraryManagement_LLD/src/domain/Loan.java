package domain;

import java.time.LocalDateTime;
import java.util.UUID;

public class Loan {

    private UUID loanId;
    private UUID memberId;
    private BookCopy bookCopy;
    private LocalDateTime issuedDate;
    private LocalDateTime dueDate;
    private LocalDateTime returnDate;

    public Loan(BookCopy bookCopy, UUID memberId,
                int loanDurationDays) {
        this.loanId = UUID.randomUUID();
        this.bookCopy = bookCopy;
        this.memberId = memberId;
        this.issuedDate = LocalDateTime.now();
        this.dueDate = issuedDate.plusDays(loanDurationDays);
        this.returnDate = null;
    }

    public BookCopy getBookCopy() {
        return bookCopy;
    }

    public LocalDateTime getDueDate() {
        return dueDate;
    }

    public LocalDateTime getIssuedDate() {
        return issuedDate;
    }

    public UUID getLoanId() {
        return loanId;
    }

    public String getMemberId() {
        return memberId;
    }

    public LocalDateTime getReturnDate() {
        return returnDate;
    }

    public void setReturnDate(LocalDateTime returnDate) {
        this.returnDate = returnDate;
    }

    public  boolean isActiveLoan(){
        return returnDate==null;
    }
}
