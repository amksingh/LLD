package domain.state;

import domain.Atm;
import domain.Session;
import domain.TransactionType;
import domain.exception.InvalidAtmOperationException;
import service.CardService;
import service.SessionService;

import java.util.InputMismatchException;

public class CardInsertState implements AtmState {


    @Override
    public void insertCard(Atm atm, String cardId) {
        throw new InvalidAtmOperationException("card is already inserted");
    }

    @Override
    public void ejectCard(Atm atm) {
        SessionService sessionService = atm.getSessionService();
        if(sessionService != null && atm.getCurrentSession() != null){
            System.out.println("ending the session");
            sessionService.endSession(atm.getCurrentSession().getSessionId());
            atm.setCurrentSession(null);
        }
    }

    @Override
    public void enterPin(Atm atm, String pin) {
        CardService service = atm.getCardService();
        if(service != null){
           boolean isValid =  service.authenticatCard(atm.getCurrentSession().getCardId(), pin);
           if(!isValid){
               throw new InputMismatchException("wrong pin is entered");
           }
        }
    }

    @Override
    public void selectTransaction(Atm atm, TransactionType type) {
        throw new InvalidAtmOperationException("Could not select the trancsaction");
    }

    @Override
    public void processTransaction(Atm atm, long amount) {
        throw new InvalidAtmOperationException("Could not process the trancsaction");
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
        if(atm.getCurrentSession() != null){
            return new AuthenticatedState();
        }
        return new IdleState();
    }
}
