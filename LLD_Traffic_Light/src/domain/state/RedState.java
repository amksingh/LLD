package domain.state;

import domain.TrafficLight;

public class RedState implements  TrafficLightState{
    @Override
    public void turnGreen(TrafficLight trafficLight) {
        trafficLight.setCurrentState(new GreenState());
        System.out.println("Traffic light of direction "+trafficLight.getDirection()+"" +
                "from red to green");
    }

    @Override
    public void turnRed(TrafficLight trafficLight) {
        System.out.println("traffic light of direction "+trafficLight.getDirection()+"" +
                "already in red state");
    }

    @Override
    public void turnYellow(TrafficLight trafficLight) {
        throw new InvalidStateTransitionException("Red","Yellow");
    }

    @Override
    public void turnOff(TrafficLight trafficLight) {
        trafficLight.setCurrentState(new OffState());
        System.out.println("Traffic light of direction "+trafficLight.getDirection()+"" +
                "is changed from red to off state");
    }

    @Override
    public String getStateName() {
        return "RED";
    }

    @Override
    public boolean canTransitionTo(TrafficLightState state) {
        return state instanceof GreenState || state instanceof OffState;
    }
}
