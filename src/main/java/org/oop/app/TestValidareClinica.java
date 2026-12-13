package org.oop.app;

import jakarta.persistence.*;
import jakarta.validation.ConstraintViolationException;

import java.time.LocalDate;

public class TestValidareClinica {
    public static void main(String[] args) {
        EntityManagerFactory emf = Persistence.createEntityManagerFactory("ClinicaJPA");
        EntityManager em = emf.createEntityManager();

        System.out.println("=== Pacient adult invalid ===");
        salveazaSiAfiseazaErori(em, new PacientAdult(-1, "", "12345", 15, "123"));

        System.out.println("\n=== Pacient minor invalid ===");
        salveazaSiAfiseazaErori(em, new PacientMinor(10, "Luca Ionescu", "0751333444", 25, "", "0700"));

        System.out.println("\n=== Tratament invalid ===");
        Specializare generala = new Specializare(1, "Stomatologie generala", 150.0);
        salveazaSiAfiseazaErori(em, generala);
        salveazaSiAfiseazaErori(em, new Tratament(0, "", -50.0, generala));

        System.out.println("\n=== Programare invalida (ora gresita, fara tratamente) ===");
        Medic popa = new Medic(1, "Dr. Andrei Popa", generala);
        PacientAdult ana = new PacientAdult(1, "Ana Popescu", "0740111222", 28, "2980514226713");
        salveazaSiAfiseazaErori(em, popa);
        salveazaSiAfiseazaErori(em, ana);
        salveazaSiAfiseazaErori(em, new Programare(1, ana, popa, LocalDate.of(2026, 11, 18), "25:70"));

        System.out.println("\nIn baza de date au ramas doar obiectele valide:");
        em.clear();
        System.out.println("   pacienti: " + em.createQuery("SELECT COUNT(p) FROM Pacient p", Long.class).getSingleResult()
                + ", medici: " + em.createQuery("SELECT COUNT(m) FROM Medic m", Long.class).getSingleResult()
                + ", tratamente: " + em.createQuery("SELECT COUNT(t) FROM Tratament t", Long.class).getSingleResult()
                + ", programari: " + em.createQuery("SELECT COUNT(p) FROM Programare p", Long.class).getSingleResult());

        em.close();
        emf.close();
    }

    private static void salveazaSiAfiseazaErori(EntityManager em, Object entitate) {
        try {
            em.getTransaction().begin();
            em.persist(entitate);
            em.getTransaction().commit();
            System.out.println("Salvat: " + entitate.getClass().getSimpleName());
        } catch (ConstraintViolationException ex) {
            if (em.getTransaction().isActive())
                em.getTransaction().rollback();
            System.out.println("Nu a fost salvat " + entitate.getClass().getSimpleName() + ". Reguli incalcate:");
            ex.getConstraintViolations().forEach(v -> System.out.println("   - " + v.getMessage()));
        }
    }
}
