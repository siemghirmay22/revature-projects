package com.example.si;

public class Employee {
    private int id;
    private String name;
    private double salary;
    private Address address;

    public Employee() {
        System.out.println("1. Employee constructor called");
    }

    public void setId(int id) {
        this.id = id;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setSalary(double salary) {
        this.salary = salary;
    }

    public void setAddress(Address address) {
        System.out.println("2. setAddress() called");
        this.address = address;
    }

    @Override
    public String toString() {
        return "Employee [id=" + id + ", name=" + name + ", salary=" + salary + ", address=" + address + "]";
    }
}
