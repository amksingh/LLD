package domain;

import java.time.LocalDateTime;
import java.util.Map;

public class Transaction {

    private  String id;
    private   String atmId;
    private String accountId;
    private String sessionId;
    private TransactionType transactionType;
    private int amount;
    private Map<Denominations, Integer> dispenseNotes;
    private Map<Denominations, Integer> depositedNots;
    private LocalDateTime createdAt;
    private LocalDateTime timeout;
    private TransactionStatus status;

    public Transaction(String id, String atmId, String accountId, String sessionId, TransactionType transactionType, int amount, Map<Denominations, Integer> dispenseNotes, Map<Denominations, Integer> depositedNots, LocalDateTime createdAt, LocalDateTime timeout, TransactionStatus status) {
        this.id = id;
        this.atmId = atmId;
        this.accountId = accountId;
        this.sessionId = sessionId;
        this.transactionType = transactionType;
        this.amount = amount;
        this.dispenseNotes = dispenseNotes;
        this.depositedNots = depositedNots;
        this.createdAt = createdAt;
        this.timeout = timeout;
        this.status = status;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getAtmId() {
        return atmId;
    }

    public void setAtmId(String atmId) {
        this.atmId = atmId;
    }

    public String getAccountId() {
        return accountId;
    }

    public void setAccountId(String accountId) {
        this.accountId = accountId;
    }

    public String getSessionId() {
        return sessionId;
    }

    public void setSessionId(String sessionId) {
        this.sessionId = sessionId;
    }

    public TransactionType getTransactionType() {
        return transactionType;
    }

    public void setTransactionType(TransactionType transactionType) {
        this.transactionType = transactionType;
    }

    public int getAmount() {
        return amount;
    }

    public void setAmount(int amount) {
        this.amount = amount;
    }

    public Map<Denominations, Integer> getDispenseNotes() {
        return dispenseNotes;
    }

    public void setDispenseNotes(Map<Denominations, Integer> dispenseNotes) {
        this.dispenseNotes = dispenseNotes;
    }

    public Map<Denominations, Integer> getDepositedNots() {
        return depositedNots;
    }

    public void setDepositedNots(Map<Denominations, Integer> depositedNots) {
        this.depositedNots = depositedNots;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }

    public LocalDateTime getTimeout() {
        return timeout;
    }

    public void setTimeout(LocalDateTime timeout) {
        this.timeout = timeout;
    }

    public TransactionStatus getStatus() {
        return status;
    }

    public void setStatus(TransactionStatus status) {
        this.status = status;
    }
}
