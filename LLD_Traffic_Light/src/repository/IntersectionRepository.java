package repository;

import domain.Intersection;
import domain.IntersectionCycle;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public class IntersectionRepository {
    private Map<Integer, Intersection> intersectionMap = new ConcurrentHashMap<>();
    private Map<Integer, IntersectionCycle> intersectionCycleMap = new ConcurrentHashMap<>();

    public boolean exists(int id) {
        return intersectionMap.containsKey(id);
    }

    public void save(Intersection intersection) {
        System.out.println("saving the intersection");
        intersectionMap.put(intersection.getId(), intersection);
    }

    public void updateCycle(int id, IntersectionCycle cycle) {
        intersectionCycleMap.put(id, cycle);
    }

    public Intersection findById(int id) {
        return intersectionMap.get(id);
    }

    public IntersectionCycle findCycleById(int id) {
        return intersectionCycleMap.get(id);
    }
}
