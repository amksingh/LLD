package service;

import domain.Direction;
import domain.Intersection;
import domain.IntersectionCycle;
import domain.SignalTiming;
import repository.IntersectionRepository;
import repository.TimingRepository;

import java.time.LocalDateTime;
import java.util.Map;
import java.util.concurrent.*;

public class IntersectionService {

    private IntersectionRepository intersectionRepository;
    private TimingRepository timingRepository;

    private final ScheduledExecutorService scheduler =
            Executors.newScheduledThreadPool(4);

    private final Map<Integer, ScheduledFuture<?>> activeCycles =
            new ConcurrentHashMap<>();

    public IntersectionService(IntersectionRepository intersectionRepository, TimingRepository timingRepository) {
        this.intersectionRepository = intersectionRepository;
        this.timingRepository = timingRepository;
    }

    public void createIntersection(int id, String name) {

        if(intersectionRepository.exists(id)){
            System.out.println("intersection with this id already exists "+id);
            return;
        }

        System.out.println("Creating the intersection with the id and name"+id+"   "+name);

        Intersection intersection = new Intersection(name, id);
        intersectionRepository.save(intersection);

        timingRepository.initializeDefaultTiming(id);

        IntersectionCycle cycle = new IntersectionCycle(id);
        intersectionRepository.updateCycle(id, cycle);

        startAutomaticCyclet(id, Direction.NORTH);


    }

    private void startAutomaticCyclet(int id, Direction direction) {
        System.out.println("starting the intersection automatic cycle");
        Intersection intersection = intersectionRepository.findById(id);
        if(intersection == null){
            System.out.println("there is no valid intersection");
            return;
        }
        if(activeCycles.containsKey(id)){
            System.out.println("cycle is already running");
            return;
        }
        IntersectionCycle cycle = intersectionRepository.findCycleById(id);
        if(cycle == null){
            cycle = new IntersectionCycle(id);
            intersectionRepository.updateCycle(id, cycle);
        }
        cycle.setIsPaused(false);
        intersection.setCyclePaused(false);
        intersection.setAllSignalToRed();

        cycle.setCurrentPhase(direction);
        cycle.setPhaseStartTime(System.currentTimeMillis());

        intersection.setSignalToGreen(direction);

        System.out.println("automatic cycle is started for intersectiion "+id);

        scheduleNextPhase(intersection, cycle);

    }

    private void scheduleNextPhase(Intersection intersection, IntersectionCycle cycle) {
        int id = intersection.getId();
        Direction curDirection = cycle.getCurrentPhase();

        SignalTiming signalTiming = timingRepository.getSignalTiming(id, curDirection);
        int greenDuration = signalTiming.getGreenDuration();
        System.out.println("THE INTERSECTION WITH THE ID IS "+cycle.getCurrentPhase()+"" +
                "is light "+intersection.getTrafficLight(cycle.getCurrentPhase()).getStateName()+"" +
                "with start time "+ LocalDateTime.now());
        //schedule green - yellow
        ScheduledFuture<?> greenFuture = scheduler.schedule(() -> {
            if(cycle.isPaused()){
                return;
            }
            System.out.println("THE INTERSECTION WITH THE ID IS "+cycle.getCurrentPhase()+"" +
                    "is light "+intersection.getTrafficLight(cycle.getCurrentPhase()).getStateName()+"" +
                    "with start time "+ LocalDateTime.now());
            intersection.setSignalToYellow(curDirection);
            ScheduledFuture<?> yellowFuture = scheduler.schedule(() -> {
                if(cycle.isPaused()){
                    return;
                }
                System.out.println("THE INTERSECTION WITH THE ID IS "+cycle.getCurrentPhase()+"" +
                        "is light "+intersection.getTrafficLight(cycle.getCurrentPhase()).getStateName()+"" +
                        "with start time "+ LocalDateTime.now());
                intersection.setSignalToRed(curDirection);
                Direction next = curDirection.next();
                System.out.println(curDirection+"--------------The next Phase is------------"+next);
                cycle.setCurrentPhase(next);
                intersection.setSignalToGreen(next);

                scheduleNextPhase(intersection, cycle);

            },signalTiming.yellow_duration, TimeUnit.SECONDS);
            activeCycles.put(id, yellowFuture);
        },greenDuration, TimeUnit.SECONDS);
        activeCycles.put(id, greenFuture);
    }

    public void stopAutomaticCycle(int intersectionId) {

        ScheduledFuture<?> future = activeCycles.remove(intersectionId);

        if (future != null) {
            future.cancel(false);
        }

        Intersection intersection =
                intersectionRepository.findById(intersectionId);

        if (intersection != null) {
            intersection.setAllSignalToRed();
            intersection.setCyclePaused(true);
        }

        IntersectionCycle cycle =
                intersectionRepository.findCycleById(intersectionId);

        if (cycle != null) {
            cycle.setIsPaused(true);
        }

        System.out.println("Automatic cycle stopped");
    }

    public Intersection getIntersection(int intersectionId) {
        Intersection intersection = intersectionRepository.findById(intersectionId);
        if (intersection == null) {
            System.out.println("Intersection not found: " + intersectionId);
        }
        return intersection;
    }

    public void resumeCycle(int intersectionId){
        Intersection intersection = intersectionRepository.findById(intersectionId);
        if(intersection == null){
            System.out.println("could not find the intersection with this id");
        }
        IntersectionCycle cycle = intersectionRepository.findCycleById(intersectionId);
        if(cycle != null){
            cycle.setIsPaused(false);
            intersection.setCyclePaused(false);
            startAutomaticCyclet(intersectionId, cycle.getPausedAtPhase());
            System.out.println("automatic cycle has been resumend from "+cycle.getPausedAtPhase());
        }

    }

    public  void setSignalToGreen(Direction direction, int intersectionId){
        Intersection intersection = intersectionRepository.findById(intersectionId);
        if(intersection == null){
            System.out.println("no valid intersection is found");
            return;
        }

        intersection.setSignalToGreen(direction);

    }

    public  void setSignalToYellow(Direction direction, int intersectionId){
        Intersection intersection = intersectionRepository.findById(intersectionId);
        if(intersection == null){
            System.out.println("no valid intersection is found");
            return;
        }
        intersection.setSignalToYellow(direction);

    }

    public  void setSignlaToRed(Direction direction, int intesectionId){
        Intersection intersection = intersectionRepository.findById(intesectionId);
        if(intersection == null){
            System.out.println("no valid intersection is found");
        }
        intersection.setSignalToRed(direction);
    }

    public void setSignalToOff(Direction direction, int intersectionId){
        Intersection  intersection = intersectionRepository.findById(intersectionId);
        if(intersection == null){
            System.out.println("no valid intersection is found");
            return;
        }
        intersection.setSignalToOff(direction);
    }

}
