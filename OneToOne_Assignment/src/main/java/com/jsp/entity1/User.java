package com.jsp.entity1;

import javax.persistence.*;

@Entity
@Table(name = "users")   // 🔥 FIX: avoid reserved word
public class User {

    @Id
    private int userId;

    private String userName;

    @OneToOne
    @JoinColumn(name = "profile_id")
    private Profile profile;

    public int getUserId() {
        return userId;
    }

    public void setUserId(int userId) {
        this.userId = userId;
    }

    public String getUserName() {
        return userName;
    }

    public void setUserName(String userName) {
        this.userName = userName;
    }

    public Profile getProfile() {
        return profile;
    }

    public void setProfile(Profile profile) {
        this.profile = profile;
    }
}
