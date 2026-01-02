package org.parkinglot.entities;

import org.parkinglot.enums.VehicleSize;

public class Bike extends Vehicle {
    public Bike(String vehicleNumber){
        super(vehicleNumber, VehicleSize.SMALL);
    }
}
