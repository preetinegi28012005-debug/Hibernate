package com.jsp.entity1;

import javax.persistence.*;

@Entity
public class Profile {

    @Id
    private int profileId;

    private String email;

    public int getProfileId() {
        return profileId;
    }

    public void setProfileId(int profileId) {
        this.profileId = profileId;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }
}
