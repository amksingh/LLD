import controller.IntersectionController;
import controller.TimingController;
import domain.Direction;
import repository.EmergencyRepository;
import repository.IntersectionRepository;
import repository.TimingRepository;
import service.EmergencyService;
import service.IntersectionService;

public class TrafficSignalStimulation {

    public static void main(String[] args) {
        EmergencyRepository emergencyRepository = new EmergencyRepository();
        IntersectionRepository intersectionRepository = new IntersectionRepository();
        TimingRepository timingRepository = new TimingRepository();

        IntersectionService intersectionService = new IntersectionService(intersectionRepository, timingRepository);
        EmergencyService emergencyService = new EmergencyService(emergencyRepository, intersectionService);

        IntersectionController intersectionController = new IntersectionController(intersectionService);

        TimingController timingController = new TimingController(timingRepository);
        timingController.setTiming(1, Direction.NORTH, 30);

        intersectionController.createIntersection(1, "Noida");



    }
}
