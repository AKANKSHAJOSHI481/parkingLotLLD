package com.example.stratergies.Fee;

import com.example.coreEntites.ParkingTicket;

public class FlatRateFeeStratergy implements FeeStratergy{
    private static final double RATE_PER_HOUR = 10.0;
    @Override
    public double calculateFee(ParkingTicket parkingTicket) {
        long duration = parkingTicket.getExitTime() - parkingTicket.getEntryTime();
        long hours = (duration/ (1000*60*60)) + 1;
        return hours*RATE_PER_HOUR;
    }
}
