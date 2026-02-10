package com.jsp.entity4;

import javax.persistence.*;

@Entity
@Table(name = "registration_certificate")
public class RegistrationCertificate {

    @Id
    private int rcId;

    private String rcNumber;

    public int getRcId() {
        return rcId;
    }

    public void setRcId(int rcId) {
        this.rcId = rcId;
    }

    public String getRcNumber() {
        return rcNumber;
    }

    public void setRcNumber(String rcNumber) {
        this.rcNumber = rcNumber;
    }
}
