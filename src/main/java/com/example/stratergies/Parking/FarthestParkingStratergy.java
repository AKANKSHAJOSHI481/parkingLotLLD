package com.example.stratergies.Parking;

import com.example.coreEntites.ParkingFloor;
import com.example.coreEntites.ParkingSpot;
import com.example.coreEntites.Vehicle;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Optional;

public class FarthestParkingStratergy implements ParkingStratergy{
    @Override
    public Optional<ParkingSpot> findSpot(List<ParkingFloor> floors, Vehicle vehicle) {
        List<ParkingFloor> reversedFloors = new ArrayList<>(floors);
        Collections.reverse(reversedFloors);
        for(ParkingFloor floor : reversedFloors){
            Optional<ParkingSpot> spot = floor.findAvailableSpot(vehicle);
            if(spot.isPresent()) return spot;
        }
        return Optional.empty();
    }
}
