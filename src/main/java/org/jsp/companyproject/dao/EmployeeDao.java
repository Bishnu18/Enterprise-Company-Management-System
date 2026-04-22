package org.jsp.companyproject.dao;

import javax.persistence.*;
import java.util.List;
import org.jsp.companyproject.dto.Employee;

public class EmployeeDao {

    EntityManagerFactory factory = Persistence.createEntityManagerFactory("bishnu");

    public void save(Employee e) {
        EntityManager manager = factory.createEntityManager();
        EntityTransaction transaction = manager.getTransaction();

        transaction.begin();
        manager.persist(e);
        transaction.commit();
    }

    public Employee find(int id) {
        EntityManager manager = factory.createEntityManager();
        return manager.find(Employee.class, id);
    }

    public List<Employee> findAll() {
        EntityManager manager = factory.createEntityManager();
        return manager.createQuery("from Employee", Employee.class).getResultList();
    }

    public void update(Employee e) {
        EntityManager manager = factory.createEntityManager();
        EntityTransaction transaction = manager.getTransaction();

        transaction.begin();
        manager.merge(e);
        transaction.commit();
    }

    public void delete(int id) {
        EntityManager manager = factory.createEntityManager();
        EntityTransaction transaction = manager.getTransaction();

        transaction.begin();
        Employee e = manager.find(Employee.class, id);
        if (e != null) manager.remove(e);
        transaction.commit();
    }
}