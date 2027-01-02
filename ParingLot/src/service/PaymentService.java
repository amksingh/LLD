package service;

import domain.Payment;
import domain.Ticket;
import domain.paymentStrategy.PaymentStrategy;

import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

public class PaymentService {

    Map<UUID, Payment> paymentMap = new ConcurrentHashMap<>();

    public  Payment createPayment(int amount, Ticket ticket, PaymentStrategy strategy){
        Payment payment = new Payment(ticket, amount, strategy);
        paymentMap.put(payment.getId(), payment);
        return payment;
    }

    public  void processPayment(Payment payment){
        if(!paymentMap.containsKey(payment.getId())){
            throw new IllegalArgumentException("Invalid payment is been processed");
        }
        payment.processPayment();
        paymentMap.put(payment.getId(), payment);
    }

}
