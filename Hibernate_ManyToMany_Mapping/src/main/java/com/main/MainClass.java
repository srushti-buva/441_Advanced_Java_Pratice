package com.main;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

import com.entity.Student;
import com.entity.Course;

public class MainClass {

    public static void main(String[] args) {

        // Configuration
        Configuration cfg = new Configuration();
        cfg.configure();

        cfg.addAnnotatedClass(Student.class);
        cfg.addAnnotatedClass(Course.class);

        SessionFactory factory = cfg.buildSessionFactory();

        Session session = factory.openSession();

        Transaction tx = session.beginTransaction();

        // Create Course objects
        Course c1 = new Course(101, "Java", 10000);
        Course c2 = new Course(102, "Python", 8000);
        Course c3 = new Course(103, "SQL", 5000);

        // Create Student objects
        Student s1 = new Student(1, "Srushti", "Pune");
        Student s2 = new Student(2, "Rahul", "Mumbai");

        // Assign courses
        s1.addCourse(c1);
        s1.addCourse(c2);

        s2.addCourse(c1);
        s2.addCourse(c3);

        // Save data
        session.persist(c1);
        session.persist(c2);
        session.persist(c3);

        session.persist(s1);
        session.persist(s2);

        tx.commit();

        System.out.println("Data inserted successfully!");

        session.close();
        factory.close();
    }
}