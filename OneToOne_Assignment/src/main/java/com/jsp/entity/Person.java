package com.jsp.entity;

import javax.persistence.*;

@Entity
public class Person {

    @Id
    private int pId;

    private String pName;

    @OneToOne
    @JoinColumn(name = "aadhar_id")
    private AadharCard aadharCard;

    public int getPId() {
        return pId;
    }

    public void setPId(int pId) {
        this.pId = pId;
    }

    public String getPName() {
        return pName;
    }

    public void setPName(String pName) {
        this.pName = pName;
    }

    public AadharCard getAadharCard() {
        return aadharCard;
    }

    public void setAadharCard(AadharCard aadharCard) {
        this.aadharCard = aadharCard;
    }
}
