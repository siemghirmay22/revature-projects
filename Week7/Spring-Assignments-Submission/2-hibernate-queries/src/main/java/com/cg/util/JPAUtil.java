package com.cg.util;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;
import org.hibernate.Session;
import org.hibernate.SessionFactory;

public class JPAUtil {
    private static final EntityManagerFactory emf =
            Persistence.createEntityManagerFactory("PERSISTENCE");

    // JPA style, used for JPQL
    public static EntityManager getEntityManager() {
        return emf.createEntityManager();
    }

    // Hibernate style, used for HQL, native SQL and Criteria
    public static Session openSession() {
        return emf.unwrap(SessionFactory.class).openSession();
    }

    public static void close() {
        emf.close();
    }
}
