package com.airtribe.ridewise.model;

import java.util.Date;

public class FareReceipt {

    private String rideId;
    private double amount;
    private Date generatedAt;

    public FareReceipt(String rideId, double amount, Date generatedAt) {
        this.rideId = rideId;
        this.amount = amount;
        this.generatedAt = generatedAt;
    }

    public String getRideId() {
        return rideId;
    }

    public double getAmount() {
        return amount;
    }

    public Date getGeneratedAt() {
        return generatedAt;
    }

    @Override
    public String toString() {
        return "FareReceipt{" +
                "amount=" + amount +
                ", generatedAt=" + generatedAt +
                '}';
    }
}
