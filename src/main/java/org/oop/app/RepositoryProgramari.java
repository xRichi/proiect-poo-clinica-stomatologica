package org.oop.app;

import jakarta.persistence.*;

import java.util.List;

public class RepositoryProgramari implements IRepositoryProgramari {
    private EntityManager entityManager;

    public RepositoryProgramari(EntityManager entityManager) {
        this.entityManager = entityManager;
    }

    public RepositoryProgramari() {
        EntityManagerFactory emf = Persistence.createEntityManagerFactory("ClinicaJPA");
        this.entityManager = emf.createEntityManager();
    }

    @Override
    public void add(Programare programare) {
        try {
            entityManager.getTransaction().begin();
            if (entityManager.find(Programare.class, programare.getIdProgramare()) != null)
                entityManager.merge(programare);
            else
                entityManager.persist(programare);
            entityManager.getTransaction().commit();
        } catch (RuntimeException ex) {
            if (entityManager.getTransaction().isActive())
                entityManager.getTransaction().rollback();
            throw ex;
        }
    }

    @Override
    public void remove(Programare programare) {
        try {
            entityManager.getTransaction().begin();
            Programare programarePersistenta = entityManager.find(Programare.class, programare.getIdProgramare());
            if (programarePersistenta != null)
                entityManager.remove(programarePersistenta);
            entityManager.getTransaction().commit();
        } catch (RuntimeException ex) {
            if (entityManager.getTransaction().isActive())
                entityManager.getTransaction().rollback();
            throw ex;
        }
    }

    @Override
    public Programare getProgramareDupaId(Integer id) {
        return entityManager.find(Programare.class, id);
    }

    @Override
    public List<Programare> getAll() {
        return entityManager
                .createQuery("SELECT p FROM Programare p ORDER BY p.idProgramare", Programare.class)
                .getResultList();
    }

    @Override
    public List<Programare> getProgramariMedic(Medic medic) {
        return entityManager
                .createQuery("SELECT p FROM Programare p WHERE p.medic = :medic ORDER BY p.data", Programare.class)
                .setParameter("medic", medic)
                .getResultList();
    }

    @Override
    public Long getNumarProgramari() {
        return entityManager
                .createQuery("SELECT COUNT(p) FROM Programare p", Long.class)
                .getSingleResult();
    }
}
