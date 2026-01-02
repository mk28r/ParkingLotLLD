package org.parkinglot.entities;


import org.parkinglot.Vehicle;
import org.parkinglot.enums.VehicleSize;

public class Car extends Vehicle {
    Car(String vehicleNumber ){
        super(vehicleNumber, VehicleSize.MEDIUM);
    }
}