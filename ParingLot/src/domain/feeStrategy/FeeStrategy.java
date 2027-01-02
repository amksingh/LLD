package domain.feeStrategy;

import domain.Ticket;

public interface FeeStrategy {

    public  int calculateAmount(Ticket ticket);
    public  void setRate(int amount);
}
