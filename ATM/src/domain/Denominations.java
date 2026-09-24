package domain;

public enum Denominations {

    HUNDRED(100),
    FIVE_HUNDRED(500),
    TWO_HUNDRED(200);

    private final int value;

    Denominations(int value) {
        this.value = value;
    }

    public int getValue() {
        return value;
    }
}
