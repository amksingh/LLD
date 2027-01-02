package domain.paymentStrategy;

import java.util.Random;

public class CashPayment implements  PaymentStrategy{
    @Override
    public boolean pay(int amount) {
        System.out.println("Making the payment using cash with amount "+amount);
        return false;
    }
}
