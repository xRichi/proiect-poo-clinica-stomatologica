package org.oop.app;

import jakarta.persistence.*;
import jakarta.validation.ConstraintViolationException;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        Specializare generala = new Specializare(1, "Stomatologie generala", 150.0);
        Specializare endodontie = new Specializare(2, "Endodontie", 200.0);
        Specializare protetica = new Specializare(3, "Protetica", 200.0);

        Medic popa = new Medic(1, "Dr. Andrei Popa", generala);
        Medic marin = new Medic(2, "Dr. Ioana Marin", endodontie);
        Medic stan = new Medic(3, "Dr. Radu Stan", protetica);

        Tratament detartraj = new Tratament(1, "Detartraj si periaj profesional", 250.0, generala);
        Tratament obturatie = new Tratament(2, "Obturatie compozit", 350.0, generala);
        Tratament tratamentCanal = new Tratament(3, "Tratament de canal", 600.0, endodontie);
        Tratament coroana = new Tratament(4, "Coroana ceramica", 1500.0, protetica);
        Tratament punte = new Tratament(5, "Punte dentara 3 elemente", 2000.0, protetica);

        PacientAdult ana = new PacientAdult(1, "Ana Popescu", "0740111222", 28, "2980514226713");
        ana.setEmail("ana.popescu@email.ro");
        PacientAdult elena = new PacientAdult(2, "Elena Rusu", "0762555666", 63, "2630902046718");
        PacientMinor luca = new PacientMinor(3, "Luca Ionescu", "0751333444", 12,
                "Mihai Ionescu", "0751333444");

        System.out.println("=== PROGRAMARI ===");
        Programare p1 = new Programare(1, ana, popa, LocalDate.of(2026, 11, 18), "10:00");
        p1.adaugaTratament(detartraj);
        p1.adaugaTratament(obturatie);
        p1.adaugaTratament(tratamentCanal);

        Programare p2 = new Programare(2, luca, marin, LocalDate.of(2026, 11, 18), "12:30");
        p2.adaugaTratament(tratamentCanal);

        Programare p3 = new Programare(3, elena, stan, LocalDate.of(2026, 11, 19), "09:00");
        p3.adaugaTratament(coroana);
        p3.adaugaTratament(punte);
        p3.adaugaTratament(coroana);

        List<Programare> programari = new ArrayList<>();
        programari.add(p1);
        programari.add(p2);
        programari.add(p3);

        System.out.println();
        for (Programare p : programari)
            System.out.println(p.getDetalii());

        System.out.println("\n=== FACTURI ===");
        List<Factura> facturi = new ArrayList<>();
        int numar = 2001;
        for (Programare p : programari)
            facturi.add(new Factura("DENT", numar++, p));
        facturi.get(0).achita();
        facturi.get(2).achita();
        for (Factura f : facturi)
            System.out.println(f.getDetalii());

        System.out.println("\n=== RAPORT ===");
        Double totalServicii = 0.0, incasat = 0.0, restante = 0.0;
        for (Factura f : facturi) {
            totalServicii += f.getTotal();
            if (f.isAchitata())
                incasat += f.getTotal();
            else
                restante += f.getTotal();
        }
        System.out.printf("Valoare servicii: %.2f lei%n", totalServicii);
        System.out.printf("Incasat: %.2f lei%n", incasat);
        System.out.printf("Neincasat: %.2f lei%n", restante);

        System.out.println("\n=== SALVARE IN BAZA DE DATE ===");
        EntityManagerFactory emf = Persistence.createEntityManagerFactory("ClinicaJPA");
        EntityManager em = emf.createEntityManager();
        IRepositoryPacienti repoPacienti = new RepositoryPacienti(em);
        IRepositoryProgramari repoProgramari = new RepositoryProgramari(em);

        salveaza(em, generala);
        salveaza(em, endodontie);
        salveaza(em, protetica);
        salveaza(em, popa);
        salveaza(em, marin);
        salveaza(em, stan);
        salveaza(em, detartraj);
        salveaza(em, obturatie);
        salveaza(em, tratamentCanal);
        salveaza(em, coroana);
        salveaza(em, punte);
        repoPacienti.add(ana);
        repoPacienti.add(luca);
        repoPacienti.add(elena);
        for (Programare p : programari)
            repoProgramari.add(p);
        for (Factura f : facturi)
            salveaza(em, f);
        System.out.println("Salvate: " + repoPacienti.getNumarPacienti() + " pacienti, "
                + repoProgramari.getNumarProgramari() + " programari, " + facturi.size() + " facturi");

        System.out.println("\n=== CITIRE DIN BAZA DE DATE ===");
        em.clear();
        System.out.println("Pacienti (cititi polimorfic, din tabela Pacient):");
        for (Pacient p : repoPacienti.getAll())
            System.out.println("   " + p.getClass().getSimpleName() + " -> " + p.getDateFacturare());
        System.out.println("Pacienti minori:");
        for (PacientMinor p : repoPacienti.getPacientiMinori())
            System.out.println("   " + p.getNume() + ", " + p.getVarsta() + " ani, tutore " + p.getNumeTutore());
        System.out.println("Programari:");
        for (Programare p : repoProgramari.getAll())
            System.out.println(p.getDetalii());
        System.out.println("Programarile Dr. Radu Stan: " + repoProgramari.getProgramariMedic(stan).size());

        System.out.println("\n=== VALIDARE ===");
        try {
            repoPacienti.add(new PacientMinor(-4, "", "123", 25, "", "0700"));
        } catch (ConstraintViolationException ex) {
            System.out.println("Pacientul nu a fost salvat. Reguli incalcate:");
            ex.getConstraintViolations().forEach(v -> System.out.println("   - " + v.getMessage()));
        }

        em.close();
        emf.close();
    }

    private static void salveaza(EntityManager em, Object entitate) {
        try {
            em.getTransaction().begin();
            em.persist(entitate);
            em.getTransaction().commit();
        } catch (RuntimeException ex) {
            if (em.getTransaction().isActive())
                em.getTransaction().rollback();
            throw ex;
        }
    }
}
