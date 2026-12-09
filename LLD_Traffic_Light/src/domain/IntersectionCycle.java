package domain;

public class IntersectionCycle {

    private  int intersectionId;
    private  Direction currentPhase;
    private  boolean isPaused;
    private  Direction pausedAtPhase;
    private long phaseStartTime;
    private long pausedStartTime;
    private long totalPausedTime;

    public IntersectionCycle(int intersectionId) {
        this.intersectionId = intersectionId;
        this.currentPhase = Direction.NORTH;
        this.isPaused = false;
        this.pausedAtPhase = null;
        this.phaseStartTime = System.currentTimeMillis();
        this.pausedStartTime = 0;
        this.totalPausedTime = 0;
        System.out.println("Intersection cycle has been created for the intersection id "+intersectionId);
    }

    public int getIntersectionId() {
        return intersectionId;
    }

    public Direction getCurrentPhase() {
        return currentPhase;
    }

    public boolean isPaused() {
        return isPaused;
    }

    public Direction getPausedAtPhase() {
        return pausedAtPhase;
    }

    public long getPhaseStartTime() {
        return phaseStartTime;
    }

    public long getPausedStartTime() {
        return pausedStartTime;
    }

    public long getTotalPausedTime() {
        return totalPausedTime;
    }

    public long getPhaseElapsedTime(){
        if(isPaused){
            return pausedStartTime - phaseStartTime;
        }else{
            return System.currentTimeMillis() - phaseStartTime - totalPausedTime;
        }
    }

    public  long phaseRemainingTime(int phaseDurationSeconds){
        long elapsed = getPhaseElapsedTime();
        long remainingTime = (phaseDurationSeconds * 1000) - elapsed;
        return Math.max(0, remainingTime);
    }

    public long getTotalPauseTime(){
        if(isPaused){
            return totalPausedTime + (System.currentTimeMillis() - pausedStartTime);
        }
        return totalPausedTime;
    }


    public void setIsPaused(boolean value) {
        this.isPaused = value;
    }

    public void setCurrentPhase(Direction direction) {
        this.currentPhase = direction;
    }

    public void setPhaseStartTime(long l) {
        this.phaseStartTime = l;
    }
}
