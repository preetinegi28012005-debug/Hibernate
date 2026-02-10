package com.jsp.entity2;

import java.util.ArrayList;
import java.util.List;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.EntityTransaction;
import javax.persistence.Persistence;

public class Operation {

    EntityManagerFactory emf = Persistence.createEntityManagerFactory("java");

    public void insert(Department dept) {

        EntityManager entityManager = emf.createEntityManager();
        EntityTransaction entityTransaction = entityManager.getTransaction();

        Department d1 = new Department(1, "IT");

        Employee e1 = new Employee(301, "Rahul", d1);
        Employee e2 = new Employee(302, "Aman", d1);
        Employee e3 = new Employee(303, "Neha", d1);
        Employee e4 = new Employee(304, "Pooja", d1);

        List<Employee> al = new ArrayList<Employee>();
        al.add(e1);
        al.add(e2);
        al.add(e3);
        al.add(e4);

        d1.setEmployees(al);

        entityTransaction.begin();
        entityManager.merge(d1);
        entityTransaction.commit();
    }
}
