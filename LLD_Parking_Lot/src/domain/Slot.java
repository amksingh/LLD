package domain;

import java.util.UUID;

public class Slot {

    private UUID id;
    private VechileType slotType;
    private boolean isOccupied;

    public Slot(VechileType slotType) {
        this.slotType = slotType;
        this.id = UUID.randomUUID();
        this.isOccupied = false;
    }

    public UUID getId() {
        return id;
    }


    public VechileType getSlotType() {
        return slotType;
    }

    public boolean isOccupied() {
        return isOccupied;
    }

    public void setOccupied(boolean occupied) {
        isOccupied = occupied;
    }

    public synchronized  boolean tryOccupy(){
        if(isOccupied){
            return false;
        }
        isOccupied = true;
        return true;
    }

}
