package service;

import domain.BookCopy;
import domain.BorrowingPolicy;
import domain.Loan;
import domain.Member;

import javax.swing.text.html.Option;
import java.time.LocalDateTime;
import java.util.*;
import java.util.concurrent.ConcurrentHashMap;

public class LoanService {

    Map<UUID, Loan> loans  = new ConcurrentHashMap<>();
    Map<UUID, List<Loan>> memberLoan = new ConcurrentHashMap<>();

    public Loan createLoan(BookCopy copy, Member member){
        System.out.println("creating the loan for the member "+member.getId());
        Loan loan = new Loan(copy, member, LocalDateTime.now());
        loans.put(loan.getLoadId(), loan);
        memberLoan.computeIfAbsent(member.getId(), k -> new ArrayList<>()).add(loan);
        return loan;
    }

    public  boolean canIssueBook(Member member){
        int count = (int) loans.values().stream()
                .filter(Objects::nonNull)
                .filter(loan -> loan.getMember().getId().equals(member.getId()))
                .filter(loan -> loan.isActive())
                .count();
        boolean canIssue = member.canIssueBook(count);
        return canIssue;

    }

    public Optional<Loan> getLoanByBookCopyAndMemberId(BookCopy bookCopy, UUID id) {
        return loans.values().stream().filter(Objects::nonNull)
                .filter(loan -> loan.getCopy().getBarcode().equals(bookCopy.getBarcode()))
                .filter(loan -> loan.getMember().getId().equals(id))
                .filter(loan -> loan.isActive())
                .findFirst();
    }
}
