package com.main;

import java.util.ArrayList;
import java.util.List;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

import com.tka.Company;
import com.tka.Developer;

public class MainClass {

    public static void main(String[] args) {

        Configuration cfg = new Configuration();
        cfg.configure();

        cfg.addAnnotatedClass(Company.class);
        cfg.addAnnotatedClass(Developer.class);

        SessionFactory sf = cfg.buildSessionFactory();

        Session session = sf.openSession();

        Transaction tx = session.beginTransaction();

        Company c = new Company("Infosys", "Pune");

        Developer d1 = new Developer(
                101, "Rahul", "Java", 45000);

        Developer d2 = new Developer(
                102, "Priya", "Python", 50000);

        Developer d3 = new Developer(
                103, "Amit", "Java Full Stack", 60000);

        // Set Many-to-One relationship
        d1.setCompany(c);
        d2.setCompany(c);
        d3.setCompany(c);

        // Set One-to-Many relationship
        List<Developer> list = new ArrayList<>();

        list.add(d1);
        list.add(d2);
        list.add(d3);

        c.setDevelopers(list);

        // Save records
        session.persist(c);

        session.persist(d1);
        session.persist(d2);
        session.persist(d3);

        tx.commit();

        System.out.println("Company and Developers saved successfully!");

        session.close();
        sf.close();
    }
}