package com.example.si;

import org.springframework.context.support.ClassPathXmlApplicationContext;

public class MainApp {
    public static void main(String[] args) {
        System.out.println("--- Setter Injection ---");
        try (ClassPathXmlApplicationContext context =
                     new ClassPathXmlApplicationContext("si/applicationContext.xml")) {
            Employee employee = context.getBean("employee", Employee.class);
            System.out.println(employee);
        }
    }
}
