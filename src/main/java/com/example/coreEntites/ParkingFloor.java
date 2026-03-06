package com.example.coreEntites;

import com.example.enums.VehicleSize;

import java.util.Comparator;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;
import java.util.stream.Collectors;

public class ParkingFloor {
    private final int floor;
    private Map<String, ParkingSpot> spots;

    public ParkingFloor(int floor) {
        this.floor = floor;
        this.spots = new ConcurrentHashMap<>();
    }

    public void addSpot(ParkingSpot parkingSpot){
        spots.put(parkingSpot.getSpotId(), parkingSpot);
    }

    public synchronized Optional<ParkingSpot> findAvailableSpot(Vehicle vehicle){
        return spots.values().stream().filter(spot -> !spot.isOccupied() && spot.canVehicleFit(vehicle))
                .sorted(Comparator.comparing(ParkingSpot::getSpotSize))
                .findFirst();
    }

    public void displayAvailability(){
        System.out.println("----------- Floor " + floor + " Availability -------------");
        Map<VehicleSize, Long> availableCount = spots.values().stream()
                .filter(spot -> !spot.isOccupied())
                .collect(Collectors.groupingBy(ParkingSpot::getSpotSize, Collectors.counting()));

        for(VehicleSize size : VehicleSize.values()){
            System.out.println("   " + size + " spots available : " + availableCount.getOrDefault(size, 0L) );
        }

    }
}
