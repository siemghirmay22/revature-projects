package com.cg;

import com.cg.entity.Employee;
import com.cg.util.JPAUtil;
import com.cg.util.Printer;
import org.hibernate.Session;

// Assignment 2: Native SQL. Uses the real table name (Employee_JPA1) and column names (last_name).
public class NativeSqlQueries {

    public static void run() {
        try (Session session = JPAUtil.openSession()) {

            // 1. Display all employees
            Printer.print("Native 1: All employees",
                    session.createNativeQuery("SELECT * FROM Employee_JPA1", Employee.class).list());

            // 2. Salary greater than 50,000
            Printer.print("Native 2: Salary > 50000",
                    session.createNativeQuery(
                                    "SELECT * FROM Employee_JPA1 WHERE salary > :min", Employee.class)
                            .setParameter("min", 50000.0)
                            .list());

            // 3. Last name is Sharma
            Printer.print("Native 3: Last name is Sharma",
                    session.createNativeQuery(
                                    "SELECT * FROM Employee_JPA1 WHERE last_name = :name", Employee.class)
                            .setParameter("name", "Sharma")
                            .list());

            // 4. Order by salary, lowest first
            Printer.print("Native 4: Salary ascending",
                    session.createNativeQuery(
                            "SELECT * FROM Employee_JPA1 ORDER BY salary ASC", Employee.class).list());

            // 5. Total and average salary
            Object[] result = session.createNativeQuery(
                    "SELECT SUM(salary), AVG(salary) FROM Employee_JPA1",
                    Object[].class).getSingleResult();
            System.out.println("\n--- Native 5: Salary aggregation ---");
            System.out.println("Total: " + result[0]);
            System.out.println("Avg: " + result[1]);
        }
    }
}
