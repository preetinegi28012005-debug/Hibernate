package com.jsp.entity5;

import javax.persistence.*;

public class Operation {

    public static void insert() {

        EntityManagerFactory emf =
                Persistence.createEntityManagerFactory("java");

        EntityManager em = emf.createEntityManager();
        EntityTransaction et = em.getTransaction();

        Citizen c = new Citizen();
        c.setCId(201);
        c.setCName("Preeti");

        Passport p = new Passport();
        p.setPassId(1);
        p.setPassNumber(987654321012L);

        c.setPassport(p);

        et.begin();
        em.persist(p);   // first
        em.persist(c);   // second
        et.commit();

        em.close();
        emf.close();
    }
}
