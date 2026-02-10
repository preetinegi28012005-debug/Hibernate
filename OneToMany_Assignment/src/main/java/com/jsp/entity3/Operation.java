package com.jsp.entity3;

import java.util.ArrayList;
import java.util.List;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.EntityTransaction;
import javax.persistence.Persistence;

public class Operation {

    EntityManagerFactory emf = Persistence.createEntityManagerFactory("java");

    public void insert(Company company) {

        EntityManager entityManager = emf.createEntityManager();
        EntityTransaction entityTransaction = entityManager.getTransaction();

        Company c1 = new Company(1, "TCS");

        Branch b1 = new Branch(401, "Delhi", c1);
        Branch b2 = new Branch(402, "Noida", c1);
        Branch b3 = new Branch(403, "Gurgaon", c1);
        Branch b4 = new Branch(404, "Pune", c1);

        List<Branch> al = new ArrayList<Branch>();
        al.add(b1);
        al.add(b2);
        al.add(b3);
        al.add(b4);

        c1.setBranches(al);

        entityTransaction.begin();
        entityManager.merge(c1);
        entityTransaction.commit();
    }
}
