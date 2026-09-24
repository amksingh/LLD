package domain;

import java.time.LocalDate;

public class Card {

    private String id;
    private String name;

    private String accountId;
    private boolean isActive;
    private LocalDate expiryDate;

    public Card(String id, String name, String accountId, boolean isActive, LocalDate expiryDate) {
        this.id = id;
        this.name = name;
        this.accountId = accountId;
        this.isActive = isActive;
        this.expiryDate = expiryDate;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getAccountId() {
        return accountId;
    }

    public void setAccountId(String accountId) {
        this.accountId = accountId;
    }

    public boolean isActive() {
        return isActive;
    }

    public void setActive(boolean active) {
        isActive = active;
    }

    public LocalDate getExpiryDate() {
        return expiryDate;
    }

    public void setExpiryDate(LocalDate expiryDate) {
        this.expiryDate = expiryDate;
    }

    public void resetPinRetries() {
    }

    public void decrementPinRetries() {
    }
}
