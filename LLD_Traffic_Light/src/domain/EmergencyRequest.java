package domain;

public class EmergencyRequest {

    private  int id;
    private int intersectionId;
    private Direction direction;
    private int duration;
    private  boolean isActive;
    private long requestTime;

    public EmergencyRequest(int id, int intersectionId, Direction direction, int duration) {
        this.id = id;
        this.intersectionId = intersectionId;
        this.direction = direction;
        this.duration = duration;
        this.isActive = true;
        this.requestTime = System.currentTimeMillis();
        System.out.println("Emergency request created: ID=" + id + ", Intersection=" + intersectionId +
                ", Direction=" + direction + ", Duration=" + duration + "s");
    }

    public int getId() {
        return id;
    }

    public int getIntersectionId() {
        return intersectionId;
    }

    public Direction getDirection() {
        return direction;
    }

    public int getDuration() {
        return duration;
    }

    public boolean isActive() {
        return isActive;
    }

    public long getRequestTime() {
        return requestTime;
    }

    public void setDuration(int duration) {
        this.duration = duration;
    }

    public void setActive(boolean active) {
        isActive = active;
    }

    public  boolean isExpired(){
        long curTime = System.currentTimeMillis();
        long elapsedTime = (curTime - requestTime)/1000;
        return elapsedTime >= duration;
    }
}
