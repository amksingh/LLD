package service;

import domain.Direction;
import domain.EmergencyRequest;
import domain.Intersection;
import repository.EmergencyRepository;

import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

public class EmergencyService {

    private EmergencyRepository emergencyRepository;
    private IntersectionService intersectionService;
    ScheduledExecutorService scheduledExecutorService = Executors.newScheduledThreadPool(2);
    public EmergencyService(EmergencyRepository emergencyRepository, IntersectionService intersectionService) {
        this.emergencyRepository = emergencyRepository;
        this.intersectionService = intersectionService;
    }

    public void requestEmergency(int intersectionId, Direction direction, int duration){
        System.out.println("creating the emergency request for the direction"+ direction);
        int nextId =emergencyRepository.getNextId();
        EmergencyRequest request = new EmergencyRequest(nextId, intersectionId, direction, duration);
        emergencyRepository.save(request);
        intersectionService.stopAutomaticCycle(intersectionId);
        intersectionService.setSignalToGreen(direction, intersectionId);
        intersectionService.getIntersection(intersectionId).setEmergencyMode(true);
        intersectionService.getIntersection(intersectionId).setEmergencyDirection(direction);

        System.out.println("emergency request process ");

        scheduledExecutorService.schedule(() ->{
            Intersection intersection = intersectionService.getIntersection(intersectionId);
            intersection.setEmergencyDirection(null);
            intersection.setEmergencyMode(false);
            intersectionService.resumeCycle(intersectionId);
            request.setActive(false);
            emergencyRepository.save(request);
        }, duration, TimeUnit.SECONDS);

    }
}
