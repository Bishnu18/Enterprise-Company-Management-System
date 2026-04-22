package org.jsp.companyproject.dao;

import javax.persistence.*;
import java.util.List;
import org.jsp.companyproject.dto.Address;

public class AddressDao {

    EntityManagerFactory factory = Persistence.createEntityManagerFactory("bishnu");

    public void save(Address a) {
        EntityManager manager = factory.createEntityManager();
        EntityTransaction transaction = manager.getTransaction();

        transaction.begin();
        manager.persist(a);
        transaction.commit();
    }

    public Address find(int id) {
        EntityManager manager = factory.createEntityManager();
        return manager.find(Address.class, id);
    }

    public List<Address> findAll() {
        EntityManager manager = factory.createEntityManager();
        return manager.createQuery("from Address", Address.class).getResultList();
    }

    public void update(Address a) {
        EntityManager manager = factory.createEntityManager();
        EntityTransaction transaction = manager.getTransaction();

        transaction.begin();
        manager.merge(a);
        transaction.commit();
    }

    public void delete(int id) {
        EntityManager manager = factory.createEntityManager();
        EntityTransaction transaction = manager.getTransaction();

        transaction.begin();
        Address a = manager.find(Address.class, id);
        if (a != null) manager.remove(a);
        transaction.commit();
    }
}