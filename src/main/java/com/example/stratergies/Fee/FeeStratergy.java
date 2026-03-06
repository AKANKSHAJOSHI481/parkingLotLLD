package com.example.stratergies.Fee;

import com.example.coreEntites.ParkingTicket;

public interface FeeStratergy {
    public double calculateFee(ParkingTicket parkingTicket);
}
