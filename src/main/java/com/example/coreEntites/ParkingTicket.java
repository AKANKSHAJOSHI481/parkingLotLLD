package com.example.coreEntites;

import java.time.LocalDateTime;
import java.util.Date;
import java.util.UUID;

public class ParkingTicket {
    private final ParkingSpot parkingSpot;
    private final String ticketId;
    private final long EntryTime;
    private long ExitTime;
    private final Vehicle vehicle;

    public ParkingTicket(ParkingSpot parkingSpot, Vehicle vehicle) {
        this.parkingSpot = parkingSpot;
        this.vehicle = vehicle;
        this.ticketId = UUID.randomUUID().toString();
        this.EntryTime = new Date().getTime();
    }

    public ParkingSpot getParkingSpot(){
        return parkingSpot;
    }
    public String getTicketId(){
        return ticketId;
    }
    public long getEntryTime(){
        return EntryTime;
    }

    public long getExitTime() {
        return ExitTime;
    }
    public void setExitTime(){
        this.ExitTime = new Date().getTime();
    }
    public Vehicle getVehicle(){
        return vehicle;
    }


}
