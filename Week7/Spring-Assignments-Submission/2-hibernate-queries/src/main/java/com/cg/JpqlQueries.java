package com.cg;

import com.cg.entity.Employee;
import com.cg.util.JPAUtil;
import com.cg.util.Printer;
import jakarta.persistence.EntityManager;
import java.util.List;

// Assignment 3: JPQL. Runs through the JPA EntityManager and always starts with SELECT.
public class JpqlQueries {

    public static void run() {
        EntityManager em = JPAUtil.getEntityManager();
        try {
            // 1. Display all employees
            Printer.print("JPQL 1: All employees",
                    em.createQuery("SELECT e FROM Employee e", Employee.class).getResultList());

            // 2. Salary between 30,000 and 60,000 (BETWEEN includes both ends)
            Printer.print("JPQL 2: Salary 30000 to 60000",
                    em.createQuery(
                                    "SELECT e FROM Employee e WHERE e.salary BETWEEN :low AND :high", Employee.class)
                            .setParameter("low", 30000.0)
                            .setParameter("high", 60000.0)
                            .getResultList());

            // 3. First name starts with A
            Printer.print("JPQL 3: First name starts with A",
                    em.createQuery(
                                    "SELECT e FROM Employee e WHERE e.firstName LIKE :pattern", Employee.class)
                            .setParameter("pattern", "A%")
                            .getResultList());

            // 4. Count employees
            Long count = em.createQuery("SELECT COUNT(e) FROM Employee e", Long.class).getSingleResult();
            System.out.println("\n--- JPQL 4: Employee count ---");
            System.out.println("Count: " + count);

            // 5. Only first name and salary: each row comes back as an Object[]
            List<Object[]> rows = em.createQuery(
                    "SELECT e.firstName, e.salary FROM Employee e", Object[].class).getResultList();
            System.out.println("\n--- JPQL 5: First name and salary ---");
            for (Object[] row : rows) {
                System.out.println(row[0] + " - " + row[1]);
            }
        } finally {
            em.close();
        }
    }
}
