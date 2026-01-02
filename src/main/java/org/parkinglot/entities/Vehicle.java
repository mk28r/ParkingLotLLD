package org.parkinglot.entities;

import org.parkinglot.enums.VehicleSize;

abstract class Vehicle {
    private final String vehicleNumber;
    private final VehicleSize vehicleSize ;
    Vehicle(String vehicleNumber, VehicleSize vehicleSize) {
        this.vehicleNumber = vehicleNumber;
        this.vehicleSize = vehicleSize;
    }
    String getVehicleNumber() {
        return vehicleNumber;
    }
    VehicleSize getVehicleSize() {
        return vehicleSize;
    }
}

