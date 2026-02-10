package com.jsp.entity;

import java.util.List;
import javax.persistence.*;

@Entity
public class Customer {

    @Id
    private int cId;
    private String cName;

    @OneToMany(cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<OrderEntity> orders;

    public Customer() {}

    public Customer(int cId, String cName) {
        this.cId = cId;
        this.cName = cName;
    }

    public int getcId() { return cId; }
    public void setcId(int cId) { this.cId = cId; }
    public String getcName() { return cName; }
    public void setcName(String cName) { this.cName = cName; }
    public List<OrderEntity> getOrders() { return orders; }
    public void setOrders(List<OrderEntity> orders) { this.orders = orders; }
}
