package domain;

public class Account {

    private String id;
    private String name;
    private String bankName;
    private int balance;
    private int pinRetries;
    private int dailyWithdrawalLimit;
    private int getDailyWithdrawalLimitUsed;


    public Account(String id, String name, String bankName, int balance, int pinRetries, int dailyWithdrawalLimit, int getDailyWithdrawalLimitUsed) {
        this.id = id;
        this.name = name;
        this.bankName = bankName;
        this.balance = balance;
        this.pinRetries = pinRetries;
        this.dailyWithdrawalLimit = dailyWithdrawalLimit;
        this.getDailyWithdrawalLimitUsed = getDailyWithdrawalLimitUsed;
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

    public String getBankName() {
        return bankName;
    }

    public void setBankName(String bankName) {
        this.bankName = bankName;
    }

    public int getBalance() {
        return balance;
    }

    public void setBalance(int balance) {
        this.balance = balance;
    }

    public int getPinRetries() {
        return pinRetries;
    }

    public void setPinRetries(int pinRetries) {
        this.pinRetries = pinRetries;
    }

    public int getDailyWithdrawalLimit() {
        return dailyWithdrawalLimit;
    }

    public void setDailyWithdrawalLimit(int dailyWithdrawalLimit) {
        this.dailyWithdrawalLimit = dailyWithdrawalLimit;
    }

    public int getGetDailyWithdrawalLimitUsed() {
        return getDailyWithdrawalLimitUsed;
    }

    public void setGetDailyWithdrawalLimitUsed(int getDailyWithdrawalLimitUsed) {
        this.getDailyWithdrawalLimitUsed = getDailyWithdrawalLimitUsed;
    }
}
