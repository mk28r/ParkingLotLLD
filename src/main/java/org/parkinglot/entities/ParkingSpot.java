package org.parkinglot.entities;


import org.parkinglot.enums.VehicleSize;

public class ParkingSpot {
    private final String spotId ;
    private Boolean isOccupied ;
    private Vehicle parkedVehicle ;
    private final VehicleSize spotSize ;

    public ParkingSpot(String spotId, VehicleSize spotSize){
        this.spotId = spotId;
        this.spotSize = spotSize  ;
        this.isOccupied = false;
        this.parkedVehicle = null;
    }
    public String getSpotId(){
        return spotId;
    }
    public VehicleSize getSpotSize(){
        return spotSize;
    }
    public boolean isOccupied(){
        return isOccupied;
    }
    public synchronized boolean isAvailable(){
        return !isOccupied ;
    }
    public synchronized void parkVehicle(Vehicle vehicle){
        this.parkedVehicle = vehicle;
        this.isOccupied = true;
    }

    public synchronized void unParkVehicle(){
        this.parkedVehicle = null;
        this.isOccupied = false;
    }

    public boolean canFitVehicle(Vehicle vehicle) {
        if (isOccupied) return false;
        return switch (vehicle.getVehicleSize()) {
            case SMALL -> spotSize == VehicleSize.SMALL;
            case MEDIUM -> spotSize == VehicleSize.MEDIUM || spotSize == VehicleSize.LARGE;
            case LARGE -> spotSize == VehicleSize.LARGE;
            default -> false;
        };
    }




}
