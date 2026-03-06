package com.example.coreEntites;

import com.example.enums.VehicleSize;

public class Truck extends Vehicle{
    public Truck(String licenseNumber) {
        super(licenseNumber, VehicleSize.LARGE);
    }
}
