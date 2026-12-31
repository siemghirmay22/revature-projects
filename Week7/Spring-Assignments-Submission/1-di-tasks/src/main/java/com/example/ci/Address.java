package com.example.ci;

public class Address {
    private final String street;
    private final String city;
    private final String state;
    private final String pinCode;

    public Address(String street, String city, String state, String pinCode) {
        this.street = street;
        this.city = city;
        this.state = state;
        this.pinCode = pinCode;
    }

    @Override
    public String toString() {
        return street + ", " + city + ", " + state + " - " + pinCode;
    }
}
