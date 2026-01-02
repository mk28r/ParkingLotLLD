package org.parkinglot.entities;

import org.parkinglot.Vehicle;
import org.parkinglot.enums.VehicleSize;

public class Bike extends Vehicle {
    Bike(String vehicleNumber ){
        super(vehicleNumber, VehicleSize.SMALL);
    }
}
