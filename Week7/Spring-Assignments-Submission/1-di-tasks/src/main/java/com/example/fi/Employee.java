package com.example.fi;

import org.springframework.beans.factory.annotation.Autowired;

public class Employee {
    private int id;
    private String name;
    private double salary;

    // No setter and no constructor parameter: Spring sets this field directly
    @Autowired
    private Address address;

    public void setId(int id) {
        this.id = id;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setSalary(double salary) {
        this.salary = salary;
    }

    @Override
    public String toString() {
        return "Employee [id=" + id + ", name=" + name + ", salary=" + salary + ", address=" + address + "]";
    }
}
