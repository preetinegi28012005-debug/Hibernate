package com.jsp.entity4;

import javax.persistence.*;

@Entity
@Table(name = "cars")
public class Car {

    @Id
    private int carId;

    private String carName;

    @OneToOne
    @JoinColumn(name = "rc_id")
    private RegistrationCertificate registrationCertificate;

    public int getCarId() {
        return carId;
    }

    public void setCarId(int carId) {
        this.carId = carId;
    }

    public String getCarName() {
        return carName;
    }

    public void setCarName(String carName) {
        this.carName = carName;
    }

    public RegistrationCertificate getRegistrationCertificate() {
        return registrationCertificate;
    }

    public void setRegistrationCertificate(RegistrationCertificate registrationCertificate) {
        this.registrationCertificate = registrationCertificate;
    }
}
