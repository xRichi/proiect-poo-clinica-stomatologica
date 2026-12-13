package org.oop.app;

import jakarta.persistence.*;

import java.util.List;

public class RepositoryPacienti implements IRepositoryPacienti {
    private EntityManager entityManager;

    public RepositoryPacienti(EntityManager entityManager) {
        this.entityManager = entityManager;
    }

    public RepositoryPacienti() {
        EntityManagerFactory emf = Persistence.createEntityManagerFactory("ClinicaJPA");
        this.entityManager = emf.createEntityManager();
    }

    @Override
    public void add(Pacient pacient) {
        try {
            entityManager.getTransaction().begin();
            if (entityManager.find(Pacient.class, pacient.getIdPacient()) != null)
                entityManager.merge(pacient);
            else
                entityManager.persist(pacient);
            entityManager.getTransaction().commit();
        } catch (RuntimeException ex) {
            if (entityManager.getTransaction().isActive())
                entityManager.getTransaction().rollback();
            throw ex;
        }
    }

    @Override
    public void remove(Pacient pacient) {
        try {
            entityManager.getTransaction().begin();
            Pacient pacientPersistent = entityManager.find(Pacient.class, pacient.getIdPacient());
            if (pacientPersistent != null)
                entityManager.remove(pacientPersistent);
            entityManager.getTransaction().commit();
        } catch (RuntimeException ex) {
            if (entityManager.getTransaction().isActive())
                entityManager.getTransaction().rollback();
            throw ex;
        }
    }

    @Override
    public Pacient getPacientDupaId(Integer id) {
        return entityManager.find(Pacient.class, id);
    }

    @Override
    public List<Pacient> getAll() {
        return entityManager
                .createQuery("SELECT p FROM Pacient p ORDER BY p.idPacient", Pacient.class)
                .getResultList();
    }

    @Override
    public List<PacientMinor> getPacientiMinori() {
        return entityManager
                .createQuery("SELECT p FROM PacientMinor p ORDER BY p.idPacient", PacientMinor.class)
                .getResultList();
    }

    @Override
    public Long getNumarPacienti() {
        return entityManager
                .createQuery("SELECT COUNT(p) FROM Pacient p", Long.class)
                .getSingleResult();
    }
}
