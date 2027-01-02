package domain.feeStrategy;

import domain.Ticket;

import java.time.Duration;
import java.time.LocalDateTime;

public class HourlyFeeStrategy implements  FeeStrategy{
    @Override
    public void setRate(int amount) {
        this.hourlyRate = amount;
    }

    private  int hourlyRate;

    public HourlyFeeStrategy(int hourlyRate) {
        this.hourlyRate = hourlyRate;
    }

    @Override
    public int calculateAmount(Ticket ticket) {
        System.out.println("Calculating the amount for the ticket");
        if(ticket != null && ticket.getEntryTime() != null){
            Duration duration = Duration.between(ticket.getEntryTime(), LocalDateTime.now());
            long billableHours = (duration.toMinutes() + 59)/60;
            return (int) (billableHours * hourlyRate);
        }
       throw new IllegalArgumentException("Please check the ticket invalid data");
    }

    public  void setHourlyRate(int rate){
        this.hourlyRate = rate;
    }
}
