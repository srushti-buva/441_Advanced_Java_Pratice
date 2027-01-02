
package com.dao;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

import com.entity.Customer;

public class CustomerDao {

    Configuration cfg = new Configuration();
    SessionFactory factory = cfg.configure().buildSessionFactory();

    // INSERT CUSTOMER
    public void insertCustomer(Customer c) {

        Session session = factory.openSession();

        Transaction tx = session.beginTransaction();

        try {

            session.persist(c);

            tx.commit();

            System.out.println("Customer inserted successfully");

        } catch (Exception e) {

            tx.rollback();
            e.printStackTrace();

        } finally {

            session.close();
        }
    }

    // DISPLAY CUSTOMER
    public Customer getCustomer(int id) {

        Session session = factory.openSession();

        Customer c = session.get(Customer.class, id);

        session.close();

        return c;
    }

    public void closeFactory() {
        factory.close();
    }
}
