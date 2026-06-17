package com.airtribe.ridewise.repository;

import com.airtribe.ridewise.model.Rider;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class RiderRepository {
    Map<String, Rider> riders = new HashMap<>();

    public void save (Rider rider) {
        riders.put(rider.getId(), rider);
    }

    public Rider getById (String id) {
        return riders.get(id);
    }

    public List<Rider> getAll () {
        return new ArrayList<>(riders.values());
    }
}
