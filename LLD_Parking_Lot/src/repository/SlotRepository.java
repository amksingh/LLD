package repository;

import domain.Slot;
import domain.VechileType;

import java.util.*;
import java.util.concurrent.ConcurrentHashMap;

public class SlotRepository {
    Map<UUID, Slot> map = new ConcurrentHashMap<>();


    public Optional<Slot> getAvailableSlots(VechileType vechileType) {
        Optional<Slot> slot = map.values().stream()
        .filter(slot1 -> !slot1.isOccupied())
        .filter(slot1 -> slot1.getSlotType() == vechileType)
        .findFirst();
        return slot;
    }

    public  Optional<Slot> allocateAvailableSlot(VechileType type){
        return map.values().stream()
        .filter(slot -> slot.getSlotType() == type)
        .filter(slot -> slot.tryOccupy())
        .findFirst();
    }

    public  void save(Slot slot){
        map.put(slot.getId(), slot);
    }


    public int getCountOfAvailableSlots() {
        int count = (int)map.values().stream().filter(slot -> !slot.isOccupied()).count();
        return count;
    }
}
