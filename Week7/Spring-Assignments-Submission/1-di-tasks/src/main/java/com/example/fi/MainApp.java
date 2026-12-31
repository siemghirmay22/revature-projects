package com.example.fi;

import org.springframework.context.support.ClassPathXmlApplicationContext;

public class MainApp {
    public static void main(String[] args) {
        System.out.println("--- Field Injection ---");
        try (ClassPathXmlApplicationContext context =
                     new ClassPathXmlApplicationContext("fi/applicationContext.xml")) {
            Employee employee = context.getBean("employee", Employee.class);
            System.out.println(employee);
        }
    }
}
