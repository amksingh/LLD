package controller;

import domain.Direction;
import repository.TimingRepository;

public class TimingController {

    private TimingRepository timingRepository = new TimingRepository();

    public TimingController(TimingRepository timingRepository) {
        this.timingRepository = timingRepository;
    }

    public  void setTiming(int intersectionId, Direction direction, int duration){
        timingRepository.initializeDefaultTiming(intersectionId);
    }
}
