package repository;

import domain.Direction;
import domain.SignalTiming;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public class TimingRepository {
    private Map<String, SignalTiming> signalTimingMap = new ConcurrentHashMap<>();

    public void initializeDefaultTiming(int id) {
        System.out.println("all timing is intiallized");
        for(Direction direction : Direction.values()){
            SignalTiming timing = new SignalTiming(id, direction, 10);
            save(timing);
        }
    }

    private void save(SignalTiming timing) {
        String key = timing.getIntersectionId()+"_"+timing.getDirection();
        signalTimingMap.put(key, timing);
        System.out.println("signal timing is save for key :"+key);
    }

    public SignalTiming getSignalTiming(int id, Direction curDirection) {
        String key = id+"_"+curDirection;
        return signalTimingMap.get(key);

    }
}
