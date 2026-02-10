package com.jsp.entity3;

import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.ManyToOne;

@Entity
public class Branch {

    @Id
    private int bId;
    private String bName;

    @ManyToOne
    private Company company;

    public Branch() {
    }

    public Branch(int bId, String bName) {
        this.bId = bId;
        this.bName = bName;
    }

    public Branch(int bId, String bName, Company company) {
        super();
        this.bId = bId;
        this.bName = bName;
        this.company = company;
    }

    public int getbId() {
        return bId;
    }

    public void setbId(int bId) {
        this.bId = bId;
    }

    public String getbName() {
        return bName;
    }

    public void setbName(String bName) {
        this.bName = bName;
    }
}
