package com.jsp.entity;

import java.util.ArrayList;
import java.util.List;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.EntityTransaction;
import javax.persistence.Persistence;

//import com.jsp.entity.Customer;
//import com.jsp.entity.Product;

public class Operation {
	
	 EntityManagerFactory emf = Persistence.createEntityManagerFactory("java");
	
	 public void insert(Customer cust){

	 EntityManager entityManager = emf.createEntityManager();
	 EntityTransaction entityTransaction = entityManager.getTransaction();
		 
	 Customer c1 = new Customer(1,"Preeti");
//	 Customer c2 = new Customer(2,"Anshu");
	 
	 Product p1 = new  Product(101,"TV", c1);
	 Product p2 = new  Product(102,"Laptop", c1);
	 Product p3 = new  Product(103,"Washing Machine", c1);
	 Product p4 = new  Product(104,"Refrigerator", c1);
	 
	 
	 List<Product> al = new ArrayList<Product>();
	 al.add(p4);
	 al.add(p1);
	 al.add(p3);
	 al.add(p2);
	 
	 c1.setProducts(al);
	 
	 entityTransaction.begin();
//	 entityManager.persist(p1);
//	 entityManager.persist(p2);
//	 entityManager.persist(p3);
//	 entityManager.persist(p4);
	 entityManager.merge(c1);
	 entityTransaction.commit();
	 
	 
//	 Customer customer = entityManager.find(Customer.class, 1);
//	 Product p = entityManager.find(Product.class, 102);
//	 
	 
	 
	}
}
