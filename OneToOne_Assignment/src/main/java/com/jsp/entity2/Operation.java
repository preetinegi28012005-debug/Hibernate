package com.jsp.entity2;

import javax.persistence.*;

public class Operation {

    public static void insert() {

        EntityManagerFactory emf =
                Persistence.createEntityManagerFactory("java");

        EntityManager em = emf.createEntityManager();
        EntityTransaction et = em.getTransaction();

        EmployeeCard card = new EmployeeCard();
        card.setCardId(1);
        card.setCardType("ID Card");

        Employee emp = new Employee();
        emp.setEmpId(101);
        emp.setEmpName("Preeti");
        emp.setEmployeeCard(card);

        et.begin();
        em.persist(card);   // first
        em.persist(emp);    // second
        et.commit();

        em.close();
        emf.close();
    }
}
