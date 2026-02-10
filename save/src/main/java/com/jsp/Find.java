package com.jsp;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.EntityTransaction;
import javax.persistence.Persistence;

public class Find {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		EntityManagerFactory emf = Persistence.createEntityManagerFactory("java");
		System.out.println(emf);
		
		EntityManager em = emf.createEntityManager();
		System.out.println(em);
		
		EntityTransaction et = em.getTransaction();
		System.out.println(et);
		
		Person p = em.find(Person.class, 82);
		
		if(p!=null) {
			System.out.println(p);
			
			p.setName("preeti");
			
			et.begin();
			em.remove(p);
			et.commit();
		}
		
		else {
			throw new IllegalArgumentException("id not found");
		}
		

	}

}
