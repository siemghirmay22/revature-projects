package com.cg;

import com.cg.entity.Employee;
import com.cg.util.JPAUtil;
import com.cg.util.Printer;
import jakarta.persistence.criteria.CriteriaBuilder;
import jakarta.persistence.criteria.CriteriaQuery;
import jakarta.persistence.criteria.Root;
import org.hibernate.Session;

// Assignment 4: Criteria API. Queries are built from Java objects instead of strings.
public class CriteriaQueries {

    public static void run() {
        try (Session session = JPAUtil.openSession()) {
            CriteriaBuilder cb = session.getCriteriaBuilder();

            // 1. Display all employees
            CriteriaQuery<Employee> allQuery = cb.createQuery(Employee.class);
            Root<Employee> allRoot = allQuery.from(Employee.class);
            allQuery.select(allRoot);
            Printer.print("Criteria 1: All employees",
                    session.createQuery(allQuery).getResultList());

            // 2. Salary greater than 50,000
            CriteriaQuery<Employee> highPaidQuery = cb.createQuery(Employee.class);
            Root<Employee> highPaidRoot = highPaidQuery.from(Employee.class);
            highPaidQuery.select(highPaidRoot)
                    .where(cb.gt(highPaidRoot.<Double>get("salary"), 50000.0));
            Printer.print("Criteria 2: Salary > 50000",
                    session.createQuery(highPaidQuery).getResultList());

            // 3. First name is Priya
            CriteriaQuery<Employee> nameQuery = cb.createQuery(Employee.class);
            Root<Employee> nameRoot = nameQuery.from(Employee.class);
            nameQuery.select(nameRoot)
                    .where(cb.equal(nameRoot.get("firstName"), "Priya"));
            Printer.print("Criteria 3: First name is Priya",
                    session.createQuery(nameQuery).getResultList());

            // 4. Order by salary, highest first
            CriteriaQuery<Employee> sortQuery = cb.createQuery(Employee.class);
            Root<Employee> sortRoot = sortQuery.from(Employee.class);
            sortQuery.select(sortRoot)
                    .orderBy(cb.desc(sortRoot.get("salary")));
            Printer.print("Criteria 4: Salary descending",
                    session.createQuery(sortQuery).getResultList());

            // 5. Average salary: the result type is Double, not Employee
            CriteriaQuery<Double> avgQuery = cb.createQuery(Double.class);
            Root<Employee> avgRoot = avgQuery.from(Employee.class);
            avgQuery.select(cb.avg(avgRoot.<Double>get("salary")));
            Double average = session.createQuery(avgQuery).getSingleResult();
            System.out.println("\n--- Criteria 5: Average salary ---");
            System.out.println("Avg: " + average);
        }
    }
}
