package com.jsp.entity2;

import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.ManyToOne;

@Entity
public class Employee {

    @Id
    private int eId;
    private String eName;

    @ManyToOne
    private Department department;

    public Employee() {
    }

    public Employee(int eId, String eName) {
        this.eId = eId;
        this.eName = eName;
    }

    public Employee(int eId, String eName, Department department) {
        super();
        this.eId = eId;
        this.eName = eName;
        this.department = department;
    }

    public int geteId() {
        return eId;
    }

    public void seteId(int eId) {
        this.eId = eId;
    }

    public String geteName() {
        return eName;
    }

    public void seteName(String eName) {
        this.eName = eName;
    }
}
