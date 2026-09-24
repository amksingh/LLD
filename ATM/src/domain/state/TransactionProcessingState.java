package domain.state;

import domain.Atm;
import domain.Session;
import domain.Transaction;
import domain.TransactionType;
import domain.exception.InvalidAtmOperationException;
import service.SessionService;
import service.TransactionService;

import java.util.Collections;

public class TransactionProcessingState implements AtmState {


    @Override
    public void insertCard(Atm atm, String cardId) {
        throw new InvalidAtmOperationException("card is already inserted");
    }

    @Override
    public void ejectCard(Atm atm) {
        endSession(atm);
    }

    @Override
    public void enterPin(Atm atm, String pin) {
        throw new InvalidAtmOperationException("card alrady authenticated");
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
        Transaction txn = null;
        TransactionService transactionService = atm.getTransactionService();
        if(transactionService != null){
            TransactionType type = atm.getCurrentSession().getTransactionType();
            if(type != null){
                System.out.println(" trancasaciton is been proscess with type "+type.toString());
                 txn =
                switch (type){
                    case BALANCE -> transactionService.showBalance(atm.getCurrentSession().getSessionId());
                    case DEPOSIT -> transactionService.depositCash(atm.getCurrentSession().getSessionId(),
                            Collections.emptyMap());
                    case WITHRAWAL -> transactionService.withdrawAmount(atm.getCurrentSession().getSessionId(),
                            amount);
                    default -> null;
                };
            }
        }
        if(txn == null){
            throw new InvalidAtmOperationException("Could not create the transaction");
        }
        atm.setLastTransaction(txn);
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
        return new TransactionCompletedState();
    }
}
