package com.airtribe.ridewise.services;

import com.airtribe.ridewise.model.Rider;
import com.airtribe.ridewise.repository.RiderRepository;

import java.util.List;

public class RiderService {
    RiderRepository riderRepo = new RiderRepository();

    public void registerRider (String id, String name, String location) {
        riderRepo.save(new Rider(id, name, location));
    }

    public Rider getRiderById(String id) {
        return riderRepo.getById(id);
    }

    public List<Rider> getAllRiders() {
        return riderRepo.getAll();
    }
}
