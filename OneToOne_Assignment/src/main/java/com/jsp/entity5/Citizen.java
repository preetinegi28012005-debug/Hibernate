package com.jsp.entity5;

import javax.persistence.*;

@Entity
public class Citizen {

    @Id
    private int cId;

    private String cName;

    @OneToOne
    @JoinColumn(name = "passport_id")
    private Passport passport;

    public int getCId() {
        return cId;
    }

    public void setCId(int cId) {
        this.cId = cId;
    }

    public String getCName() {
        return cName;
    }

    public void setCName(String cName) {
        this.cName = cName;
    }

    public Passport getPassport() {
        return passport;
    }

    public void setPassport(Passport passport) {
        this.passport = passport;
    }
}
