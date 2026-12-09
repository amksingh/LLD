package domain;

import java.util.HashMap;
import java.util.Map;

public class Intersection {

    private int id;
    private String name;
    private Map<Direction, TrafficLight> trafficLightMap = new HashMap<>();
    private  boolean isEmergencyMode;
    private Direction emergencyDirection;
    private boolean isCyclePaused;

    public Intersection(String name, int id) {
        this.name = name;
        this.id = id;
        for(Direction direction : Direction.values()){
            trafficLightMap.put(direction, new TrafficLight(direction));
        }
        this.isEmergencyMode = false;
        this.isCyclePaused = false;
        this.emergencyDirection = null;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public Map<Direction, TrafficLight> getTrafficLightMap() {
        return trafficLightMap;
    }

    public boolean isEmergencyMode() {
        return isEmergencyMode;
    }

    public Direction getEmergencyDirection() {
        return emergencyDirection;
    }

    public boolean isCyclePaused() {
        return isCyclePaused;
    }

    public void setEmergencyMode(boolean emergencyMode) {
        isEmergencyMode = emergencyMode;
    }

    public void setEmergencyDirection(Direction emergencyDirection) {
        this.emergencyDirection = emergencyDirection;
    }

    public void setCyclePaused(boolean cyclePaused) {
        isCyclePaused = cyclePaused;
    }

    public  TrafficLight getTrafficLight(Direction direction){
        return trafficLightMap.get(direction);
    }

    public  void setAllSignalToRed(){
        for(TrafficLight light : trafficLightMap.values()){
            if(light != null){
                if("Green".equalsIgnoreCase(light.getStateName())){
                    light.turnYellow();
                    light.turnRed();
                }else if("Yellow".equalsIgnoreCase(light.getStateName())){
                    light.turnRed();
                }else if("OFF".equalsIgnoreCase(light.getStateName())){
                    light.turnRed();
                }else{
                    light.turnRed();
                }
            }
        }
        System.out.println("All the traffic signal is set to red");
    }

    public  void setSignalToGreen(Direction direction){
        TrafficLight light = trafficLightMap.get(direction);
        if(light != null){
            light.turnGreen();
        }
        System.out.println("set to green for intersection id "+this.id);
    }

    public  void setSignalToRed(Direction direction){
        TrafficLight light = trafficLightMap.get(direction);
        if(light != null){
            light.turnRed();
        }
        System.out.println("set to red for intersection id "+this.id);
    }

    public  void setSignalToYellow(Direction direction){
        TrafficLight light = trafficLightMap.get(direction);
        if(light != null){
            light.turnYellow();
        }
        System.out.println("set to yellow for intersection id "+this.id);
    }

    public  void setSignalToOff(Direction direction){
        TrafficLight light = trafficLightMap.get(direction);
        if(light != null){
            light.turnOff();
        }
        System.out.println("set to green for intersection id "+this.id);
    }



}
