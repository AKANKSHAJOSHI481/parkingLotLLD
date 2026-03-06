package com.example.stratergies.Parking;

import com.example.coreEntites.ParkingFloor;
import com.example.coreEntites.ParkingSpot;
import com.example.coreEntites.Vehicle;

import java.util.List;
import java.util.Optional;

public interface ParkingStratergy {
    Optional<ParkingSpot> findSpot(List<ParkingFloor> floors, Vehicle vehicle);
}
