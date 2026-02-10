package com.jsp.entity1;

import javax.persistence.*;

public class Operation {

    public static void insert() {

        EntityManagerFactory emf =
                Persistence.createEntityManagerFactory("java");

        EntityManager em = emf.createEntityManager();
        EntityTransaction et = em.getTransaction();

        User u = new User();
        u.setUserId(1);
        u.setUserName("Preeti");

        Profile p = new Profile();
        p.setProfileId(101);
        p.setEmail("preeti@gmail.com");

        u.setProfile(p);

        et.begin();
        em.persist(p);   // first
        em.persist(u);   // second
        et.commit();

        em.close();
        emf.close();
    }
}
