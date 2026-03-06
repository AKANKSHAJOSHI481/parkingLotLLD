package com.example.stratergies.Parking;

import com.example.coreEntites.ParkingFloor;
import com.example.coreEntites.ParkingSpot;
import com.example.coreEntites.Vehicle;

import java.util.List;
import java.util.Optional;

public class BestFitParkingStratergy implements ParkingStratergy{
    @Override
    public Optional<ParkingSpot> findSpot(List<ParkingFloor> floors, Vehicle vehicle) {
        Optional<ParkingSpot> bestSpot= Optional.empty();
        for(ParkingFloor floor : floors){
            Optional<ParkingSpot> spotonthisFloor = floor.findAvailableSpot(vehicle);
            if(spotonthisFloor.isPresent()){
                if(bestSpot.isEmpty()){
                    bestSpot = spotonthisFloor;
                }
                else{
                    if(spotonthisFloor.get().getSpotSize().ordinal() < bestSpot.get().getSpotSize().ordinal()){
                        bestSpot = spotonthisFloor;
                    }
                }
            }
        }
        return bestSpot;
    }
}
