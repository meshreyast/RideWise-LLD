package com.airtribe.ridewise.services;

import com.airtribe.ridewise.enums.RideStatus;
import com.airtribe.ridewise.exceptions.NoDriverAvailableException;
import com.airtribe.ridewise.interfaces.FareStrategy;
import com.airtribe.ridewise.interfaces.RideMatchingStrategy;
import com.airtribe.ridewise.model.Driver;
import com.airtribe.ridewise.model.Ride;
import com.airtribe.ridewise.model.Rider;
import com.airtribe.ridewise.repository.RideRepository;

import java.util.List;

public class RideService {

    RideRepository rideRepository = new RideRepository();

    private final DriverService driverService;
    private final RideMatchingStrategy rideMatchingStrategy;
    private final FareStrategy fareStrategy;

    public RideService(DriverService driverService, RideMatchingStrategy rideMatchingStrategy, FareStrategy fareStrategy) {
        this.driverService = driverService;
        this.rideMatchingStrategy = rideMatchingStrategy;
        this.fareStrategy = fareStrategy;
    }

    public Ride requestRide(String id, Rider rider, double distance) throws NoDriverAvailableException {

        Driver driver = rideMatchingStrategy.findDriver(rider, driverService.getAllDrivers());
        Ride ride = rideRepository.save(new Ride(id, rider, driver, distance));
        driverService.updateAvailability(driver.getId(), false);
        ride.setStatus(RideStatus.ASSIGNED);

        return ride;
    }

    public double calculateRideFare (Ride ride) {
        return fareStrategy.calculateFare(ride);
    }

    public List<Ride> getAllRides() {
        return rideRepository.getAll();
    }

    public Ride getRideById(String id) {
        return rideRepository.getById(id);
    }

    public void changeRideStatus (RideStatus rideStatus, Ride ride) {
        ride.setStatus(rideStatus);
    }

    public void completeRide (Ride ride) {
        changeRideStatus(RideStatus.COMPLETED, ride);
        Driver d = ride.getDriver();
        driverService.updateAvailability(d.getId(), true);
    }
}
