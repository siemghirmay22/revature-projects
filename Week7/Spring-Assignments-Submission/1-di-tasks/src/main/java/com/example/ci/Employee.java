package com.example.ci;

public class Employee {
    private final int id;
    private final String name;
    private final double salary;
    private final Address address;

    // Spring passes the Address bean in through this constructor
    public Employee(int id, String name, double salary, Address address) {
        this.id = id;
        this.name = name;
        this.salary = salary;
        this.address = address;
    }

    @Override
    public String toString() {
        return "Employee [id=" + id + ", name=" + name + ", salary=" + salary + ", address=" + address + "]";
    }
}
