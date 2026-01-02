package org.parkinglot.strategies.parking;

import org.parkinglot.entities.ParkingFloor;
import org.parkinglot.entities.ParkingSpot;
import org.parkinglot.entities.Vehicle;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Optional;

public interface ParkingStrategy {
    Optional<ParkingSpot> findSpot(List<ParkingFloor> floors, Vehicle vehicle);
}
