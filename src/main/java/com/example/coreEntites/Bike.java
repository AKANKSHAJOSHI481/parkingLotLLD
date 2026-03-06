package com.example.coreEntites;

import com.example.enums.VehicleSize;

public class Bike extends Vehicle{
    public Bike(String licenseNumber) {
        super(licenseNumber, VehicleSize.SMALL);
    }
}
