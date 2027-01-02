package service;

import domain.Spot;
import domain.VechileType;

import java.util.Map;
import java.util.Objects;
import java.util.concurrent.ConcurrentHashMap;

public class SpotService {

    Map<Integer, Spot> spotMap = new ConcurrentHashMap<>();

    public  void addSpot(Spot spot){
        spotMap.put(spot.getId(), spot);
    }

    public  Spot findSpotByFloorNumberAndVechileType(VechileType type, int floorNumber){
        return spotMap.values().stream()
                .filter(Objects::nonNull)
                .filter(spot -> !spot.isOccupied())
                .filter(spot -> spot.getSpotType().equals(type))
                .filter(spot -> spot.getFloorNumber()==floorNumber)
                .findFirst()
                .orElse(null);
    }

    public  Spot findSpotByVechileType(VechileType type){
        return spotMap.values().stream()
                .filter(Objects::nonNull)
                .filter(spot -> !spot.isOccupied())
                .filter(spot -> spot.getSpotType().equals(type))
                .findFirst()
                .orElse(null);
    }

    public boolean markSpotAsOccupied(Spot spot) {
        boolean isOccupied = spot.tryOccupy();
        if(isOccupied){
            spotMap.put(spot.getId(), spot);
        }else{
            throw new IllegalArgumentException("Spot could not be occupied");
        }
        return  isOccupied;

    }

    public void releaseSpot(Spot spot) {
        spot.releaseSpot();
        spotMap.put(spot.getId(), spot);
    }
}
