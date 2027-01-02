package domain;

import java.util.ArrayList;
import java.util.List;

public class ParkingLot {
    private  String name;
    private  String location;
    private List<Floor> floorList;

    public ParkingLot(String name, String location) {
        this.name = name;
        this.location = location;
        this.floorList = new ArrayList<>();
    }

    public  void addFloor(Floor floor){
        this.floorList.add(floor);
    }

}
