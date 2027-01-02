package service;

import domain.Spot;
import domain.Ticket;
import domain.Vechile;

import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

public class TicketService {

    private Map<UUID, Ticket> ticketMap = new ConcurrentHashMap<>();

    public  Ticket generateTicket(Vechile vechile, Spot spot){
        System.out.println("Generating the ticket");
        Ticket ticket = new Ticket(vechile, spot);
        ticketMap.put(ticket.getTicketId(), ticket);
        System.out.println("Ticket succefully generated with the ticket id"+ticket.getTicketId());
        return ticket;
    }

    public Ticket getTicket(UUID ticketId) {
        return ticketMap.get(ticketId);
    }

    public void markTicketAsPaid(Ticket ticket) {
        ticket.deactivateTicket();
        ticketMap.put(ticket.getTicketId(), ticket);
    }
}
