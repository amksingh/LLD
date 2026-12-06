package main;

import controller.EntryController;
import domain.Slot;
import domain.Vechile;
import domain.VechileType;
import repository.SlotRepository;
import repository.TicketRepository;
import service.SlotService;
import service.TicketService;

public class ParkingSimulator {

    public static void main(String[] args) {
        System.out.println("This is the parking simulator");
        SlotRepository slotRepository = new SlotRepository();
        TicketRepository ticketRepository = new TicketRepository();
        SlotService slotService = new SlotService(slotRepository);
        TicketService ticketService = new TicketService(ticketRepository);

        System.out.println("Add the slot to the parking");
        for(int i = 0; i < 10; i++){
            Slot slot1 = new Slot(VechileType.CAR);
            Slot slot2 = new Slot(VechileType.BIKE);
            slotRepository.save(slot1);
            slotRepository.save(slot2);
        }
        EntryController entryController = new EntryController(slotService, ticketService);

        for(int i = 0; i < 2; i++){
            System.out.println("Total Available slots are "+slotService.getCountOfAvailableSlots());
            Vechile vechile = new Vechile("BR10AG480"+i, VechileType.CAR);

            EntryController.EntryResult result = entryController.enterVechile(vechile);
            if(result.isSucess()){
                System.out.println("Vechile enterd the permise successfult with ticket id");
            }else{
                System.out.println("Service could not be provided currently");
            }
            System.out.println("Total Available slots are "+slotService.getCountOfAvailableSlots());

        }
    }
}
