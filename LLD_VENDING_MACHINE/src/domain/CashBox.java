package domain;

import java.util.Arrays;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Map;

public class CashBox {

    private int vendingMachineId;
    private Map<Denomination, Integer> denominationIntegerMap;
    private int totalAmount;

    public CashBox(Map<Denomination, Integer> denominationIntegerMap, int totalAmount, int vendingMachineId) {
        this.denominationIntegerMap = denominationIntegerMap;
        this.totalAmount = totalAmount;
        this.vendingMachineId = vendingMachineId;
    }

    public  void  calculateTotalAmount(){
        int amount = 0;
        for(Map.Entry<Denomination, Integer> entry : denominationIntegerMap.entrySet()){
            int curVal = entry.getKey().getValue();
            int count = entry.getValue();
            amount += curVal * count;
        }
        this.totalAmount += amount;
    }

    public  int getTotalAmount(){
        return this.totalAmount;
    }

    public  void addMoney(Denomination denomination, int count){
        this.denominationIntegerMap.put(denomination, denominationIntegerMap.getOrDefault(denomination, 0)+count);
        calculateTotalAmount();
    }

    public  void deductMoney(Denomination denomination, int count){
        int curCount = denominationIntegerMap.getOrDefault(denomination, 0);
        if(curCount > count){
            denominationIntegerMap.put((denomination, curCount - count);
        }else{
            System.out.println("not sufficient amoutn is available");
        }
    }

    public  Map<Denomination, Integer> calculateChange(int amount){
        Map<Denomination, Integer> change = new HashMap<>();
        Denomination[] money = Denomination.values();
        Arrays.sort(money, Comparator.comparingInt(Denomination::getValue).reversed());
        int remainingAmount = amount;
        for(Denomination denomination : money){
            int curCount = denominationIntegerMap.getOrDefault(denomination, 0);
            if(curCount > 0 && remainingAmount > denomination.getValue()){
                int countNeeded = (remainingAmount/denomination.getValue());
                int countToUse = Math.min(curCount, countNeeded);

                remainingAmount -= remainingAmount - countToUse * denomination.getValue();
               change.put(denomination, countToUse);

            }
        }
        return change;

    }
}
