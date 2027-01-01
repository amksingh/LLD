package domain;

import java.util.List;
import java.util.Objects;

public class DisplayBoard {

    private  String id;
    private Floor floor;

    public DisplayBoard(String id, Floor floor) {
        this.id = id;
        this.floor = floor;
    }

    public  void displaySpotStatus(){
        List<Spot> spotList = floor.getSpots();
        int occupiedSpot = (int) spotList.stream().filter(Objects::nonNull)
                .filter(spot -> spot.isOccupied())
                .count();
        int emptySpot = (int)spotList.stream().filter(Objects::nonNull)
                .filter(spot -> !spot.isOccupied())
                .count();
        System.out.println("Total Number of Empty Spots are "+emptySpot+" Total Number of Occupied Spot "+occupiedSpot);

    }
}
