package com.example.coreEntites;

import com.example.enums.VehicleSize;

public abstract class Vehicle {
    private final String LicenseNumber;
    private final VehicleSize size;

    public Vehicle(String licenseNumber, VehicleSize size) {
        LicenseNumber = licenseNumber;
        this.size = size;
    }

    public String getLicenseNumber(){
        return LicenseNumber;
    }
    public VehicleSize getSize(){
        return size;
    }
}
