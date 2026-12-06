package service;

import domain.Ticket;
import domain.Vechile;
import repository.TicketRepository;

import java.util.UUID;

public class TicketService {

    private TicketRepository ticketRepository;

    public TicketService(TicketRepository ticketRepository) {
        this.ticketRepository = ticketRepository;
    }

    public Ticket generateTicket(Vechile vechile, UUID id) {
        Ticket ticket = new Ticket(vechile, id);
        ticketRepository.save(ticket);
        return ticket;
    }

    public  void deactivateTicket(Ticket ticket){
        ticket.setActive(false);
        ticketRepository.save(ticket);
    }
}
