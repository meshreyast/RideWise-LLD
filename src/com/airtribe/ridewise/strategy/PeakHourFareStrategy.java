package com.airtribe.ridewise.strategy;

import com.airtribe.ridewise.interfaces.FareStrategy;
import com.airtribe.ridewise.model.Ride;

public class PeakHourFareStrategy implements FareStrategy {

    private static final double PEAK_HOUR_FARE_PER_KM = 20.0;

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

        return ride.getDistance() * PEAK_HOUR_FARE_PER_KM + vehicleBasedFare;
    }
}
