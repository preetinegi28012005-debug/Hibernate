package com.jsp.entity3;

import javax.persistence.*;

public class Operation {

    public static void insert() {

        EntityManagerFactory emf =
                Persistence.createEntityManagerFactory("java");

        EntityManager em = emf.createEntityManager();
        EntityTransaction et = em.getTransaction();

        LibraryCard card = new LibraryCard();
        card.setCardId(1);
        card.setCardNumber("LIB123");

        Student s = new Student();
        s.setStudentId(101);
        s.setStudentName("Preeti");
        s.setLibraryCard(card);

        et.begin();
        em.persist(card);   // first
        em.persist(s);      // second
        et.commit();

        em.close();
        emf.close();
    }
}
