package org.jsp.companyproject.dao;

import javax.persistence.*;
import java.util.List;
import org.jsp.companyproject.dto.Skill;

public class SkillDao {

    EntityManagerFactory factory = Persistence.createEntityManagerFactory("bishnu");

    public void save(Skill s) {
        EntityManager manager = factory.createEntityManager();
        EntityTransaction transaction = manager.getTransaction();

        transaction.begin();
        manager.persist(s);
        transaction.commit();
    }

    public Skill find(int id) {
        EntityManager manager = factory.createEntityManager();
        return manager.find(Skill.class, id);
    }

    public List<Skill> findAll() {
        EntityManager manager = factory.createEntityManager();
        return manager.createQuery("from Skill", Skill.class).getResultList();
    }

    public void update(Skill s) {
        EntityManager manager = factory.createEntityManager();
        EntityTransaction transaction = manager.getTransaction();

        transaction.begin();
        manager.merge(s);
        transaction.commit();
    }

    public void delete(int id) {
        EntityManager manager = factory.createEntityManager();
        EntityTransaction transaction = manager.getTransaction();

        transaction.begin();
        Skill s = manager.find(Skill.class, id);
        if (s != null) manager.remove(s);
        transaction.commit();
    }
}