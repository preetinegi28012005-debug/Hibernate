package com.jsp.entity4;

import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.ManyToOne;

@Entity
public class Book {

    @Id
    private int bId;
    private String bName;

    @ManyToOne
    private Library library;

    public Book() {
    }

    public Book(int bId, String bName) {
        this.bId = bId;
        this.bName = bName;
    }

    public Book(int bId, String bName, Library library) {
        super();
        this.bId = bId;
        this.bName = bName;
        this.library = library;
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
