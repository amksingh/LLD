package repository;

import domain.EmergencyRequest;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public class EmergencyRepository {
    Map<Integer, EmergencyRequest> map = new ConcurrentHashMap<>();
    private int nextId = 1;
    public int getNextId() {
        return nextId++;
    }

    public void save(EmergencyRequest request) {
        map.put(request.getId(), request);
    }
}
