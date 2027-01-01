package domain;

public class Spot {

    private int id;
    private VechileType spotType;
    private boolean isOccupied;
    private int floorNumber;

    public Spot(int id, VechileType spotType, int floorNumber) {
        this.id = id;
        this.spotType = spotType;
        this.isOccupied = false;
        this.floorNumber = floorNumber;
    }

    public  void markAsOccupied(){
        this.isOccupied = true;
    }
    public  void releaseSpot(){
        this.isOccupied = false;
    }

    public int getId() {
        return id;
    }

    public VechileType getSpotType() {
        return spotType;
    }

    public boolean isOccupied() {
        return isOccupied;
    }

    public int getFloorNumber() {
        return floorNumber;
    }


}
