package domain.state;

import domain.TrafficLight;

public class OffState implements TrafficLightState {
    @Override
    public void turnGreen(TrafficLight trafficLight) {
        System.out.println("Traffic light of direction "+trafficLight.getDirection()+"" +
                "from off to green");
        trafficLight.setCurrentState(new GreenState());
    }

    @Override
    public void turnRed(TrafficLight trafficLight) {
        System.out.println("Traffic light of direction "+trafficLight.getDirection()+"" +
                "from off to red");
        trafficLight.setCurrentState(new RedState());
    }

    @Override
    public void turnYellow(TrafficLight trafficLight) {
        System.out.println("Traffic light of direction "+trafficLight.getDirection()+"" +
                "from off to yellow");
        trafficLight.setCurrentState(new YellowState());
    }

    @Override
    public void turnOff(TrafficLight trafficLight) {
        System.out.println("Traffic light of direction "+trafficLight.getDirection()+"" +
                "already in off state");
    }

    @Override
    public String getStateName() {
        return "OFF";
    }

    @Override
    public boolean canTransitionTo(TrafficLightState state) {
        return true;
    }
}
