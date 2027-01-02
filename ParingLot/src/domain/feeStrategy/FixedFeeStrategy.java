package domain.feeStrategy;

import domain.Ticket;

public class FixedFeeStrategy implements  FeeStrategy{
    @Override
    public void setRate(int amount) {
        this.fixedCharge = amount;
    }

    private  int fixedCharge;

    public FixedFeeStrategy(int fixedCharge) {
        this.fixedCharge = fixedCharge;
    }

    @Override
    public int calculateAmount(Ticket ticket) {
        return fixedCharge;
    }

    public  void setFixedCharge(int charge){
        this.fixedCharge = charge;
    }
}
