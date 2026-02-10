package com.jsp.entity;

import javax.persistence.*;

public class Operation {

    public static void insert() {

        EntityManagerFactory emf =
                Persistence.createEntityManagerFactory("java");

        EntityManager em = emf.createEntityManager();
        EntityTransaction et = em.getTransaction();

        Person p = new Person();
        p.setPId(101);
        p.setPName("Preeti");

        AadharCard a = new AadharCard();
        a.setAId(1);
        a.setANumber(123456789012L);

        p.setAadharCard(a);

        et.begin();
        em.persist(a);   // first
        em.persist(p);   // second
        et.commit();

        em.close();
        emf.close();
    }
}
