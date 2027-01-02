package service;

import domain.DisplayBoard;
import domain.Floor;
import domain.Spot;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public class FloorService {
    private Map<Integer, Floor> floorMap = new ConcurrentHashMap<>();
   private Map<Integer, DisplayBoard> boardMap = new ConcurrentHashMap<>();

    public FloorService() {

    }

    public  void addFloor(Floor floor){
        floorMap.put(floor.getFloorNumber(), floor);
    }

    public  void  displayFloorSpotStatus(int floorNumber){
        DisplayBoard board = boardMap.get(floorNumber);
        if(board == null){
            throw new IllegalArgumentException("No display board found for this floor");
        }
        board.displaySpotStatus();
    }

    public  void addSpots(Spot spot, int floorNumber){
        Floor floor = floorMap.get(floorNumber);
        if(floor == null){
            throw new IllegalArgumentException("Floor number is invalid");
        }
        floor.addSpots(spot);
    }


    public void addDisplayBoard(DisplayBoard displayBoard) {
        boardMap.put(displayBoard.getFloor().getFloorNumber(), displayBoard);
    }
}
