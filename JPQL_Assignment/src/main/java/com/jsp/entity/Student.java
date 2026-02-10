package com.jsp.entity;

import java.time.LocalDate;
import javax.persistence.*;

@Entity
@Table(name = "student_table")
public class Student {

    @Id
    private int rol;

    @Column(name = "username")
    private String name;

    @Column(unique = true)
    private String email;

    private Long phone;
    private String password;
    private String address;

    // Added fields for JPQL questions
    private int age;
    private String department;
    private double marks;
    private String gender;
    private String city;
    private LocalDate admissionDate;

    public Student() {}

    public Student(int rol, String name, String email, Long phone, String password, String address, int age, String department, double marks, String gender, String city, LocalDate admissionDate) {
        this.rol = rol;
        this.name = name;
        this.email = email;
        this.phone = phone;
        this.password = password;
        this.address = address;
        this.age = age;
        this.department = department;
        this.marks = marks;
        this.gender = gender;
        this.city = city;
        this.admissionDate = admissionDate;
    }

    // Getters & Setters
    public int getRol() { return rol; }
    public void setRol(int rol) { this.rol = rol; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public Long getPhone() { return phone; }
    public void setPhone(Long phone) { this.phone = phone; }

    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }

    public String getAddress() { return address; }
    public void setAddress(String address) { this.address = address; }

    public int getAge() { return age; }
    public void setAge(int age) { this.age = age; }

    public String getDepartment() { return department; }
    public void setDepartment(String department) { this.department = department; }

    public double getMarks() { return marks; }
    public void setMarks(double marks) { this.marks = marks; }

    public String getGender() { return gender; }
    public void setGender(String gender) { this.gender = gender; }

    public String getCity() { return city; }
    public void setCity(String city) { this.city = city; }

    public LocalDate getAdmissionDate() { return admissionDate; }
    public void setAdmissionDate(LocalDate admissionDate) { this.admissionDate = admissionDate; }
}
