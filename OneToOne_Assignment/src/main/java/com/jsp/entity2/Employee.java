package com.jsp.entity2;

import javax.persistence.*;

@Entity
@Table(name = "employees")   // safe table name
public class Employee {

    @Id
    private int empId;

    private String empName;

    @OneToOne
    @JoinColumn(name = "card_id")
    private EmployeeCard employeeCard;

    public int getEmpId() {
        return empId;
    }

    public void setEmpId(int empId) {
        this.empId = empId;
    }

    public String getEmpName() {
        return empName;
    }

    public void setEmpName(String empName) {
        this.empName = empName;
    }

    public EmployeeCard getEmployeeCard() {
        return employeeCard;
    }

    public void setEmployeeCard(EmployeeCard employeeCard) {
        this.employeeCard = employeeCard;
    }
}
