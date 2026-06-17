package com.airtribe.ridewise.strategy;

import com.airtribe.ridewise.exceptions.NoDriverAvailableException;
import com.airtribe.ridewise.interfaces.RideMatchingStrategy;
import com.airtribe.ridewise.model.Driver;
import com.airtribe.ridewise.model.Rider;

import java.util.List;

public class NearestDriverStrategy implements RideMatchingStrategy {
    @Override
    public Driver findDriver(Rider rider, List<Driver> drivers) throws NoDriverAvailableException {
        String riderLocation = rider.getLocation();

        for (Driver driver : drivers) {
            if (driver.getCurrentLocation().equals(riderLocation)) {
                return driver;
            }
        }
        throw new NoDriverAvailableException("No nearby driver found");
    }
}
