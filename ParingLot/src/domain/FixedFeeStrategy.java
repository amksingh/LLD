package domain;

public class FixedFeeStrategy implements  FeeStrategy{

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
