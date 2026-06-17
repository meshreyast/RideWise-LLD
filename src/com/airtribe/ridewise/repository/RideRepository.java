package com.airtribe.ridewise.repository;

import com.airtribe.ridewise.model.Ride;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class RideRepository {
    Map<String, Ride> rides = new HashMap<>();

    public Ride save(Ride ride) {
        rides.put(ride.getId(), ride);
        return ride;
    }

    public List<Ride> getAll() {
        return new ArrayList<>(rides.values());
    }

    public Ride getById(String id) {
        return rides.get(id);
    }
}
