package domain;

public class UpiPayment implements  PaymentStrategy{
    @Override
    public void pay(int amount) {
        System.out.println("Making the payment using the upi "+amount);
    }
}
