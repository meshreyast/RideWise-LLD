package com.airtribe.ridewise.model;

import com.airtribe.ridewise.enums.RideStatus;

public class Ride {

    private final String id;
    private final Rider rider;
    private final Driver driver;
    private final double distance;
    private RideStatus status;

    public Ride(String id, Rider rider, Driver driver, double distance) {
        this.id = id;
        this.rider = rider;
        this.driver = driver;
        this.distance = distance;
        this.status = RideStatus.REQUESTED;
    }

    public Rider getRider() {
        return rider;
    }

    public Driver getDriver() {
        return driver;
    }

    public double getDistance() {
        return distance;
    }

    public RideStatus getStatus() {
        return status;
    }

    public void setStatus(RideStatus status) {
        this.status = status;
    }

    public String getId() {
        return id;
    }

    @Override
    public String toString() {
        return "Ride{" +
                "id='" + id + '\'' +
                "rider=" + rider +
                ", driver=" + driver +
                ", distance=" + distance +
                ", status=" + status +
                '}';
    }
}
