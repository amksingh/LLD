package domain.state;

import domain.Atm;
import domain.TransactionType;
import domain.exception.InvalidAtmOperationException;

public class OutOfServiceState implements AtmState{
    @Override
    public void insertCard(Atm atm, String cardId) {
        throw new InvalidAtmOperationException("Out Of Service");
    }

    @Override
    public void ejectCard(Atm atm) {
        throw new InvalidAtmOperationException("Out Of Service");
    }

    @Override
    public void enterPin(Atm atm, String pin) {
        throw new InvalidAtmOperationException("Out Of Service");
    }

    @Override
    public void selectTransaction(Atm atm, TransactionType type) {
        throw new InvalidAtmOperationException("Out Of Service");
    }

    @Override
    public void processTransaction(Atm atm, long amount) {
        throw new InvalidAtmOperationException("Out Of Service");
    }

    @Override
    public void endSession(Atm atm) {
        throw new InvalidAtmOperationException("Out Of Service");
    }

    @Override
    public AtmState nextState(Atm atm) {
        return this;
    }
}
