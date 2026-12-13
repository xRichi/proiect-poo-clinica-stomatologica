package org.oop.app;

import jakarta.persistence.*;

import java.util.List;

public class RepositoryTratamente implements IRepositoryTratamente {
    private EntityManager entityManager;

    public RepositoryTratamente(EntityManager entityManager) {
        this.entityManager = entityManager;
    }

    public RepositoryTratamente() {
        EntityManagerFactory emf = Persistence.createEntityManagerFactory("ClinicaJPA");
        this.entityManager = emf.createEntityManager();
    }

    @Override
    public void add(Tratament tratament) {
        try {
            entityManager.getTransaction().begin();
            if (entityManager.find(Tratament.class, tratament.getIdTratament()) != null)
                entityManager.merge(tratament);
            else
                entityManager.persist(tratament);
            entityManager.getTransaction().commit();
        } catch (RuntimeException ex) {
            if (entityManager.getTransaction().isActive())
                entityManager.getTransaction().rollback();
            throw ex;
        }
    }

    @Override
    public void remove(Tratament tratament) {
        try {
            entityManager.getTransaction().begin();
            Tratament tratamentPersistent = entityManager.find(Tratament.class, tratament.getIdTratament());
            if (tratamentPersistent != null)
                entityManager.remove(tratamentPersistent);
            entityManager.getTransaction().commit();
        } catch (RuntimeException ex) {
            if (entityManager.getTransaction().isActive())
                entityManager.getTransaction().rollback();
            throw ex;
        }
    }

    @Override
    public Tratament getTratamentDupaId(Integer id) {
        return entityManager.find(Tratament.class, id);
    }

    @Override
    public List<Tratament> getAll() {
        return entityManager
                .createQuery("SELECT t FROM Tratament t ORDER BY t.idTratament", Tratament.class)
                .getResultList();
    }

    @Override
    public List<Tratament> getTratamenteSubPret(Double pretMaxim) {
        return entityManager
                .createQuery("SELECT t FROM Tratament t WHERE t.pret <= :pret ORDER BY t.pret", Tratament.class)
                .setParameter("pret", pretMaxim)
                .getResultList();
    }
}
