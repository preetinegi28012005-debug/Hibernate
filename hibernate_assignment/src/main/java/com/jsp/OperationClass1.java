package com.jsp;
import java.util.List;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.EntityTransaction;
import javax.persistence.Persistence;
import javax.persistence.Query;
import com.jsp.EntityClass1;


public class OperationClass1 {

    EntityManagerFactory entityManagerFactory = Persistence.createEntityManagerFactory("java");

    // INSERT
    public EntityClass1 insert(EntityClass1 student) {

        EntityManager entityManager = entityManagerFactory.createEntityManager();
        EntityTransaction transaction = entityManager.getTransaction();

        transaction.begin();
        entityManager.persist(student);
        transaction.commit();

        return student;
    }

    // SAVE (merge)
    public EntityClass1 save(EntityClass1 student) {

        EntityManager entityManager = entityManagerFactory.createEntityManager();
        EntityTransaction transaction = entityManager.getTransaction();

        transaction.begin();
        entityManager.merge(student);
        transaction.commit();

        return student;
    }

    // FIND
    public EntityClass1 find(int rollno) {

        EntityManager entityManager = entityManagerFactory.createEntityManager();

        return entityManager.find(EntityClass1.class, rollno);
    }

    // UPDATE
    public EntityClass1 update(int rollno, String name, int marks) {

        EntityManager entityManager = entityManagerFactory.createEntityManager();
        EntityTransaction transaction = entityManager.getTransaction();

        EntityClass1 student = entityManager.find(EntityClass1.class, rollno);

        if (student != null) {
            transaction.begin();
            student.setName(name);
            student.setMarks(marks);
            transaction.commit();
        }

        return student;
    }

    // DELETE
    public EntityClass1 delete(int rollno) {

        EntityManager entityManager = entityManagerFactory.createEntityManager();
        EntityTransaction transaction = entityManager.getTransaction();

        EntityClass1 student =  entityManager.find(EntityClass1.class, rollno);

        if (student != null) {
            transaction.begin();
            entityManager.remove(student);
            transaction.commit();
        }

        return student;
        
    }
    
        
        public void findAll() {
        	
        	EntityManager entityManager = entityManagerFactory.createEntityManager();
        	
//        	// Positioned parameter
        	String q = "select s from EntityClass1 s where s.rollno=?1 OR s.Name = ?2";
        	
        	// Step 3
        	Query query = entityManager.createQuery(q);
        	query.setParameter(1, 6);
        	query.setParameter(2, "Preeti");
//        	
        	// named parameter
//        	String q1 = "select s from EntityClass1 s where s.rollno=:rollno or s.name=:name";
//        	
//        	Query query2 = entityManager.createQuery(q1);
//        	query2.setParameter("rollno", 1);
//        	query2.setParameter("name", "Preeti");
        
        	
        	List<EntityClass1> l = query.getResultList();
        	System.out.println(l);
        	
        	
        	
        }

    
}

