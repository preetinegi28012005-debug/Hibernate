package com.jsp.entity1;

import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.ManyToOne;

@Entity
public class Student {

    @Id
    private int sId;
    private String sName;

    @ManyToOne
    private Teacher teacher;

    public Student() {
    }

    public Student(int sId, String sName) {
        this.sId = sId;
        this.sName = sName;
    }

    public Student(int sId, String sName, Teacher teacher) {
        super();
        this.sId = sId;
        this.sName = sName;
        this.teacher = teacher;
    }

    public int getsId() {
        return sId;
    }

    public void setsId(int sId) {
        this.sId = sId;
    }

    public String getsName() {
        return sName;
    }

    public void setsName(String sName) {
        this.sName = sName;
    }
}
