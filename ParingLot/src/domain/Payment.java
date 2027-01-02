package domain;

import domain.paymentStrategy.PaymentStrategy;

import java.util.UUID;

public class Payment {

    private UUID id;
    private Ticket ticket;
    private  int amount;
    private PaymentStatus status;
    private PaymentStrategy paymentStrategy;

    public Payment(Ticket ticket, int amount, PaymentStrategy paymentStrategy) {
        this.ticket = ticket;
        this.amount = amount;
        this.status = PaymentStatus.PROCESSING;
        this.paymentStrategy = paymentStrategy;
        this.id = UUID.randomUUID();
    }

    public  void changeStrategy(PaymentStrategy strategy){
        this.paymentStrategy = strategy;
    }

    public  void processPayment(){
        boolean isSuccessfull = paymentStrategy.pay(this.amount);
        if(isSuccessfull){
            this.status = PaymentStatus.SUCCESSFUL;
        }else{
            this.status = PaymentStatus.FAILED;
        }

    }

    public UUID getId() {
        return id;
    }

    public Ticket getTicket() {
        return ticket;
    }

    public int getAmount() {
        return amount;
    }

    public PaymentStatus getStatus() {
        return status;
    }

    public PaymentStrategy getPaymentStrategy() {
        return paymentStrategy;
    }
}
