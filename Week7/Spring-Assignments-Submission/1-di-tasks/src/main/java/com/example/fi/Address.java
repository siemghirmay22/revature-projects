package com.example.fi;

public class Address {
    private String street;
    private String city;
    private String state;
    private String pinCode;

    public Address() {
    }

    public void setStreet(String street) {
        this.street = street;
    }

    public void setCity(String city) {
        this.city = city;
    }

    public void setState(String state) {
        this.state = state;
    }

    public void setPinCode(String pinCode) {
        this.pinCode = pinCode;
    }

    @Override
    public String toString() {
        return street + ", " + city + ", " + state + " - " + pinCode;
    }
}
