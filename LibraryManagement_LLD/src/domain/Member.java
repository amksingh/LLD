package domain;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Member {

    private String memberId;
    private String name;
    private String contactInfo;

    private List<Loan> borrowingHistory = new ArrayList<>();

    public Member(String contactInfo, String memberId, String name) {
        this.contactInfo = contactInfo;
        this.memberId = memberId;
        this.name = name;
    }

    public String getContactInfo() {
        return contactInfo;
    }

    public List<Loan> getBorrowingHistory() {
        return Collections.unmodifiableList(borrowingHistory);
    }

    public String getMemberId() {
        return memberId;
    }

    public String getName() {
        return name;
    }

    public  void addLoan(Loan loan){
        borrowingHistory.add(loan);
    }
}
