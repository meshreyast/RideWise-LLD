package com.airtribe.ridewise.repository;

import com.airtribe.ridewise.model.Driver;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class DriverRepository {

    Map<String, Driver> drivers = new HashMap<>();

    public void save (Driver driver) {
        drivers.put(driver.getId(), driver);
    }

    public void changeAvailability (String id, boolean value) {
        Driver driver = drivers.get(id);
        driver.setAvailable(value);
    }

    public List<Driver> getAll () {
        return new ArrayList<>(drivers.values());
    }

    public Driver getById (String id) {
        return drivers.get(id);
    }
}
