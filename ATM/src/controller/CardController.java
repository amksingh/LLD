package controller;

import domain.Atm;
import domain.exception.InvalidAtmOperationException;
import service.AtmService;
import service.CardService;

public class CardController {

    private CardService cardService;
    private AtmService atmService;

    public CardController(CardService cardService, AtmService atmService) {
        this.cardService = cardService;
        this.atmService = atmService;
    }

    public boolean insertCard(String atmId, String cardId){
        Atm atm = atmService.getAtm(atmId);
        if(atm == null){
            return false;
        }
        try{
            atm.insertCard(cardId);
            return true;
        }catch (InvalidAtmOperationException ex){
            System.out.println("Invalid operation "+ex
                    .getMessage());
            return false;
        }
    }

    public void ejectCard(String atmId){
        Atm atm = atmService.getAtm(atmId);
        if(atm == null){
            return ;
        }
        try{
            atm.ejectCard();

        }catch (Exception ex){
            System.out.println("Invalid operation  "+ex.getMessage());
        }
    }

    public boolean authenticateCard(String atmId, String pin, String cardId){
        Atm atm = atmService.getAtm(atmId);
        if(atm == null){
            return false;
        }
        try{
            atm.enterPin(cardId, pin);
            return true;
        } catch (Exception e) {
            System.out.println("Invalid operation "+e.getMessage());
            return false;
        }
    }
}
