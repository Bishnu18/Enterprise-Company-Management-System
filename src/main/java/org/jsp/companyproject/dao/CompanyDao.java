package org.jsp.companyproject.dao;

import javax.persistence.*;
import java.util.List;
import org.jsp.companyproject.dto.Company;

public class CompanyDao {

    EntityManagerFactory factory = Persistence.createEntityManagerFactory("bishnu");

    public void save(Company company) {
        EntityManager manager = factory.createEntityManager();
        EntityTransaction transaction = manager.getTransaction();

        transaction.begin();
        manager.persist(company);
        transaction.commit();
    }

    public Company find(int id) {
        EntityManager manager = factory.createEntityManager();
        return manager.find(Company.class, id);
    }

    public List<Company> findAll() {
        EntityManager manager = factory.createEntityManager();
        return manager.createQuery("from Company", Company.class).getResultList();
    }

    public void update(Company company) {
        EntityManager manager = factory.createEntityManager();
        EntityTransaction transaction = manager.getTransaction();

        transaction.begin();
        manager.merge(company);
        transaction.commit();
    }

    public void delete(int id) {
        EntityManager manager = factory.createEntityManager();
        EntityTransaction transaction = manager.getTransaction();

        transaction.begin();
        Company c = manager.find(Company.class, id);
        if (c != null) manager.remove(c);
        transaction.commit();
    }
}