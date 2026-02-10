package com.jsp.dao;

import java.time.LocalDate;
import java.util.List;
import javax.persistence.*;

import com.jsp.entity.Student;
import com.jsp.entity.StudentNotFoundException;

public class StudentDao {

    private final EntityManagerFactory emf = Persistence.createEntityManagerFactory("java");

    // 1. Fetch all students
    public List<Student> fetchAllStudents() {
        return emf.createEntityManager().createQuery("select s from Student s", Student.class).getResultList();
    }

    // 2. Name and department
    public List<Object[]> fetchNameAndDepartment() {
        return emf.createEntityManager().createQuery("select s.name, s.department from Student s").getResultList();
    }

    // 3. Age > 20
    public List<Student> ageGreaterThan20() {
        return emf.createEntityManager().createQuery("select s from Student s where s.age > 20", Student.class).getResultList();
    }

    // 4. Computer Science students
    public List<Student> computerScienceStudents() {
        return emf.createEntityManager().createQuery("select s from Student s where s.department='Computer Science'", Student.class).getResultList();
    }

    // 5. From Bangalore
    public List<Student> studentsFromBangalore() {
        return emf.createEntityManager().createQuery("select s from Student s where s.city='Bangalore'", Student.class).getResultList();
    }

    // 6. Marks > 75
    public List<Student> marksAbove75() {
        return emf.createEntityManager().createQuery("select s from Student s where s.marks > 75", Student.class).getResultList();
    }

    // 7. Female students
    public List<Student> femaleStudents() {
        return emf.createEntityManager().createQuery("select s from Student s where s.gender='Female'", Student.class).getResultList();
    }

    // 8. Admitted after 2023-01-01
    public List<Student> admittedAfter2023() {
        EntityManager em = emf.createEntityManager();
        Query q = em.createQuery("select s from Student s where s.admissionDate > :date");
        q.setParameter("date", LocalDate.of(2023, 1, 1));
        return q.getResultList();
    }

    // 9. Name starts with A
    public List<Student> nameStartsWithA() {
        return emf.createEntityManager().createQuery("select s from Student s where s.name like 'A%'", Student.class).getResultList();
    }

    // 10. Name contains an
    public List<Student> nameContainsAn() {
        return emf.createEntityManager().createQuery("select s from Student s where s.name like '%an%'", Student.class).getResultList();
    }

    // 11. Marks between 60 and 80
    public List<Student> marksBetween60And80() {
        return emf.createEntityManager().createQuery("select s from Student s where s.marks between 60 and 80", Student.class).getResultList();
    }

    // 12. Age not 22
    public List<Student> ageNot22() {
        return emf.createEntityManager().createQuery("select s from Student s where s.age <> 22", Student.class).getResultList();
    }

    // 13. Not from Delhi
    public List<Student> notFromDelhi() {
        return emf.createEntityManager().createQuery("select s from Student s where s.city <> 'Delhi'", Student.class).getResultList();
    }

    // 14. Sort by marks desc
    public List<Student> sortByMarksDesc() {
        return emf.createEntityManager().createQuery("select s from Student s order by s.marks desc", Student.class).getResultList();
    }

    // 15. Top 3 students
    public List<Student> top3Students() {
        EntityManager em = emf.createEntityManager();
        Query q = em.createQuery("select s from Student s order by s.marks desc");
        q.setMaxResults(3);
        return q.getResultList();
    }

    // 16. Order by admission date
    public List<Student> orderByAdmissionDate() {
        return emf.createEntityManager().createQuery("select s from Student s order by s.admissionDate asc", Student.class).getResultList();
    }

    // 17. Count students
    public long countStudents() {
        return (long) emf.createEntityManager().createQuery("select count(s) from Student s").getSingleResult();
    }

    // 18. Average marks
    public double averageMarks() {
        EntityManager em = emf.createEntityManager();
        Double avg = (Double) em .createQuery("select avg(s.marks) from Student s").getSingleResult();

        return avg != null ? avg : 0.0;
    }


    // 19. Max marks
    public double maxMarks() {
        EntityManager em = emf.createEntityManager();
        Double max = (Double) em.createQuery("select max(s.marks) from Student s").getSingleResult();

        return max != null ? max : 0.0;
    }

    // 20. Count students by department
    public List<Object[]> countByDepartment() {
        return emf.createEntityManager().createQuery("select s.department, count(s) from Student s group by s.department").getResultList();
    }
}
