package com.airtribe.ridewise;

import com.airtribe.ridewise.enums.RideStatus;
import com.airtribe.ridewise.enums.VehicleType;
import com.airtribe.ridewise.exceptions.InvalidDataException;
import com.airtribe.ridewise.exceptions.NoDriverAvailableException;
import com.airtribe.ridewise.model.Driver;
import com.airtribe.ridewise.model.Ride;
import com.airtribe.ridewise.model.Rider;
import com.airtribe.ridewise.services.DriverService;
import com.airtribe.ridewise.services.PaymentService;
import com.airtribe.ridewise.services.RideService;
import com.airtribe.ridewise.services.RiderService;
import com.airtribe.ridewise.strategy.DefaultFareStrategy;
import com.airtribe.ridewise.strategy.LeastActiveDriverStrategy;
import com.airtribe.ridewise.strategy.NearestDriverStrategy;
import com.airtribe.ridewise.strategy.PeakHourFareStrategy;
import com.airtribe.ridewise.utils.IdGenerator;

import java.util.List;
import java.util.Scanner;

import static com.airtribe.ridewise.utils.Validator.parseIntInput;
import static com.airtribe.ridewise.utils.Validator.parseStringInput;

public class Main {
    public static void main(String[] args) {
        DriverService driverService = new DriverService();
        RiderService riderService = new RiderService();
        RideService rideService = new RideService(
                driverService,
                new LeastActiveDriverStrategy(),
                new DefaultFareStrategy());
        PaymentService paymentService = new PaymentService();

        Scanner sc = new Scanner(System.in);

        int choice = 0;

        do {
            System.out.println("""
                    1.Add Rider
                    2.Add Driver
                    3.View Available Drivers
                    4.Request Ride
                    5.Complete Ride
                    6.View Rides
                    7.Exit
                    """);
            System.out.println("Choice: ");
            try {
                choice = parseIntInput(sc.nextLine(), "Choice");
            } catch (InvalidDataException e) {
                System.out.println(e.getMessage() + " Try again");
                continue;
            }
            try {
                switch (choice) {
                    case 1:
                        System.out.println("Enter rider's name: ");
                        String riderName = parseStringInput(sc.nextLine(), "Name");
                        System.out.println("Enter rider's location: ");
                        String riderLocation = parseStringInput(sc.nextLine(), "Location");
                        riderService.registerRider(
                                IdGenerator.getRiderIdCounter(),
                                riderName,
                                riderLocation);
                        System.out.println("Rider " + riderName
                                + " on location " + riderLocation
                                + " has been successfully registered!");
                        break;
                    case 2:
                        System.out.println("Enter driver's name: ");
                        String driverName = parseStringInput(sc.nextLine(), "Name");
                        System.out.println("Enter driver's current location: ");
                        String driverCurrentLocation = parseStringInput(sc.nextLine(), "Current location");
                        System.out.println("Choose driver's vehicle type: ");
                        int vCounter = 1;
                        for (VehicleType vehicleType : VehicleType.values()) {
                            System.out.println(vCounter++ + ". " + vehicleType);
                        }
                        int vehicleChoice;
                        try {
                            vehicleChoice = parseIntInput(sc.nextLine(), "Vehicle choice");
                        } catch (InvalidDataException e) {
                            System.out.println(e.getMessage() + " Try again");
                            continue;
                        }
                        VehicleType vehicleType = VehicleType.fromChoice(vehicleChoice);
                        driverService.registerDriver(
                                IdGenerator.getDriverIdCounter(),
                                driverName,
                                driverCurrentLocation,
                                vehicleType);
                        System.out.println("Driver " + driverName
                            + " on location " + driverCurrentLocation
                            + " with vehicle type " + vehicleType
                                + " has been successfully registered!"
                        );
                        break;
                    case 3:
                        List<Driver> allAvailableDrivers = driverService.getAllAvailableDrivers();
                        System.out.println("All available drivers: " + allAvailableDrivers);
                        break;
                    case 4:
                        System.out.println("Enter ride details: ");
                        System.out.println("Enter rider's id to request a ride for: ");
                        String riderId = parseStringInput(sc.nextLine(), "Id");
                        Rider rider = riderService.getRiderById(riderId);
                        System.out.println("Enter ride distance in km: ");
                        double distance = parseIntInput(sc.nextLine(), "Distance");
                        Ride ride = null;
                        try {
                            ride = rideService.requestRide(
                                    IdGenerator.getRideIdCounter(),
                                    rider,
                                    distance);
                        } catch (NoDriverAvailableException e) {
                            e.printStackTrace();
                        }
                        System.out.println("Driver assigned for ride: " + ride);
                        break;
                    case 5:
                        System.out.println("Enter ride id for calculating fare: ");
                        String rideId = parseStringInput(sc.nextLine(), "RideId");
                        Ride rideToCalculate = rideService.getRideById(rideId);
                        if (rideToCalculate.getStatus().equals(RideStatus.COMPLETED)) {
                            System.out.println("Payment for this ride is completed");
                            break;
                        }
                        double finalFare = rideService.calculateRideFare(rideToCalculate);

                        paymentService.processPayment(
                                rideToCalculate,
                                finalFare,
                                sc,
                                rideService
                        );
                        break;
                    case 6:
                        System.out.println("All rides ->");

                        List<Ride> allRides = rideService.getAllRides();

                        System.out.println(allRides);
                        break;
                    case 7:
                        System.out.println("Thanks for riding with us!");
                        break;
                    default:
                        System.out.println("Invalid choice");
                        break;
                }
            } catch (Exception e) {
                System.out.println("Something went wrong: " + e.getMessage());
            }
        }while (choice != 7);
    }
}