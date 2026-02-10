package com.jsp.entity;

import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.ManyToOne;

@Entity
public class Product {

    @Id
    private int pId;
    private String pName;
    @ManyToOne
    private Customer customer;
    
    
	public Product() {

	}


//	public Product(int pId, String pName) {
//		this.pId = pId;
//		this.pName = pName;
//	}
//	
	


	public Product(int pId, String pName, Customer customer) {
		super();
		this.pId = pId;
		this.pName = pName;
		this.customer = customer;
	}


	public int getpId() {
		return pId;
	}


	public void setpId(int pId) {
		this.pId = pId;
	}


	public String getpName() {
		return pName;
	}


	public void setpName(String pName) {
		this.pName = pName;
	}
    
	
	
}

