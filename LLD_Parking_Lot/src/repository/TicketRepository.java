package repository;

import domain.Ticket;

import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

public class TicketRepository {

    Map<UUID, Ticket> map = new ConcurrentHashMap<>();
    public void save(Ticket ticket) {
        map.put(ticket.getId(), ticket);
    }


}
