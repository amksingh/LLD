package domain;

import java.time.LocalDateTime;

public class Loan {

    private String loanId;
    private String memberId;
    private BookCopy bookCopy;
    private LocalDateTime issuedDate;
    private LocalDateTime dueDate;
    private LocalDateTime returnDate;

    public Loan(String loanId, BookCopy bookCopy, String memberId,
                int loanDurationDays) {
        this.loanId = loanId;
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

    public String getLoanId() {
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
