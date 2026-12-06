package domain;

import java.time.LocalDateTime;
import java.util.UUID;

public class Ticket {

    private UUID id;
    private LocalDateTime inTime;
    private Vechile vechile;
    private UUID slotId;
    private boolean isActive;


    public Ticket(Vechile vechile, UUID slotId) {
        this.vechile = vechile;
        this.slotId = slotId;
        this.id = UUID.randomUUID();
        this.inTime = LocalDateTime.now();
        this.isActive = true;
    }

    public UUID getId() {
        return id;
    }

    public void setId(UUID id) {
        this.id = id;
    }

    public LocalDateTime getInTime() {
        return inTime;
    }

    public void setInTime(LocalDateTime inTime) {
        this.inTime = inTime;
    }

    public Vechile getVechile() {
        return vechile;
    }

    public void setVechile(Vechile vechile) {
        this.vechile = vechile;
    }

    public UUID getSlotId() {
        return slotId;
    }

    public void setSlotId(UUID slotId) {
        this.slotId = slotId;
    }

    public boolean isActive() {
        return isActive;
    }

    public void setActive(boolean active) {
        isActive = active;
    }
}

