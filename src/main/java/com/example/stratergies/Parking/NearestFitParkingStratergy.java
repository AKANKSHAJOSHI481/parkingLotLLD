package com.example.stratergies.Parking;

import com.example.coreEntites.ParkingFloor;
import com.example.coreEntites.ParkingSpot;
import com.example.coreEntites.Vehicle;

import java.util.List;
import java.util.Optional;

public class NearestFitParkingStratergy implements ParkingStratergy{

    @Override
    public Optional<ParkingSpot> findSpot(List<ParkingFloor> floors, Vehicle vehicle) {
        for(ParkingFloor floor : floors){
            Optional<ParkingSpot> spot = floor.findAvailableSpot(vehicle);
            if(spot.isPresent()){
                return spot;
            }
        }
        return Optional.empty();
    }
}
