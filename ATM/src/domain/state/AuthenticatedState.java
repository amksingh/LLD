package domain.state;

import domain.Atm;
import domain.Session;
import domain.Transaction;
import domain.TransactionType;
import domain.exception.InvalidAtmOperationException;
import service.SessionService;
import service.TransactionService;

public class AuthenticatedState implements AtmState {


    @Override
    public void insertCard(Atm atm, String cardId) {
        throw new InvalidAtmOperationException("card is already inserted");
    }

    @Override
    public void ejectCard(Atm atm) {
        System.out.println("authentication state eject card");
        endSession(atm);
    }

    @Override
    public void enterPin(Atm atm, String pin) {
        System.out.println("card is already authenticated");
        throw new InvalidAtmOperationException("already authenticated");
    }

    @Override
    public void selectTransaction(Atm atm, TransactionType type) {
        SessionService sessionService = atm.getSessionService();
        if(sessionService != null){
            Session session = sessionService.getSession(atm.getCurrentSession().getSessionId());
            if(session != null){
                session.setTransactionType(type);
                sessionService.save(session);
            }
        }
    }

    @Override
    public void processTransaction(Atm atm, long amount) {
        throw new InvalidAtmOperationException("transaction could not processed first select the transaction");
    }

    @Override
    public void endSession(Atm atm) {
       SessionService sessionService = atm.getSessionService();
       if(sessionService != null){
           sessionService.endSession(atm.getCurrentSession().getSessionId());
           atm.setCurrentState(null);
       }
    }

    @Override
    public AtmState nextState(Atm atm) {
        if(atm.getCurrentSession() == null){
            return new IdleState();
        }
        return new TransactionProcessingState();
    }
}
