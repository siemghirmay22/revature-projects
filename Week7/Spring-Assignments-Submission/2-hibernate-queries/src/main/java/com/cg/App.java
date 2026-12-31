package com.cg;

import com.cg.entity.Employee;
import com.cg.util.JPAUtil;
import jakarta.persistence.EntityManager;

public class App {

    public static void main(String[] args) {
        insertSampleDataIfEmpty();

        HqlQueries.run();
        NativeSqlQueries.run();
        JpqlQueries.run();
        CriteriaQueries.run();

        JPAUtil.close();
    }

    private static void insertSampleDataIfEmpty() {
        EntityManager em = JPAUtil.getEntityManager();
        try {
            Long count = em.createQuery("SELECT COUNT(e) FROM Employee e", Long.class).getSingleResult();
            if (count > 0) {
                return;
            }
            em.getTransaction().begin();
            em.persist(new Employee("Rahul", "Sharma", 55000));
            em.persist(new Employee("Priya", "Patel", 62000));
            em.persist(new Employee("Amit", "Verma", 38000));
            em.persist(new Employee("Anita", "Sharma", 47000));
            em.persist(new Employee("Vikram", "Singh", 28000));
            em.persist(new Employee("Sneha", "Reddy", 75000));
            em.getTransaction().commit();
        } finally {
            em.close();
        }
    }
}
