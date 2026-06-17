package com.airtribe.ridewise.strategy;

import com.airtribe.ridewise.exceptions.NoDriverAvailableException;
import com.airtribe.ridewise.interfaces.RideMatchingStrategy;
import com.airtribe.ridewise.model.Driver;
import com.airtribe.ridewise.model.Rider;

import java.util.List;

public class LeastActiveDriverStrategy implements RideMatchingStrategy {
    @Override
    public Driver findDriver(Rider rider, List<Driver> drivers) throws NoDriverAvailableException {

        for (Driver driver : drivers) {
            if (driver.isAvailable()) {
                return driver;
            }
        }
        throw new NoDriverAvailableException("No active driver found");
    }
}
