package org.parkinglot.entities;

import org.parkinglot.enums.VehicleSize;

public abstract class Vehicle {
    private final String vehicleNumber;
    private final VehicleSize vehicleSize ;
    Vehicle(String vehicleNumber, VehicleSize vehicleSize) {
        this.vehicleNumber = vehicleNumber;
        this.vehicleSize = vehicleSize;
    }
    public String getVehicleNumber() {
        return vehicleNumber;
    }
    public VehicleSize getVehicleSize() {
        return vehicleSize;
    }
}

