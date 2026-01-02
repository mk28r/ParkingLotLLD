package org.parkinglot.strategies.fee;

import org.parkinglot.entities.ParkingTicket;
import org.parkinglot.enums.VehicleSize;

import java.util.Map;

public interface FeeStrategy {
    double calculateFee(ParkingTicket parkingTicket);
}



