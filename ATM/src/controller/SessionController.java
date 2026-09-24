package controller;

import domain.Atm;
import domain.Session;
import service.AtmService;
import service.SessionService;

public class SessionController {

    private SessionService sessionService;
    private AtmService atmService;


    public SessionController(SessionService sessionService, AtmService atmService) {
        this.sessionService = sessionService;
        this.atmService = atmService;
    }

    public Session startSession(String atmId){
        Atm atm = atmService.getAtm(atmId);
        if(atm == null){
            return null;
        }
        return atm.getCurrentSession();
    }

    public void endSession(String atmId){
        Atm atm = atmService.getAtm(atmId);
        if(atm == null){
            return;
        }
        try{
            atm.endSession();
        }catch(Exception e){
            System.out.println("Invalid operstaion "+e.getMessage());
        }
    }
}
