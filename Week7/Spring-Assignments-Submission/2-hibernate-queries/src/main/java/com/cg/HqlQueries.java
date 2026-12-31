package com.cg;

import com.cg.entity.Employee;
import com.cg.util.JPAUtil;
import com.cg.util.Printer;
import org.hibernate.Session;

// Assignment 1: HQL. Uses the class name (Employee) and field names (firstName).
public class HqlQueries {

    public static void run() {
        try (Session session = JPAUtil.openSession()) {

            // 1. Display all employees
            Printer.print("HQL 1: All employees",
                    session.createQuery("FROM Employee", Employee.class).list());

            // 2. Salary greater than 40,000
            Printer.print("HQL 2: Salary > 40000",
                    session.createQuery("FROM Employee e WHERE e.salary > :min", Employee.class)
                            .setParameter("min", 40000.0)
                            .list());

            // 3. First name is Rahul
            Printer.print("HQL 3: First name is Rahul",
                    session.createQuery("FROM Employee e WHERE e.firstName = :name", Employee.class)
                            .setParameter("name", "Rahul")
                            .list());

            // 4. Order by salary, highest first
            Printer.print("HQL 4: Salary descending",
                    session.createQuery("FROM Employee e ORDER BY e.salary DESC", Employee.class).list());

            // 5. Max, min and average salary
            Object[] result = session.createQuery(
                    "SELECT MAX(e.salary), MIN(e.salary), AVG(e.salary) FROM Employee e",
                    Object[].class).getSingleResult();
            System.out.println("\n--- HQL 5: Salary aggregation ---");
            System.out.println("Max: " + result[0]);
            System.out.println("Min: " + result[1]);
            System.out.println("Avg: " + result[2]);
        }
    }
}
