package domain.state;

import domain.Atm;
import domain.TransactionType;
import domain.exception.InvalidAtmOperationException;
import service.SessionService;

public class TransactionCompletedState implements AtmState {
    @Override
    public void insertCard(Atm atm, String cardId) {
        throw new InvalidAtmOperationException("Card already inserted");
    }

    @Override
    public void ejectCard(Atm atm) {
        endSession(atm);
    }

    @Override
    public void enterPin(Atm atm, String pin) {
        throw new InvalidAtmOperationException("card already authenticated");
    }

    @Override
    public void selectTransaction(Atm atm, TransactionType type) {
        throw  new InvalidAtmOperationException("Transaction already completed create a new sessio");
    }

    @Override
    public void processTransaction(Atm atm, long amount) {
        throw new InvalidAtmOperationException("Transcation already processed");
    }

    @Override
    public void endSession(Atm atm) {
        SessionService sessionService = atm.getSessionService();
        if(sessionService != null && atm.getCurrentSession() != null){
            sessionService.endSession(atm.getCurrentSession().getSessionId());
            atm.setCurrentSession(null);
        }
    }

    @Override
    public AtmState nextState(Atm atm) {

        if(atm.getCurrentSession() == null){
            return new IdleState();
        }
        return this;
    }
}
