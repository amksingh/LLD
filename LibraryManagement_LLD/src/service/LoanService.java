package service;

import domain.BookCopy;
import domain.Loan;
import domain.LoanConfig;
import java.time.LocalDateTime;
import java.util.Map;
import java.util.Objects;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import java.util.stream.Collectors;

public class LoanService {
    private Map<UUID, Loan> loanMap = new ConcurrentHashMap<>();
    private  LoanConfig config;

    public LoanService(LoanConfig config) {
        this.config = config;
    }

    public  Loan createLoan(BookCopy copy, UUID memberId){
        Loan loan = new Loan(copy, memberId, config.getMaxDuration());
        loanMap.put(loan.getLoanId(), loan);
        return loan;
    }

    public boolean isMemberEligible(UUID memberId) {
        long currentLoanCount = loanMap.values().stream()
                .filter(Objects::nonNull)
                .filter(loan -> Objects.equals(loan.getMemberId(), memberId))
                .filter(loan -> loan.getReturnDate() == null)
                .count();
        return currentLoanCount < config.getMaxActiveLoan();
    }

    public void updateLoanStatus(UUID memberId, BookCopy bookCopy) {
        Loan loan = loanMap.values().stream()
                        .filter(Objects::nonNull)
                                .filter(loan1 -> Objects.equals(loan1.getMemberId(), memberId))
                .filter(loan1 -> Objects.equals(loan1.getBookCopy(), bookCopy))
                        .findFirst().orElse(null);
        if(loan != null)
        loan.setReturnDate(LocalDateTime.now());
    }
}

