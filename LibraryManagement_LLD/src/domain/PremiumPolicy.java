package domain;

public class PremiumPolicy implements BorrowingPolicy{

    private static final int loanCount = 5;
    private static final int loanDuration = 30;

    @Override
    public int getCountOfActiveLoan() {
        return loanCount;
    }

    @Override
    public int getMaxLoanDuration() {
        return loanDuration;
    }
}
