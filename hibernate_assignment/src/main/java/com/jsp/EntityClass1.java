package com.jsp;

import javax.persistence.Entity;
import javax.persistence.Id;

@Entity
public class EntityClass1 {

    @Id
    private int rollno;
    private String Name;
    private String course;
    private int marks;

    
	public int getRollno() {
		return rollno;
	}


	public void setRollno(int rollno) {
		this.rollno = rollno;
	}


	public String getName() {
		return Name;
	}


	public void setName(String name) {
		Name = name;
	}


	public String getCourse() {
		return course;
	}


	public void setCourse(String course) {
		this.course = course;
	}


	public int getMarks() {
		return marks;
	}


	public void setMarks(int marks) {
		this.marks = marks;
	}


	@Override
	public String toString() {
		return "EntityClass1 [Roll ID=" + rollno + ", studentName=" + Name + ", course=" + course
				+ ", marks=" + marks + "]";
	}

   
}
