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



    public Loan getActiceLoanByBarcode(UUID barcode) {
        Loan loan = loanMap.values().stream()
                .filter(Objects::nonNull)
                .filter(loan1 -> loan1.getBookCopy().getBarcode().equals(barcode))
                .findFirst().orElse(null);
        return loan;
    }

    public void updateLoan(Loan loan) {
        Loan loan1 = loanMap.get(loan.getLoanId());
        loan1.setReturnDate(LocalDateTime.now());

    }

    public int getActiveLoanByMemberId(UUID memberId) {
        int count = (int) loanMap.values().stream()
                .filter(Objects::nonNull)
                .filter(loan -> loan.getMemberId().equals(memberId))
                .filter(loan -> loan.getReturnDate() == null)
                .count();
        return count;
    }
}

