package org.oop.app;

import jakarta.persistence.*;

import java.time.LocalDate;

public class TestRepositoryClinica {
    public static void main(String[] args) {
        EntityManagerFactory emf = Persistence.createEntityManagerFactory("ClinicaJPA");
        EntityManager em = emf.createEntityManager();
        IRepositoryMedici repoMedici = new RepositoryMedici(em);
        IRepositoryTratamente repoTratamente = new RepositoryTratamente(em);
        IRepositoryPacienti repoPacienti = new RepositoryPacienti(em);
        IRepositoryProgramari repoProgramari = new RepositoryProgramari(em);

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
        PacientAdult ana = new PacientAdult(1, "Ana Popescu", "0740111222", 28, "2980514226713");
        PacientAdult elena = new PacientAdult(2, "Elena Rusu", "0762555666", 63, "2630902046718");
        PacientMinor luca = new PacientMinor(3, "Luca Ionescu", "0751333444", 12,
                "Mihai Ionescu", "0751333444");

        System.out.println("=== CREATE ===");
        em.getTransaction().begin();
        em.persist(generala);
        em.persist(endodontie);
        em.persist(protetica);
        em.getTransaction().commit();
        repoMedici.add(popa);
        repoMedici.add(marin);
        repoMedici.add(stan);
        repoTratamente.add(detartraj);
        repoTratamente.add(obturatie);
        repoTratamente.add(tratamentCanal);
        repoTratamente.add(coroana);
        repoPacienti.add(ana);
        repoPacienti.add(elena);
        repoPacienti.add(luca);

        Programare p1 = new Programare(1, ana, popa, LocalDate.of(2026, 11, 18), "10:00");
        p1.adaugaTratament(detartraj);
        p1.adaugaTratament(obturatie);
        Programare p2 = new Programare(2, luca, marin, LocalDate.of(2026, 11, 18), "12:30");
        p2.adaugaTratament(tratamentCanal);
        Programare p3 = new Programare(3, elena, stan, LocalDate.of(2026, 11, 19), "09:00");
        p3.adaugaTratament(coroana);
        repoProgramari.add(p1);
        repoProgramari.add(p2);
        repoProgramari.add(p3);
        System.out.println("Salvate: " + repoMedici.getAll().size() + " medici, "
                + repoTratamente.getAll().size() + " tratamente, " + repoPacienti.getNumarPacienti()
                + " pacienti, " + repoProgramari.getNumarProgramari() + " programari");

        System.out.println("\n=== READ ===");
        em.clear();
        System.out.println("Pacienti:");
        for (Pacient p : repoPacienti.getAll())
            System.out.println("   " + p.getDateFacturare());
        System.out.println("Pacienti minori:");
        for (PacientMinor p : repoPacienti.getPacientiMinori())
            System.out.println("   " + p.getNume() + ", " + p.getVarsta() + " ani, tutore " + p.getNumeTutore());
        System.out.println("Medici de stomatologie generala:");
        for (Medic m : repoMedici.getMediciDupaSpecializare(generala))
            System.out.println("   " + m.getNume());
        System.out.println("Tratamente pana in 400 de lei:");
        for (Tratament t : repoTratamente.getTratamenteSubPret(400.0))
            System.out.println("   " + t.getDenumire() + " - " + t.getPret() + " lei");
        System.out.println("Programarile Dr. Andrei Popa:");
        for (Programare p : repoProgramari.getProgramariMedic(repoMedici.getMedicDupaId(1)))
            System.out.println(p.getDetalii());

        System.out.println("\n=== UPDATE ===");
        Tratament tratamentModificat = repoTratamente.getTratamentDupaId(2);
        tratamentModificat.setPret(400.0);
        repoTratamente.add(tratamentModificat);
        Pacient pacientModificat = repoPacienti.getPacientDupaId(1);
        pacientModificat.setTelefon("0740999888");
        repoPacienti.add(pacientModificat);
        em.clear();
        System.out.println("Pret nou obturatie: " + repoTratamente.getTratamentDupaId(2).getPret() + " lei");
        System.out.println("Telefon nou Ana Popescu: " + repoPacienti.getPacientDupaId(1).getTelefon());
        System.out.println(repoProgramari.getProgramareDupaId(1).getDetalii());

        System.out.println("\n=== DELETE ===");
        repoProgramari.remove(repoProgramari.getProgramareDupaId(3));
        repoPacienti.remove(repoPacienti.getPacientDupaId(2));
        System.out.println("Dupa stergerea programarii #3 si a pacientei Elena Rusu:");
        System.out.println("   programari: " + repoProgramari.getNumarProgramari()
                + ", pacienti: " + repoPacienti.getNumarPacienti());
        for (Programare p : repoProgramari.getAll())
            System.out.println("   Programarea #" + p.getIdProgramare() + " - " + p.getPacient().getNume());

        em.close();
        emf.close();
    }
}
