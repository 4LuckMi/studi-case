package com.perpus.management.config;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;
import lombok.extern.slf4j.Slf4j;

@Slf4j
public class JPAConfig {
    private static final String PERSISTENCE_UNIT_NAME = "library-pu";
    EntityManager em;
    private static EntityManagerFactory emf;

    private JPAConfig() {}

    public static EntityManagerFactory getEntityManagerFactory() {
        try {
            if (emf == null) {
                emf = Persistence.createEntityManagerFactory(PERSISTENCE_UNIT_NAME);
                log.info("Successfully");
            }
        } catch (Exception e) {
            log.error("Failed to create EntityManagerFactory...{}", e.getMessage());
            throw new RuntimeException("Could not create EntityManagerFactory...", e);
        }
        return emf;
    }

    public static EntityManager connect() {
        return getEntityManagerFactory().createEntityManager();
    }

    public static void disconnect() {
        if (emf != null && emf.isOpen()) {
            emf.close();
            log.info("Successfully to Disconnect");
        }
    }
}
