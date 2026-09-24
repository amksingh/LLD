package controller;

import service.AtmService;

public class AtmController {

    private AtmService atmService;

    public AtmController(AtmService atmService) {
        this.atmService = atmService;
    }

    public void bringOnline(String atmId){
        atmService.bringOnline(atmId);
    }

    public void takeOffline(String atmId){
        atmService.takeOffline(atmId);
    }

    public int auditCash(String atmId){
        return atmService.auditCash(atmId);
    }
}
