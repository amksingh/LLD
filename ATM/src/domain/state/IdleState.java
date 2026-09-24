package domain.state;

import domain.Atm;
import domain.Card;
import domain.Session;
import domain.TransactionType;
import domain.exception.InvalidAtmOperationException;
import service.CardService;
import service.SessionService;

import java.time.LocalDateTime;
import java.util.UUID;

public class IdleState implements  AtmState{
    @Override
    public void insertCard(Atm atm, String cardId) {
        CardService cardService = atm.getCardService();
        if(cardService != null){
            Card card = cardService.getCard(cardId);
            if(card != null){
                SessionService sessionService = atm.getSessionService();
                if(sessionService != null){
                    Session session = sessionService.startSession(atm.getId(), cardId);
                    if(session != null){
                        atm.setCurrentSession(session);
                    }
                }
            }
        }
    }

    @Override
    public void ejectCard(Atm atm) {
        throw new InvalidAtmOperationException("Card is not inserted");
    }

    @Override
    public void enterPin(Atm atm, String pin) {
        throw  new InvalidAtmOperationException("Card is not inserted");
    }

    @Override
    public void selectTransaction(Atm atm, TransactionType type) {
        throw  new InvalidAtmOperationException("Card is not inserted");
    }

    @Override
    public void processTransaction(Atm atm, long amount) {
        throw  new InvalidAtmOperationException("Card is not inserted");
    }

    @Override
    public void endSession(Atm atm) {
        throw  new InvalidAtmOperationException("Session is not been started");
    }

    @Override
    public AtmState nextState(Atm atm) {
        if(atm.getCurrentSession() == null){
            return atm.getCurrentState();
        }
        return new CardInsertState();
    }
}
