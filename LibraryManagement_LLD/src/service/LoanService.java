package service;

import domain.BookCopy;
import domain.Loan;
import domain.LoanConfig;
import repo.LoanRepository;

public class LoanService {

    private LoanRepository loanRepository;
    private LoanConfig loanConfig;

    public LoanService(LoanRepository loanRepository, LoanConfig config) {
        this.loanRepository = loanRepository;
        this.loanConfig = config;
    }

    public void createLoan(String memberId, BookCopy isAvailable) {
        Loan loan = new Loan(memberId, isAvailable, memberId, loanConfig.getMaxDuration());
        loanRepository.save(loan);
    }

    public Loan findLoanByMemberId(String memberId) {
        return loanRepository.findLoanByMemberId(memberId);
    }
}
