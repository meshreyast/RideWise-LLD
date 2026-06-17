package com.airtribe.ridewise.utils;

public class IdGenerator {

    private static int RiderIdCounter = 0;
    private static int DriverIdCounter = 0;
    private static int RideLocationCounter = 0;

    public static String getRiderIdCounter() {
        return String.valueOf(++RiderIdCounter);
    }

    public static String getDriverIdCounter() {
        return String.valueOf(++DriverIdCounter);
    }

    public static String getRideIdCounter() {
        return String.valueOf(++RideLocationCounter);
    }
}
