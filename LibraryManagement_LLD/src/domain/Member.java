package domain;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.UUID;

public class Member {

    private UUID memberId;
    private String name;
    private String contactInfo;

    private List<Loan> borrowingHistory = new ArrayList<>();

    public Member(String contactInfo, String memberId, String name) {
        this.contactInfo = contactInfo;
        this.memberId = UUID.randomUUID();
        this.name = name;
    }

    public String getContactInfo() {
        return contactInfo;
    }

    public List<Loan> getBorrowingHistory() {
        return Collections.unmodifiableList(borrowingHistory);
    }

    public UUID getMemberId() {
        return memberId;
    }

    public String getName() {
        return name;
    }

    public  void addLoan(Loan loan){
        borrowingHistory.add(loan);
    }
}
