package com.jsp.entity4;

import javax.persistence.*;

public class Operation {

    public static void insert() {

        EntityManagerFactory emf =
                Persistence.createEntityManagerFactory("java");

        EntityManager em = emf.createEntityManager();
        EntityTransaction et = em.getTransaction();

        RegistrationCertificate rc = new RegistrationCertificate();
        rc.setRcId(1);
        rc.setRcNumber("DL09AB1234");

        Car car = new Car();
        car.setCarId(101);
        car.setCarName("Swift");
        car.setRegistrationCertificate(rc);

        et.begin();
        em.persist(rc);    // first
        em.persist(car);   // second
        et.commit();

        em.close();
        emf.close();
    }
}
