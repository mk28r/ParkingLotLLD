package org.parkinglot;

import org.parkinglot.entities.*;
import org.parkinglot.enums.VehicleSize;
import org.parkinglot.strategies.fee.*;
import org.parkinglot.strategies.parking.BestFitStrategy;

import java.util.Optional;

public class ParkingLotDemo {
    public static void main(String[] args) {
        // we are following singleton pattern to maintain concurrency
        ParkingLot parkingLot = ParkingLot.getInstance();

        //create parkingfloor and add spot
        ParkingFloor floor1 = new ParkingFloor(1);
        floor1.addSpot(new ParkingSpot("F1-S1", VehicleSize.SMALL));
        floor1.addSpot(new ParkingSpot("F1-M1", VehicleSize.MEDIUM));
        floor1.addSpot(new ParkingSpot("F1-L1", VehicleSize.LARGE));

        ParkingFloor floor2 = new ParkingFloor(2);
        floor2.addSpot(new ParkingSpot("F2-M1", VehicleSize.MEDIUM));
        floor2.addSpot(new ParkingSpot("F2-M2", VehicleSize.MEDIUM));


        // add parking floors to parkinglot manager
        parkingLot.addFloor(floor1);
        parkingLot.addFloor(floor2);

        parkingLot.setFeeStrategy(new VehicleBasedFeeStrategy());
        parkingLot.setParkingStrategy(new BestFitStrategy());

        System.out.println("\n--- Vehicle Entries ---");
        floor1.displayAvailabilitySpots();
        floor2.displayAvailabilitySpots();

        Vehicle bike = new Bike("B-123");
        Vehicle car = new Car("C-456");
        Vehicle truck = new Truck("T-789");

        Optional<ParkingTicket> bikeTicketOpt = parkingLot.parkVehicle(bike);

        Optional<ParkingTicket> carTicketOpt = parkingLot.parkVehicle(car);

        Optional<ParkingTicket> truckTicketOpt = parkingLot.parkVehicle(truck);

        System.out.println("\n--- Availability after parking ---");
        floor1.displayAvailabilitySpots();
        floor2.displayAvailabilitySpots();

        // 3. Simulate another car entry (should go to floor 2)
        Vehicle car2 = new Car("C-999");
        Optional<ParkingTicket> car2TicketOpt = parkingLot.parkVehicle(car2);

        // 4. Simulate a vehicle entry that fails (no available spots)
        Vehicle bike2 = new Bike("B-000");
        Optional<ParkingTicket> failedBikeTicketOpt = parkingLot.parkVehicle(bike2);

        // 5. Simulate vehicle exits and fee calculation
        System.out.println("\n--- Vehicle Exits ---");

        if (carTicketOpt.isPresent()) {
            Optional<Double> feeOpt = parkingLot.unparkVehicle(car.getVehicleNumber());
            feeOpt.ifPresent(fee -> System.out.printf("Car C-456 unparked. Fee: rs%.2f\n", fee));
        }

        System.out.println("\n--- Availability after one car leaves ---");
        floor1.displayAvailabilitySpots();
        floor2.displayAvailabilitySpots();

    }
}
