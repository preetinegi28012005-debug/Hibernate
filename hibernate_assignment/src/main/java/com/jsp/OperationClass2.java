package com.jsp;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.EntityTransaction;
import javax.persistence.Persistence;

public class OperationClass2 {

    EntityManagerFactory entityManagerFactory = Persistence.createEntityManagerFactory("java");

    // INSERT
    public EntityClass2 insert(EntityClass2 product) {

        EntityManager entityManager = entityManagerFactory.createEntityManager();
        EntityTransaction transaction = entityManager.getTransaction();

        transaction.begin();
        entityManager.persist(product);
        transaction.commit();

        return product;
    }

    // SAVE
    public EntityClass2 save(EntityClass2 product) {

        EntityManager entityManager = entityManagerFactory.createEntityManager();
        EntityTransaction transaction =  entityManager.getTransaction();

        transaction.begin();
        entityManager.merge(product);
        transaction.commit();

        return product;
    }

    // FIND
    public EntityClass2 find(int id) {

        EntityManager entityManager =
                entityManagerFactory.createEntityManager();

        return entityManager.find(EntityClass2.class, id);
    }

    // UPDATE
    public EntityClass2 update(int id, String name, double price) {

        EntityManager entityManager = entityManagerFactory.createEntityManager();
        EntityTransaction transaction = entityManager.getTransaction();

        EntityClass2 product = entityManager.find(EntityClass2.class, id);

        if (product != null) {
            transaction.begin();
            product.setProductName(name);
            product.setPrice(price);
            transaction.commit();
        }

        return product;
    }

    // DELETE
    public EntityClass2 delete(int id) {

        EntityManager entityManager = entityManagerFactory.createEntityManager();
        EntityTransaction transaction = entityManager.getTransaction();

        EntityClass2 product = entityManager.find(EntityClass2.class, id);

        if (product != null) {
            transaction.begin();
            entityManager.remove(product);
            transaction.commit();
        }

        return product;
    }
}
