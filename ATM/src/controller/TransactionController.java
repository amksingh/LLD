package controller;

import domain.*;
import service.AtmService;
import service.SessionService;
import service.TransactionService;

import java.util.Map;

public class TransactionController {

    private SessionService sessionService;
    private AtmService atmService;
    private TransactionService transactionService;

    public TransactionController(SessionService sessionService, AtmService atmService, TransactionService transactionService) {
        this.sessionService = sessionService;
        this.atmService = atmService;
        this.transactionService = transactionService;
    }

    public Transaction showBalance(String sessionId){
        Session session = sessionService.getSession(sessionId);
        if(session == null){
            return null;
        }
        Atm atm = atmService.getAtm(session.getAtmId());
        if(atm == null){
            return null;
        }
        try{
            atm.selectTransaction(TransactionType.BALANCE);
            atm.processTransaction(0);
            return atm.getLastTransaction();
        }catch(Exception e){
            System.out.println("Invalid operation "+e.getMessage());
            return null;
        }
    }

    public Transaction withdrawBalance(String sessionId, int amount){
        Session session = sessionService.getSession(sessionId);
        if(session == null){
            return null;
        }
        Atm atm = atmService.getAtm(session.getAtmId());
        if(atm == null){
            return null;
        }
        try{
            atm.selectTransaction(TransactionType.WITHRAWAL);
            atm.processTransaction(amount);
            return atm.getLastTransaction();
        }catch(Exception e){
            System.out.println("Invalid operation "+e.getMessage());
            return null;
        }
    }

    public  Transaction depositBalance(String sessionId, Map<Denominations, Integer> notes){
        Session session = sessionService.getSession(sessionId);
        if(session == null){
            return null;
        }
        Atm atm = atmService.getAtm(session.getAtmId());
        if(atm == null){
            return null;
        }
        try{
            atm.selectTransaction(TransactionType.DEPOSIT);
            int amount = calculateTotal(notes);
            atm.processTransaction(amount, notes);
            return atm.getLastTransaction();
        }catch(Exception e){
            System.out.println("Invalid operation "+e.getMessage());
            return null;
        }
    }

    private int calculateTotal(Map<Denominations, Integer> notes) {
        int total = 0;
        total = notes.entrySet().stream()
                .mapToInt(entry -> entry.getKey().getValue() * entry.getValue())
                .sum();

        return total;
    }


}
