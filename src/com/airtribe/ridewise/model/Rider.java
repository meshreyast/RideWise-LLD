package com.airtribe.ridewise.model;

public class Rider extends Person {

    private final String location;

    public Rider(String id, String name, String location) {
        super(id, name);
        this.location = location;
    }

    public String getLocation() {
        return location;
    }

    @Override
    public String toString() {
        return "Rider{" +
                "name='" + super.getName() + "\'" +
                ", location='" + location + '\'' +
                '}';
    }
}
