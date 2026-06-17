package com.airtribe.ridewise.interfaces;

import com.airtribe.ridewise.model.Ride;

public interface FareStrategy {
    double calculateFare(Ride ride);
}
