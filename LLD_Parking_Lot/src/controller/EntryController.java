package controller;

import domain.Slot;
import domain.Ticket;
import domain.Vechile;
import service.SlotService;
import service.TicketService;

import java.util.UUID;

public class EntryController {

    private SlotService slotService;
    private TicketService ticketService;

    public EntryController(SlotService slotService, TicketService ticketService) {
        this.slotService = slotService;
        this.ticketService = ticketService;
    }

    public   EntryResult enterVechile(Vechile vechile){
        System.out.println("Vechile with number plate entered the parking "+vechile.getNumberPlate());
        Slot slot = slotService.getAvailableSlot(vechile.getVechileType());
        if(slot == null){
            System.out.println("No slots are available");
            return  new EntryResult(null, vechile, false);
        }
        slotService.allocateSlot(slot);
        Ticket ticket = ticketService.generateTicket(vechile, slot.getId());
        System.out.println("Ticket is successfully generated with the id "+ticket.getId());
        return new EntryResult(ticket, vechile, true);
    }

    public static class EntryResult {
        private Ticket ticket;
        private  Vechile vechile;
        private  boolean isSucess;

        public EntryResult(Ticket ticket, Vechile vechile, boolean isSucess) {
            this.ticket = ticket;
            this.vechile = vechile;
            this.isSucess = isSucess;
        }

        public boolean isSucess(){
            return this.isSucess;
        }

        public  UUID getTicketId(){
            return this.ticket.getId();
        }
    }
}
