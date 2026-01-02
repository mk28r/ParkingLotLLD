package org.parkinglot.entities;

import org.parkinglot.enums.VehicleSize;

public class Truck extends Vehicle {
    public Truck(String vehicleNumber){
        super(vehicleNumber, VehicleSize.LARGE);
    }
}