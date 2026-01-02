package org.parkinglot.entities;

import org.parkinglot.Vehicle;
import org.parkinglot.enums.VehicleSize;

public class Truck extends Vehicle {
    Truck(String vehicleNumber ){
        super(vehicleNumber, VehicleSize.LARGE);
    }
}