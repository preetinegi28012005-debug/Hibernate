package com.jsp.entity1;

import java.util.ArrayList;
import java.util.List;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.EntityTransaction;
import javax.persistence.Persistence;

public class Operation {

    EntityManagerFactory emf = Persistence.createEntityManagerFactory("java");

    public void insert(Teacher teacher) {

        EntityManager entityManager = emf.createEntityManager();
        EntityTransaction entityTransaction = entityManager.getTransaction();

        Teacher t1 = new Teacher(1, "Anshu");

        Student s1 = new Student(201, "Riya", t1);
        Student s2 = new Student(202, "Pooja", t1);
        Student s3 = new Student(203, "Neha", t1);
        Student s4 = new Student(204, "Kajal", t1);

        List<Student> al = new ArrayList<Student>();
        al.add(s1);
        al.add(s2);
        al.add(s3);
        al.add(s4);

        t1.setStudents(al);

        entityTransaction.begin();
        entityManager.merge(t1);
        entityTransaction.commit();
    }
}
