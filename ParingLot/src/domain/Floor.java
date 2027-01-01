package domain;

import java.util.ArrayList;
import java.util.List;

public class Floor {
    private int floorNumber;
    private List<Spot> spots;

    public Floor(int floorNumber) {
        this.floorNumber = floorNumber;
        this.spots = new ArrayList<>();
    }

    public  void addSpots(Spot spot){
        this.spots.add(spot);
    }

    public int getFloorNumber() {
        return floorNumber;
    }

    public List<Spot> getSpots() {
        return spots;
    }
}
