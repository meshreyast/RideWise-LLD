package com.airtribe.ridewise.model;

import com.airtribe.ridewise.enums.VehicleType;

public class Driver extends Person{

    private final String currentLocation;
    private boolean available;
    private VehicleType vehicleType;

    public Driver(String id, String name, String currentLocation, VehicleType vehicleType) {
        super(id, name);
        this.currentLocation = currentLocation;
        this.available = true;
        this.vehicleType = vehicleType;
    }

    public String getCurrentLocation() {
        return currentLocation;
    }

    public boolean isAvailable() {
        return available;
    }

    public void setAvailable(boolean available) {
        this.available = available;
    }

    public VehicleType getVehicleType() {
        return vehicleType;
    }

    @Override
    public String toString() {
        return "Driver{" +
                "name='" + super.getName() + '\'' +
                ", currentLocation='" + currentLocation + '\'' +
                ", available= '" + available + '\'' +
                ", vehicle type= '" + vehicleType + '\'' +
                '}';
    }
}
