package org.oop.app;

import jakarta.persistence.*;

import java.util.List;

public class RepositoryMedici implements IRepositoryMedici {
    private EntityManager entityManager;

    public RepositoryMedici(EntityManager entityManager) {
        this.entityManager = entityManager;
    }

    public RepositoryMedici() {
        EntityManagerFactory emf = Persistence.createEntityManagerFactory("ClinicaJPA");
        this.entityManager = emf.createEntityManager();
    }

    @Override
    public void add(Medic medic) {
        try {
            entityManager.getTransaction().begin();
            if (entityManager.find(Medic.class, medic.getIdMedic()) != null)
                entityManager.merge(medic);
            else
                entityManager.persist(medic);
            entityManager.getTransaction().commit();
        } catch (RuntimeException ex) {
            if (entityManager.getTransaction().isActive())
                entityManager.getTransaction().rollback();
            throw ex;
        }
    }

    @Override
    public void remove(Medic medic) {
        try {
            entityManager.getTransaction().begin();
            Medic medicPersistent = entityManager.find(Medic.class, medic.getIdMedic());
            if (medicPersistent != null)
                entityManager.remove(medicPersistent);
            entityManager.getTransaction().commit();
        } catch (RuntimeException ex) {
            if (entityManager.getTransaction().isActive())
                entityManager.getTransaction().rollback();
            throw ex;
        }
    }

    @Override
    public Medic getMedicDupaId(Integer id) {
        return entityManager.find(Medic.class, id);
    }

    @Override
    public List<Medic> getAll() {
        return entityManager
                .createQuery("SELECT m FROM Medic m ORDER BY m.idMedic", Medic.class)
                .getResultList();
    }

    @Override
    public List<Medic> getMediciDupaSpecializare(Specializare specializare) {
        return entityManager
                .createQuery("SELECT m FROM Medic m WHERE m.specializare = :specializare", Medic.class)
                .setParameter("specializare", specializare)
                .getResultList();
    }
}
