package service;

import domain.Slot;
import domain.VechileType;
import repository.SlotRepository;

import java.util.Optional;

public class SlotService {

    private SlotRepository slotRepository;

    public SlotService(SlotRepository slotRepository) {
        this.slotRepository = slotRepository;
    }

    public Slot getAvailableSlot(VechileType vechileType) {
        Slot slot = slotRepository.getAvailableSlots(vechileType).orElse(null);
        return slot;
    }

    public  void releaseSlot(Slot slot){
        slot.setOccupied(false);
        slotRepository.save(slot);
    }

    public  int   getCountOfAvailableSlots(){
        return slotRepository.getCountOfAvailableSlots();
    }

    public  void createSlot(Slot slot){
        slotRepository.save(slot);
    }


    public Optional<Slot> allocateAvailableSlot(
        VechileType vechileType) {

    return slotRepository.allocateAvailableSlot(vechileType);
    }
}
