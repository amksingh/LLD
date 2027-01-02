package service;

import domain.Ticket;
import domain.Vechile;
import domain.VechileType;
import domain.feeStrategy.FeeStrategy;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public class FeeService {

    private Map<VechileType , Integer> fixedCharges = new ConcurrentHashMap<>();
    private  Map<VechileType, Integer> hourlyCharges = new ConcurrentHashMap<>();

    private FeeStrategy hourlyStartegy;
    private  FeeStrategy fixedStrategy;

    public FeeService(FeeStrategy hourlyStartegy, FeeStrategy fixedStrategy) {
        this.hourlyStartegy = hourlyStartegy;
        this.fixedStrategy = fixedStrategy;
    }

    public int findFixedChargesByVechileType(VechileType type){
        return fixedCharges.get(type);
    }

    public  int findHourlyChargesByVechileType(Vechile type){
        return hourlyCharges.get(type);
    }

    public int calculateMinAmount(Ticket ticket) {
        VechileType type = ticket.getVechile().getVechileType();
        fixedStrategy.setRate(fixedCharges.get(type));
        hourlyStartegy.setRate(hourlyCharges.get(type));
        int fixedAmont = fixedStrategy.calculateAmount(ticket);
        int hourlyAmount = hourlyStartegy.calculateAmount(ticket);
        return Math.min(fixedAmont, hourlyAmount);
    }

    public  void addFixedCharges(VechileType type, int rate){
        this.fixedCharges.put(type, rate);
    }

    public  void addHourlyCharges(VechileType type, int rate){
        this.hourlyCharges.put(type, rate);
    }
}
