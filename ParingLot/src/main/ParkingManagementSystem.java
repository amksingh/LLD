package main;

import domain.*;
import domain.feeStrategy.FixedFeeStrategy;
import domain.feeStrategy.HourlyFeeStrategy;
import domain.paymentStrategy.CashPayment;
import domain.paymentStrategy.UpiPayment;
import service.*;

public class ParkingManagementSystem {

    public static void main(String[] args) {
        Spot spot = new Spot(1001, VechileType.BIKE, 1);
        Spot spot1 = new Spot(1002, VechileType.BIKE, 1);
        Spot spot2 = new Spot(1003, VechileType.CAR, 1);
        Spot spot3 = new Spot(1004, VechileType.TRUCK, 1);

        Floor floor = new Floor(1);
        floor.addSpots(spot);
        floor.addSpots(spot1);
        floor.addSpots(spot2);
        floor.addSpots(spot3);

        FeeService feeService = new FeeService(new HourlyFeeStrategy(0), new FixedFeeStrategy(0));
        PaymentService paymentService = new PaymentService();
        FloorService floorService = new FloorService();
        SpotService spotService = new SpotService();
        TicketService ticketService = new TicketService();

        feeService.addFixedCharges(VechileType.CAR, 500);
        feeService.addFixedCharges(VechileType.TRUCK, 1000);
        feeService.addFixedCharges(VechileType.BIKE, 300);

        feeService.addHourlyCharges(VechileType.CAR, 50);
        feeService.addHourlyCharges(VechileType.BIKE, 20);
        feeService.addHourlyCharges(VechileType.TRUCK, 100);

        floorService.addFloor(floor);
        DisplayBoard displayBoard = new DisplayBoard("Floor_1", floor);
        floorService.addDisplayBoard(displayBoard);
        spotService.addSpot(spot);
        spotService.addSpot(spot1);
        spotService.addSpot(spot2);
        spotService.addSpot(spot3);

        ParkingService parkingService = new ParkingService(floorService, paymentService, spotService, ticketService, feeService);
        floorService.displayFloorSpotStatus(1);
        Vechile vechile = new Vechile("BR10D8037", VechileType.CAR);
        Vechile vechile1 = new Vechile("UKO7FR2022", VechileType.BIKE);

        Ticket ticket = parkingService.entryFlow(vechile);
        floorService.displayFloorSpotStatus(1);
        parkingService.exitFlow(ticket, new CashPayment());

        Ticket ticket1 = parkingService.entryFlow(vechile1);
        floorService.displayFloorSpotStatus(1);
        parkingService.exitFlow(ticket1, new UpiPayment());

    }
}
