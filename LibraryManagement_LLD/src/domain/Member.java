package domain;

import java.util.UUID;

public class Member {
    private UUID id;
    private String name;
    private String email;
    private String phoneNumber;

    private BorrowingPolicy borrowingPolicy;

    public Member(String name, String email, String phoneNumber, BorrowingPolicy borrowingPolicy) {
        this.name = name;
        this.email = email;
        this.phoneNumber = phoneNumber;
        this.borrowingPolicy = borrowingPolicy;
        this.id  = UUID.randomUUID();
    }


    public UUID getId() {
        return this.id;
    }

    public  boolean canIssueBook(int loanCount){
        return loanCount < borrowingPolicy.getCountOfActiveLoan();
    }

    public String getName() {
        return name;
    }

    public BorrowingPolicy getBorrowingPolicy() {
        return borrowingPolicy;
    }
}
