package com.jsp.entity4;

import java.util.ArrayList;
import java.util.List;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.EntityTransaction;
import javax.persistence.Persistence;

public class Operation {

    EntityManagerFactory emf = Persistence.createEntityManagerFactory("java");

    public void insert(Library library) {

        EntityManager entityManager = emf.createEntityManager();
        EntityTransaction entityTransaction = entityManager.getTransaction();

        Library l1 = new Library(1, "Central Library");

        Book b1 = new Book(501, "Java", l1);
        Book b2 = new Book(502, "Hibernate", l1);
        Book b3 = new Book(503, "Spring", l1);
        Book b4 = new Book(504, "SQL", l1);

        List<Book> al = new ArrayList<Book>();
        al.add(b1);
        al.add(b2);
        al.add(b3);
        al.add(b4);

        l1.setBooks(al);

        entityTransaction.begin();
        entityManager.merge(l1);
        entityTransaction.commit();
    }
}
