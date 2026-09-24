package domain;

import java.util.Map;

public class CashDrawer {
    private String id;
    private Map<Denominations, Integer> cashBox;

    public CashDrawer(String id, Map<Denominations, Integer> cashBox) {
        this.id = id;
        this.cashBox = cashBox;
    }

    public int auditCash(){
        /*
        here we will calculate the total amount
        return to the display
         */
        System.out.println("Total amount the atmContains is "+10000);
        return 10000;
    }
}
