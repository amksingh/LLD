package domain;

import java.util.UUID;

public class Payment {

    private UUID id;
    private Ticket ticket;
    private  int amount;
    private PaymentStatus status;
    private PaymentStrategy paymentStrategy;

    public Payment(Ticket ticket, int amount, PaymentStatus status, PaymentStrategy paymentStrategy) {
        this.ticket = ticket;
        this.amount = amount;
        this.status = status;
        this.paymentStrategy = paymentStrategy;
    }

    public  void changeStrategy(PaymentStrategy strategy){
        this.paymentStrategy = strategy;
    }

    public  void processPayment(){
        paymentStrategy.pay(this.amount);
    }
}
