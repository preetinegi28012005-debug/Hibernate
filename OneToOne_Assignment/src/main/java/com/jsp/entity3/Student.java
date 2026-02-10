package com.jsp.entity3;

import javax.persistence.*;

@Entity
@Table(name = "students")   // safe table name
public class Student {

    @Id
    private int studentId;

    private String studentName;

    @OneToOne
    @JoinColumn(name = "card_id")
    private LibraryCard libraryCard;

    public int getStudentId() {
        return studentId;
    }

    public void setStudentId(int studentId) {
        this.studentId = studentId;
    }

    public String getStudentName() {
        return studentName;
    }

    public void setStudentName(String studentName) {
        this.studentName = studentName;
    }

    public LibraryCard getLibraryCard() {
        return libraryCard;
    }

    public void setLibraryCard(LibraryCard libraryCard) {
        this.libraryCard = libraryCard;
    }
}
