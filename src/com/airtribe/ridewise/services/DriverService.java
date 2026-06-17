package com.airtribe.ridewise.services;

import com.airtribe.ridewise.enums.VehicleType;
import com.airtribe.ridewise.model.Driver;
import com.airtribe.ridewise.repository.DriverRepository;

import java.util.List;

public class DriverService {

    DriverRepository driverRepository = new DriverRepository();

    public void registerDriver (String id, String name, String currentLocation, VehicleType vehicleType) {
        driverRepository.save(new Driver(id, name, currentLocation, vehicleType));
    }

    public void updateAvailability (String id, boolean value) {
        driverRepository.changeAvailability(id, value);
    }

    public List<Driver> getAllAvailableDrivers () {
        List<Driver> allDrivers = driverRepository.getAll();

        return allDrivers.stream()
                .filter(Driver::isAvailable).toList();
    }

    public Driver getDriverById (String id) {
        return driverRepository.getById(id);
    }

    public List<Driver> getAllDrivers () {
        return driverRepository.getAll();
    }
}
