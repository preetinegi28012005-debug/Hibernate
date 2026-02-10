package com.jsp.entity5;

import javax.persistence.*;

@Entity
public class Passport {

    @Id
    private int passId;

    private long passNumber;

    public int getPassId() {
        return passId;
    }

    public void setPassId(int passId) {
        this.passId = passId;
    }

    public long getPassNumber() {
        return passNumber;
    }

    public void setPassNumber(long passNumber) {
        this.passNumber = passNumber;
    }
}
