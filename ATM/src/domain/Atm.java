package domain;

import domain.state.AtmState;
import service.AtmService;
import service.CardService;
import service.SessionService;
import service.TransactionService;

import java.util.Map;

public class Atm {

    private String id;
    private String location;

    private boolean isActive;
    private AtmState currentState;
    private Session currentSession;
    private CashDrawer cashDrawer;

    private Transaction lastTransaction;

    private CardService cardService;
    private SessionService sessionService;
    private TransactionService transactionService;
    private AtmService atmService;

    public Atm(AtmService atmService, TransactionService transactionService, SessionService sessionService, CardService cardService) {
        this.atmService = atmService;
        this.transactionService = transactionService;
        this.sessionService = sessionService;
        this.cardService = cardService;
    }

    public CardService getCardService() {
        return cardService;
    }

    public SessionService getSessionService() {
        return sessionService;
    }

    public TransactionService getTransactionService() {
        return transactionService;
    }

    public AtmService getAtmService() {
        return atmService;
    }

    public Atm(String id, String location, boolean isActive, AtmState currentState, Session currentSession, CashDrawer cashDrawer) {
        this.id = id;
        this.location = location;
        this.isActive = isActive;
        this.currentState = currentState;
        this.currentSession = currentSession;
        this.cashDrawer = cashDrawer;
        this.lastTransaction = null;
    }

    public Transaction getLastTransaction() {
        return lastTransaction;
    }

    public void setLastTransaction(Transaction lastTransaction) {
        this.lastTransaction = lastTransaction;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getLocation() {
        return location;
    }

    public void setLocation(String location) {
        this.location = location;
    }

    public boolean isActive() {
        return isActive;
    }

    public void setActive(boolean active) {
        isActive = active;
    }

    public AtmState getCurrentState() {
        return currentState;
    }

    public void setCurrentState(AtmState currentState) {
        this.currentState = currentState;
    }

    public Session getCurrentSession() {
        return currentSession;
    }

    public void setCurrentSession(Session currentSession) {
        this.currentSession = currentSession;
    }

    public CashDrawer getCashDrawer() {
        return cashDrawer;
    }

    public void setCashDrawer(CashDrawer cashDrawer) {
        this.cashDrawer = cashDrawer;
    }

    public void insertCard(String cardId) {
        currentState.insertCard(this,cardId);
        currentState.nextState(this);
    }

    public void ejectCard() {
    }

    public void enterPin(String cardId, String pin) {
    }

    public void endSession() {
    }

    public void selectTransaction(TransactionType transactionType) {
    }

    public void processTransaction(int i) {
    }

    public void processTransaction(int amount, Map<Denominations, Integer> notes) {
    }
}
