package com.example.stratergies.Fee;

import com.example.coreEntites.ParkingTicket;
import com.example.enums.VehicleSize;

import java.util.Map;

public class VehicleBasedFeeStratergy implements FeeStratergy{
    public final static Map<VehicleSize, Double> mp = Map.of(
            VehicleSize.SMALL, 10.0,
            VehicleSize.MEDIUM, 20.0,
            VehicleSize.LARGE, 30.0
    );
    @Override
    public double calculateFee(ParkingTicket parkingTicket) {
        long duration = parkingTicket.getExitTime() - parkingTicket.getEntryTime();
        long hours = ((duration)/1000*60*60) + 1;
        return hours*mp.get(parkingTicket.getVehicle().getSize());
    }
}
