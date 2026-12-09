package domain;

public class SignalTiming {

    private  int intersectionId;
    private Direction direction;
    private int greenDuration;

    public static final int yellow_duration = 3;

    public SignalTiming(int intersectionId, Direction direction, int greenDuration) {
        this.intersectionId = intersectionId;
        this.direction = direction;
        this.greenDuration = greenDuration;
    }

    public int getIntersectionId() {
        return intersectionId;
    }

    public Direction getDirection() {
        return direction;
    }

    public int getGreenDuration() {
        return greenDuration;
    }

    public void setDirection(Direction direction) {
        this.direction = direction;
    }

    public void setGreenDuration(int greenDuration) {
        this.greenDuration = greenDuration;
    }

    public int calculateRedDuration(SignalTiming[] timings){
        int redDuration = 0;
        for(SignalTiming signalTiming : timings){
            if(signalTiming != null && signalTiming.getDirection() != this.direction){
                redDuration += yellow_duration + signalTiming.getGreenDuration();
            }
        }
        return redDuration;
    }

}
