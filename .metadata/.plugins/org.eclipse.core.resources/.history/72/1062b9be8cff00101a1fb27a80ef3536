package com.jsp.entity;

import javax.persistence.*;

@Entity
public class OrderEntity {

    @Id
    private int oId;
    private String oName;

    @ManyToOne
    private Customer customer;

    public OrderEntity() {}

    public OrderEntity(int oId, String oName, Customer customer) {
        this.oId = oId;
        this.oName = oName;
        this.customer = customer;
    }
}
