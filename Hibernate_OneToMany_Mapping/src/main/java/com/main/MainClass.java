package com.main;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

import com.entity.Department;
import com.entity.Employee;

public class MainClass {

    public static void main(String[] args) {

        Configuration cfg = new Configuration();
        cfg.configure();

        cfg.addAnnotatedClass(Department.class);
        cfg.addAnnotatedClass(Employee.class);

        SessionFactory factory = cfg.buildSessionFactory();

        Session session = factory.openSession();

        Transaction tx = session.beginTransaction();

        // Department objects
        Department d1 = new Department(1, "IT", "Pune");
        Department d2 = new Department(2, "HR", "Mumbai");

        // Employee objects
        Employee e1 = new Employee(101, "Rahul", 30000);
        Employee e2 = new Employee(102, "Amit", 35000);
        Employee e3 = new Employee(103, "Priya", 40000);

        // One Department - Many Employees
        d1.addEmployee(e1);
        d1.addEmployee(e2);

        d2.addEmployee(e3);

        // Save data
        session.persist(d1);
        session.persist(d2);

        session.persist(e1);
        session.persist(e2);
        session.persist(e3);

        tx.commit();

        System.out.println("Data inserted successfully!");

        session.close();
        factory.close();
    }
}