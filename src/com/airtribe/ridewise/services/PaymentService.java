package com.airtribe.ridewise.services;

import com.airtribe.ridewise.model.FareReceipt;
import com.airtribe.ridewise.model.Ride;

import java.util.Date;
import java.util.Scanner;

public class PaymentService {

    public void processPayment(Ride ride, double fare, Scanner sc, RideService rideService) {

        double remainingFare = fare;

        FareReceipt fareReceipt = new FareReceipt(ride.getId(), remainingFare, new Date());

        System.out.println("Your fare for this ride is Rs." + fareReceipt);

        while (true) {
            System.out.print("Enter payment amount: ");
            double payment = Double.parseDouble(sc.nextLine());

            if (payment >= remainingFare) {

                if (payment > remainingFare) {
                    System.out.println(
                            "Payment successful. Thanks for the tip! Ride completed."
                    );
                } else {
                    System.out.println(
                            "Payment successful. Ride completed."
                    );
                }

                rideService.completeRide(ride);
                break;
            }

            remainingFare -= payment;

            System.out.println(
                    "Payment is short by: Rs." + remainingFare
            );
        }
    }
}
