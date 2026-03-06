package com.example.coreEntites;

import com.example.enums.VehicleSize;

public class ParkingSpot {
    private final VehicleSize spotSize;
    private final String spotId;
    private boolean isOccupied;
    private Vehicle parkedVehicle;

    public ParkingSpot(String spotId, VehicleSize vehicleSize) {
        this.spotId = spotId;
        this.spotSize = vehicleSize;
        this.isOccupied = false;
        this.parkedVehicle = null;
    }

    public boolean canVehicleFit(Vehicle vehicle){
        if(isOccupied) return false;
        return switch (vehicle.getSize()) {
            case SMALL -> spotSize == VehicleSize.SMALL;
            case MEDIUM -> spotSize == VehicleSize.MEDIUM || spotSize == VehicleSize.LARGE;
            case LARGE -> spotSize == VehicleSize.LARGE;
            default -> false;
        };
    }

    public synchronized void parkVehicle(Vehicle vehicle){
        parkedVehicle = vehicle;
        isOccupied= true;
    }
    public synchronized void unParkVehicle(){
        isOccupied = false;
        parkedVehicle = null;
    }
    public boolean isAvailable(){
        return !isOccupied;
    }
    public boolean isOccupied(){
        return isOccupied;
    }
    public String getSpotId(){
        return spotId;
    }
    public VehicleSize getSpotSize(){
        return spotSize;
    }
}
