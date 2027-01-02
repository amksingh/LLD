package domain.paymentStrategy;

import java.util.Random;

public class UpiPayment implements  PaymentStrategy{
    @Override
    public boolean pay(int amount) {
        Random random = new Random();
        int val = (int) (random.nextDouble()*10);
        if(val < 9){
            System.out.println("payment successfully completed");
            return true;
        }
        System.out.println("payment failed due to some error please try again");
        return false;
    }
}
