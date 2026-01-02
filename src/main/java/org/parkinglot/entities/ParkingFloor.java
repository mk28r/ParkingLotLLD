package org.parkinglot.entities;

import org.parkinglot.enums.VehicleSize;

import java.util.Comparator;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;
import java.util.stream.Collectors;

public class ParkingFloor {
    private final int floorNumber;
    private final Map<String, ParkingSpot> spotMap ;
    public ParkingFloor(int floorNumber) {
        this.floorNumber = floorNumber;
        this.spotMap = new ConcurrentHashMap<>();
    }
    public void addSpot(ParkingSpot spot) {
        spotMap.put(spot.getSpotId(), spot);
    }
    public synchronized Optional<ParkingSpot> findAvailableSpot(Vehicle vehicle) {
        return spotMap.values().stream()
                .filter(spot -> !spot.isOccupied() && spot.canFitVehicle(vehicle))
                .min(Comparator.comparing(ParkingSpot::getSpotSize));

    }

    public synchronized void displayAvailabilitySpots() {
        System.out.printf("Floor %d Avialability ----\n" , floorNumber);
        Map<VehicleSize , Long> availableCounts = spotMap.values().stream()
                .filter(spots->!spots.isOccupied())
                .collect(Collectors.groupingBy(ParkingSpot::getSpotSize, Collectors.counting()));

        for (VehicleSize size : VehicleSize.values()) {
            System.out.printf("  %s spots: %d\n", size, availableCounts.getOrDefault(size, 0L));
        }
    }
}
