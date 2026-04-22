package org.jsp.companyproject.dao;

import javax.persistence.*;
import java.util.List;
import org.jsp.companyproject.dto.Department;

public class DepartmentDao {

    EntityManagerFactory factory = Persistence.createEntityManagerFactory("bishnu");

    public void save(Department d) {
        EntityManager manager = factory.createEntityManager();
        EntityTransaction transaction = manager.getTransaction();

        transaction.begin();
        manager.persist(d);
        transaction.commit();
    }

    public Department find(int id) {
        EntityManager manager = factory.createEntityManager();
        return manager.find(Department.class, id);
    }

    public List<Department> findAll() {
        EntityManager manager = factory.createEntityManager();
        return manager.createQuery("from Department", Department.class).getResultList();
    }

    public void update(Department d) {
        EntityManager manager = factory.createEntityManager();
        EntityTransaction transaction = manager.getTransaction();

        transaction.begin();
        manager.merge(d);
        transaction.commit();
    }

    public void delete(int id) {
        EntityManager manager = factory.createEntityManager();
        EntityTransaction transaction = manager.getTransaction();

        transaction.begin();
        Department d = manager.find(Department.class, id);
        if (d != null) manager.remove(d);
        transaction.commit();
    }
}