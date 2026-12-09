package domain;

import domain.state.RedState;
import domain.state.TrafficLightState;

public class TrafficLight {

    private Direction direction;
    private TrafficLightState currentState;

    public TrafficLight(Direction direction) {
        this.direction = direction;
        this.currentState = new RedState();
        System.out.println("Traffic light created for direction "+direction+" ans current state "+currentState.getStateName());
    }

    public Direction getDirection() {
        return direction;
    }

    public TrafficLightState getCurrentState() {
        return currentState;
    }

    public void setCurrentState(TrafficLightState currentState) {
        this.currentState = currentState;
    }

    public  void turnGreen(){
        currentState.turnGreen(this);
    }

    public  void turnRed(){
        currentState.turnRed(this);
    }

    public  void turnYellow(){
        currentState.turnYellow(this);
    }

    public  void turnOff(){
        currentState.turnOff(this);
    }

    public  String getStateName(){
        return currentState.getStateName();
    }

    public  boolean canTransitionTo(TrafficLightState state){
        return currentState.canTransitionTo(state);
    }
}
