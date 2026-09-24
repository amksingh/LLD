package domain.state;

import domain.Atm;
import domain.TransactionType;

public interface AtmState {
    public void insertCard(Atm atm, String cardId);
    public void ejectCard(Atm atm);
    public void enterPin(Atm atm, String pin);
    public void selectTransaction(Atm atm, TransactionType type);
    public void processTransaction(Atm atm, long amount);
    public void endSession(Atm atm);
    public AtmState nextState(Atm atm);

}
