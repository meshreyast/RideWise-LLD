package com.airtribe.ridewise.strategy;

import com.airtribe.ridewise.interfaces.FareStrategy;
import com.airtribe.ridewise.model.Ride;

public class DefaultFareStrategy implements FareStrategy {

    private static final double STANDARD_FARE_PER_KM = 15.0;

    @Override
    public double calculateFare(Ride ride) {
        double vehicleBasedFare;

        switch (ride.getDriver().getVehicleType()) {
            case CAR:
                vehicleBasedFare = 10;
                break;
            case BIKE:
                vehicleBasedFare = 7;
                break;
            case AUTO:
                vehicleBasedFare = 5;
                break;
            default:
                vehicleBasedFare = 0;
        }

        return ride.getDistance() * STANDARD_FARE_PER_KM + vehicleBasedFare;
    }
}
