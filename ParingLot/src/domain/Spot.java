package domain;

import java.util.concurrent.atomic.AtomicBoolean;

public class Spot {

    private int id;
    private VechileType spotType;
    private AtomicBoolean isOccupied;
    private int floorNumber;

    public Spot(int id, VechileType spotType, int floorNumber) {
        this.id = id;
        this.spotType = spotType;
        this.isOccupied = new AtomicBoolean(false);
        this.floorNumber = floorNumber;
    }

    public  boolean tryOccupy(){
        return isOccupied.compareAndSet(false, true);
    }
    public  void releaseSpot(){
        this.isOccupied.set(false);
    }

    public int getId() {
        return id;
    }

    public VechileType getSpotType() {
        return spotType;
    }

    public boolean isOccupied() {
        return isOccupied.get();
    }

    public int getFloorNumber() {
        return floorNumber;
    }


}
