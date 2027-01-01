package domain;

import java.time.LocalDateTime;
import java.util.UUID;

public class Ticket {
    private UUID ticketId;
    private Vechile vechile;
    private LocalDateTime entryTime;
    private  LocalDateTime exitTime;
    private  Spot spot;
    private TicketStatus status;

    public Ticket(Vechile vechile, Spot spot) {
        this.vechile = vechile;
        this.entryTime = LocalDateTime.now();
        this.spot = spot;
        this.exitTime = null;
        this.status = TicketStatus.ACTIVE;
        this.ticketId = UUID.randomUUID();
    }

    public  void deactivateTicket(){
        this.status = TicketStatus.DEACTIVE;
        this.exitTime = LocalDateTime.now();
    }

    public UUID getTicketId() {
        return ticketId;
    }

    public Vechile getVechile() {
        return vechile;
    }

    public LocalDateTime getEntryTime() {
        return entryTime;
    }

    public LocalDateTime getExitTime() {
        return exitTime;
    }

    public Spot getSpot() {
        return spot;
    }

    public TicketStatus getStatus() {
        return status;
    }
}
