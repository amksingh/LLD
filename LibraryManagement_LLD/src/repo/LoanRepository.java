package repo;

import domain.Loan;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public class LoanRepository {

    private Map<String, Loan> map = new ConcurrentHashMap<>();


    public int findActiveLoanCount(String memberId) {
        int count = (int)map.values().stream().filter(loan -> loan.getMemberId().equalsIgnoreCase(memberId))
                .filter(loan -> loan.getReturnDate() == null)
                .count();
        return count;
    }

    public void save(Loan loan) {
        map.put(loan.getLoanId(), loan);
    }

    public Loan findLoanByMemberId(String memberId) {
        return map.get(memberId);
    }
}
