package com.jsp.entity;

import java.util.*;
import javax.persistence.*;

public class Operation {

    EntityManagerFactory emf = Persistence.createEntityManagerFactory("java");

    public void insert() {
        EntityManager em = emf.createEntityManager();
        EntityTransaction et = em.getTransaction();

        Customer c = new Customer(1, "Preeti");

        OrderEntity o1 = new OrderEntity(101, "Mobile", c);
        OrderEntity o2 = new OrderEntity(102, "Laptop", c);

        List<OrderEntity> list = new ArrayList<>();
        list.add(o1);
        list.add(o2);

        c.setOrders(list);

        et.begin();
        em.merge(c);
        et.commit();
    }
}
