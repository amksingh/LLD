package domain;

public class CashPayment implements  PaymentStrategy{
    @Override
    public void pay(int amount) {
        System.out.println("Making the payment using cash with amount "+amount);
    }
}
