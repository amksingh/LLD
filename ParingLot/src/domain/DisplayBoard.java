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

        System.out.println("Total Car spot empty are "+getCountOfEmptySpot(VechileType.CAR)+
                " Total Occupied Spot "+getCountOfOccupiedSpots(VechileType.CAR));

        System.out.println("Total Bike spot empty are "+getCountOfEmptySpot(VechileType.BIKE)+
                " Total Occupied Spot "+getCountOfOccupiedSpots(VechileType.BIKE));

        System.out.println("Total Truck spot empty are "+getCountOfEmptySpot(VechileType.TRUCK)+
                " Total Occupied Spot "+getCountOfOccupiedSpots(VechileType.TRUCK));
    }

    public  int getCountOfOccupiedSpots(VechileType type){
        List<Spot> spotList = floor.getSpots();
        int occupiedSpot = (int) spotList.stream().filter(Objects::nonNull)
                .filter(spot -> spot.isOccupied())
                .filter(spot -> spot.getSpotType().equals(type))
                .count();

        return  occupiedSpot;
    }

    public  int getCountOfEmptySpot(VechileType type){
        List<Spot> spotList = floor.getSpots();
        int emptySpot = (int)spotList.stream().filter(Objects::nonNull)
                .filter(spot -> !spot.isOccupied())
                .filter(spot -> spot.getSpotType().equals(type))
                .count();
        return emptySpot;
    }

    public String getId() {
        return id;
    }

    public Floor getFloor() {
        return floor;
    }
}
