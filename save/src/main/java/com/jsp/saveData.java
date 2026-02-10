package com.jsp;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.EntityTransaction;
import javax.persistence.Persistence;

public class saveData {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		EntityManagerFactory emf = Persistence.createEntityManagerFactory("java");
		System.out.println(emf);
		
		EntityManager em = emf.createEntityManager();
		System.out.println(em);
		
		EntityTransaction et = em.getTransaction();
		System.out.println(et);
		
		
		Person p = new Person();
		p.setId(82);
		p.setName("a");
		p.setAge(20);
		p.setDob("23-09-2004");
		
		
		et.begin();
		em.persist(p);
		et.commit();
		
		
		
	}

}
