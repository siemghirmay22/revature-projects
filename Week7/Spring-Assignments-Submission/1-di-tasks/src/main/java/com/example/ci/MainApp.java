package com.example.ci;

import org.springframework.context.support.ClassPathXmlApplicationContext;

public class MainApp {
    public static void main(String[] args) {
        System.out.println("--- Constructor Injection ---");
        try (ClassPathXmlApplicationContext context =
                     new ClassPathXmlApplicationContext("ci/applicationContext.xml")) {
            Employee employee = context.getBean("employee", Employee.class);
            System.out.println(employee);
        }
    }
}
