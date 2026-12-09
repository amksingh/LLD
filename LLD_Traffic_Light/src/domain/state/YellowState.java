package domain.state;

import domain.TrafficLight;

public class YellowState implements TrafficLightState {
    @Override
    public void turnGreen(TrafficLight trafficLight) {
        throw new InvalidStateTransitionException("yellow", "green");
    }

    @Override
    public void turnRed(TrafficLight trafficLight) {
        System.out.println("Traffic light of direction "+trafficLight.getDirection()+"" +
                "from Yellow to Red");
        trafficLight.setCurrentState(new RedState());
    }

    @Override
    public void turnYellow(TrafficLight trafficLight) {
        System.out.println("Traffic light of direction "+trafficLight.getDirection()+"" +
                "already in yellow state");
    }

    @Override
    public void turnOff(TrafficLight trafficLight) {
        System.out.println("Traffic light of direction "+trafficLight.getDirection()+"" +
                "from yellow  to off");
        trafficLight.setCurrentState(new OffState());
    }

    @Override
    public String getStateName() {
        return "Yellow";
    }

    @Override
    public boolean canTransitionTo(TrafficLightState state) {
        return state instanceof RedState || state instanceof OffState;
    }
}
