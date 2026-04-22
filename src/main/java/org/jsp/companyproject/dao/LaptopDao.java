package org.jsp.companyproject.dao;

import javax.persistence.*;
import java.util.List;
import org.jsp.companyproject.dto.Laptop;

public class LaptopDao {

    EntityManagerFactory factory = Persistence.createEntityManagerFactory("bishnu");

    public void save(Laptop l) {
        EntityManager manager = factory.createEntityManager();
        EntityTransaction transaction = manager.getTransaction();

        transaction.begin();
        manager.persist(l);
        transaction.commit();
    }

    public Laptop find(int id) {
        EntityManager manager = factory.createEntityManager();
        return manager.find(Laptop.class, id);
    }

    public List<Laptop> findAll() {
        EntityManager manager = factory.createEntityManager();
        return manager.createQuery("from Laptop", Laptop.class).getResultList();
    }

    public void update(Laptop l) {
        EntityManager manager = factory.createEntityManager();
        EntityTransaction transaction = manager.getTransaction();

        transaction.begin();
        manager.merge(l);
        transaction.commit();
    }

    public void delete(int id) {
        EntityManager manager = factory.createEntityManager();
        EntityTransaction transaction = manager.getTransaction();

        transaction.begin();
        Laptop l = manager.find(Laptop.class, id);
        if (l != null) manager.remove(l);
        transaction.commit();
    }
}