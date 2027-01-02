package service;

import domain.Payment;
import domain.Spot;
import domain.Ticket;
import domain.Vechile;
import domain.paymentStrategy.PaymentStrategy;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.locks.ReentrantLock;

public class ParkingService {

    private FloorService floorService;
    private PaymentService paymentService;
    private SpotService spotService;
    private  TicketService ticketService;
    private FeeService feeService;

    public ParkingService(FloorService floorService, PaymentService paymentService, SpotService spotService, TicketService ticketService, FeeService feeService) {
        this.floorService = floorService;
        this.paymentService = paymentService;
        this.spotService = spotService;
        this.ticketService = ticketService;
        this.feeService = feeService;
    }

    private  Map<Integer, ReentrantLock> lockMap = new ConcurrentHashMap<>();

    public  ReentrantLock getSpotLock(int id){
        return  lockMap.computeIfAbsent(id, k -> new ReentrantLock());
    }

    public  Ticket entryFlow(Vechile vechile){
        System.out.println("veichle with the number plate is entering the parking lot "+vechile.getNumberPlate());
        Spot spot = spotService.findSpotByVechileType(vechile.getVechileType());
        if(spot == null){
            System.out.println("No parking spot are empty");
            return null;
        }
        ReentrantLock lock = getSpotLock(spot.getId());
        lock.lock();
        try{
            if(spot.isOccupied()){
                System.out.println("No spot is available");
                return null;
            }
            spotService.markSpotAsOccupied(spot);
            Ticket ticket = ticketService.generateTicket(vechile, spot);
            System.out.println("Vechile parked with the ticekt id "+ticket.getTicketId());
            return ticket;
        }finally {
            lock.unlock();
        }
    }

    public  void exitFlow(Ticket ticket, PaymentStrategy strategy){
        System.out.println("Vechile exiting the parking lot");
        Ticket presentTicket = ticketService.getTicket(ticket.getTicketId());
        if(presentTicket == null){
            throw new IllegalArgumentException("The present ticket is invalid");
        }

        int amount = feeService.calculateMinAmount(ticket);
        Payment payment = paymentService.createPayment(amount, ticket, strategy);
        paymentService.processPayment(payment);
        ticketService.markTicketAsPaid(ticket);
        spotService.releaseSpot(ticket.getSpot());
    }
}
