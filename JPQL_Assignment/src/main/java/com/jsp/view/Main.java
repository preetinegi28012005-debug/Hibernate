package com.jsp.view;

import com.jsp.dao.StudentDao;

public class Main {
    public static void main(String[] args) {

        StudentDao dao = new StudentDao();

        System.out.println("All Students:");
        dao.fetchAllStudents().forEach(s ->
                System.out.println(s.getName() + " " + s.getDepartment()));

        System.out.println("Total Students: " + dao.countStudents());
        System.out.println("Average Marks: " + dao.averageMarks());
        System.out.println("Max Marks: " + dao.maxMarks());
    }
}
