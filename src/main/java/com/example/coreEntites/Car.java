package com.example.coreEntites;

import com.example.enums.VehicleSize;

public class Car extends Vehicle{
    public Car(String licenseNumber) {
        super(licenseNumber, VehicleSize.MEDIUM);
    }
}
