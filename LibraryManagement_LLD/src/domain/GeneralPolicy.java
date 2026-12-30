package domain;

public class GeneralPolicy implements  BorrowingPolicy{

    private static  final int loanCount = 3;
    private static final int loanDuration = 15;

    @Override
    public int getCountOfActiveLoan() {
        return loanCount;
    }

    @Override
    public int getMaxLoanDuration() {
        return loanDuration;
    }
}
