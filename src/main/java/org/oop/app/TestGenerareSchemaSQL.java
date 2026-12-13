package org.oop.app;

import jakarta.persistence.*;

public class TestGenerareSchemaSQL {
    public static void main(String[] args) {
        EntityManagerFactory emf = Persistence.createEntityManagerFactory("ClinicaJPA");
        EntityManager em = emf.createEntityManager();

        System.out.println("Schema SQL a fost generata in baza de date (drop-and-create).");
        System.out.println("Tabele create pentru entitatile:");
        for (var entitate : em.getMetamodel().getEntities())
            System.out.println("   " + entitate.getName());

        em.close();
        emf.close();
    }
}
