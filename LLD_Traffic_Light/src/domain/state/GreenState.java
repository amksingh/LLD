package domain.state;

import domain.TrafficLight;

import javax.management.InstanceNotFoundException;

public class GreenState implements TrafficLightState {
    @Override
    public void turnGreen(TrafficLight trafficLight) {
        System.out.println("Traffic light of direction "+trafficLight.getDirection()+"" +
                "is already in green state");
    }

    @Override
    public void turnRed(TrafficLight trafficLight) {
        throw new InvalidStateTransitionException("Green", "Red");
    }

    @Override
    public void turnYellow(TrafficLight trafficLight) {
        trafficLight.setCurrentState(new YellowState());
        System.out.println("Traffic light of direction "+trafficLight.getDirection()+"" +
                "from green to yellow");
    }

    @Override
    public void turnOff(TrafficLight trafficLight) {
        System.out.println("Traffic light of direction "+trafficLight.getDirection()+"" +
                "from green to Off state");
    }

    @Override
    public String getStateName() {
        return "Green";
    }

    @Override
    public boolean canTransitionTo(TrafficLightState state) {
        return state instanceof YellowState || state instanceof OffState;
    }
}
