package com.airtribe.ridewise.enums;

public enum VehicleType {
    BIKE,
    AUTO,
    CAR;

    public static VehicleType fromChoice(int choice) {
        return values()[choice-1];
    }
}
