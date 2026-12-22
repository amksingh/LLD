package domain;

public class LoanConfig {

    private int maxActiveLoan;
    private int maxDuration;

    public LoanConfig(int maxActiveLoan, int maxDuration) {
        this.maxActiveLoan = maxActiveLoan;
        this.maxDuration = maxDuration;
    }

    public int getMaxActiveLoan() {
        return maxActiveLoan;
    }

    public void setMaxActiveLoan(int maxActiveLoan) {
        this.maxActiveLoan = maxActiveLoan;
    }

    public int getMaxDuration() {
        return maxDuration;
    }

    public void setMaxDuration(int maxDuration) {
        this.maxDuration = maxDuration;
    }
}
