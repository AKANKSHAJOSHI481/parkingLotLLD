package com.example.stratergies;

import com.example.coreEntites.ParkingFloor;
import com.example.coreEntites.ParkingSpot;
import com.example.coreEntites.ParkingTicket;
import com.example.coreEntites.Vehicle;
import com.example.stratergies.Fee.FeeStratergy;
import com.example.stratergies.Fee.FlatRateFeeStratergy;
import com.example.stratergies.Parking.BestFitParkingStratergy;
import com.example.stratergies.Parking.ParkingStratergy;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;

public class ParkingLot {
    private static ParkingLot instance;
    private final List<ParkingFloor> floors = new ArrayList<>();
    private Map<String, ParkingTicket> activeTickets;
    private FeeStratergy feeStratergy;
    private ParkingStratergy parkingStratergy;

    private ParkingLot(){
        this.feeStratergy = new FlatRateFeeStratergy();
        this.parkingStratergy = new BestFitParkingStratergy();
        this.activeTickets = new ConcurrentHashMap<>();
    }
    public synchronized static ParkingLot getInstance(){
        if(instance == null){
            instance = new ParkingLot();
        }
        return instance;
    }
    public void addFloor(ParkingFloor floor){
        floors.add(floor);
    }
    public void setFeeStratergy(FeeStratergy feeStratergy){
        this.feeStratergy = feeStratergy;
    }
    public void setParkingStratergy(ParkingStratergy parkingStratergy){
        this.parkingStratergy = parkingStratergy;
    }
    public Optional<ParkingTicket> parkVehicle(Vehicle vehicle){
        Optional<ParkingSpot> availableSpot = parkingStratergy.findSpot(floors, vehicle);
        if(availableSpot.isPresent()){
            ParkingSpot spot = availableSpot.get();
            spot.parkVehicle(vehicle);
            ParkingTicket parkingTicket = new ParkingTicket(spot, vehicle);
            activeTickets.put(vehicle.getLicenseNumber(), parkingTicket);
            System.out.println(vehicle.getLicenseNumber() + " parked at spot : " + spot.getSpotId() + " with ticket id : " + parkingTicket.getTicketId());
            return Optional.of(parkingTicket);
        }
        System.out.println("No available Spot for : " + vehicle.getLicenseNumber());
        return Optional.empty();
    }
    public Optional<Double> unParkVehicle(String licenseNumber){
        ParkingTicket parkingTicket = activeTickets.remove(licenseNumber);
        if(parkingTicket == null){
            System.out.println("Ticket not found");
            return Optional.empty();
        }
        parkingTicket.setExitTime();
        parkingTicket.getParkingSpot().unParkVehicle();
        Double parkingFee = feeStratergy.calculateFee(parkingTicket);
        return Optional.of(parkingFee);
    }
}
