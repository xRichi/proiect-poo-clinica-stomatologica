package org.oop.app;

import jakarta.persistence.*;

import java.time.LocalDate;

public class TestPersistentaClinica {
    public static void main(String[] args) {
        EntityManagerFactory emf = Persistence.createEntityManagerFactory("ClinicaJPA");
        EntityManager em = emf.createEntityManager();

        Specializare generala = new Specializare(1, "Stomatologie generala", 150.0);
        Specializare endodontie = new Specializare(2, "Endodontie", 200.0);
        Medic popa = new Medic(1, "Dr. Andrei Popa", generala);
        Medic marin = new Medic(2, "Dr. Ioana Marin", endodontie);
        Tratament detartraj = new Tratament(1, "Detartraj si periaj profesional", 250.0, generala);
        Tratament obturatie = new Tratament(2, "Obturatie compozit", 350.0, generala);
        Tratament tratamentCanal = new Tratament(3, "Tratament de canal", 600.0, endodontie);
        PacientAdult ana = new PacientAdult(1, "Ana Popescu", "0740111222", 28, "2980514226713");
        PacientMinor luca = new PacientMinor(2, "Luca Ionescu", "0751333444", 12,
                "Mihai Ionescu", "0751333444");

        em.getTransaction().begin();
        em.persist(generala);
        em.persist(endodontie);
        em.persist(popa);
        em.persist(marin);
        em.persist(detartraj);
        em.persist(obturatie);
        em.persist(tratamentCanal);
        em.persist(ana);
        em.persist(luca);
        em.getTransaction().commit();

        Programare p1 = new Programare(1, ana, popa, LocalDate.of(2026, 11, 18), "10:00");
        p1.adaugaTratament(detartraj);
        p1.adaugaTratament(obturatie);
        Programare p2 = new Programare(2, luca, marin, LocalDate.of(2026, 11, 18), "12:30");
        p2.adaugaTratament(tratamentCanal);

        em.getTransaction().begin();
        em.persist(p1);
        em.persist(p2);
        em.persist(new Factura("DENT", 2001, p1));
        em.persist(new Factura("DENT", 2002, p2));
        em.getTransaction().commit();

        em.clear();
        System.out.println("Pacienti salvati in baza de date:");
        for (Pacient p : em.createQuery("SELECT p FROM Pacient p ORDER BY p.idPacient", Pacient.class).getResultList())
            System.out.println("   " + p.getClass().getSimpleName() + " -> " + p.getDateFacturare());

        System.out.println("Medici salvati in baza de date:");
        for (Medic m : em.createQuery("SELECT m FROM Medic m ORDER BY m.idMedic", Medic.class).getResultList())
            System.out.println("   " + m.getNume() + " - " + m.getSpecializare().getDenumire());

        System.out.println("Programari salvate in baza de date:");
        for (Programare p : em.createQuery("SELECT p FROM Programare p ORDER BY p.idProgramare", Programare.class).getResultList())
            System.out.println(p.getDetalii());

        System.out.println("Facturi salvate in baza de date:");
        for (Factura f : em.createQuery("SELECT f FROM Factura f ORDER BY f.numar", Factura.class).getResultList())
            System.out.println("   " + f.getDetalii());

        em.close();
        emf.close();
    }
}
