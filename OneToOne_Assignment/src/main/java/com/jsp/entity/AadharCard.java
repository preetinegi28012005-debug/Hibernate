package com.jsp.entity;

import javax.persistence.*;

@Entity
public class AadharCard {

    @Id
    private int aId;

    private long aNumber;

    public int getAId() {
        return aId;
    }

    public void setAId(int aId) {
        this.aId = aId;
    }

    public long getANumber() {
        return aNumber;
    }

    public void setANumber(long aNumber) {
        this.aNumber = aNumber;
    }
}
